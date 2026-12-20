package dev.deocsten.potentialfunicular.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnNode;

public class ClientTransformer implements IClassTransformer {
    private static final String RENDER_GLOBAL = "net.minecraft.client.renderer.RenderGlobal";
    private static final String OPTIONS = "dev/deocsten/potentialfunicular/ClientOptions";

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null || !RENDER_GLOBAL.equals(transformedName)) {
            return basicClass;
        }

        ClassNode node = new ClassNode();
        new ClassReader(basicClass).accept(node, 0);
        boolean patched = false;
        for (MethodNode method : node.methods) {
            if ("drawBlockDamageTexture".equals(method.name) || "func_72733_a".equals(method.name)) {
                InsnList guard = new InsnList();
                LabelNode continueRendering = new LabelNode();
                guard.add(new FieldInsnNode(
                    Opcodes.GETSTATIC, OPTIONS, "hideBlockDamage", "Z"
                ));
                guard.add(new JumpInsnNode(Opcodes.IFEQ, continueRendering));
                guard.add(new InsnNode(Opcodes.RETURN));
                guard.add(continueRendering);
                method.instructions.insert(guard);
                patched = true;
            }
        }
        if (!patched) {
            return basicClass;
        }

        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS | ClassWriter.COMPUTE_FRAMES);
        node.accept(writer);
        return writer.toByteArray();
    }
}
