package net.minecraft.world.level.levelgen.material.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;

public record NotCondition(MaterialCondition target) implements MaterialCondition {
   public static final MapCodec<NotCondition> CODEC = RecordCodecBuilder.mapCodec(
      i -> i.group(MaterialCondition.CODEC.fieldOf("invert").forGetter(NotCondition::target)).apply(i, NotCondition::new)
   );

   public NotCondition(MaterialCondition target) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.OutOfMemoryError: Java heap space
      //   at org.jetbrains.java.decompiler.util.collections.PackedMap.resize(PackedMap.java:70)
      //   at org.jetbrains.java.decompiler.util.collections.PackedMap.putWithKey(PackedMap.java:36)
      //   at org.jetbrains.java.decompiler.util.collections.PackedMap.putWithKey(PackedMap.java:22)
      //   at org.jetbrains.java.decompiler.util.collections.FastSparseSetFactory.<init>(FastSparseSetFactory.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:85)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.splitVariables(SSAUConstructorSparseEx.java:43)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:67)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:238)
      //
      // Bytecode:
      // 0: aload 0
      // 1: invokespecial java/lang/Record.<init> ()V
      // 4: aload 0
      // 5: aload 1
      // 6: putfield net/minecraft/world/level/levelgen/material/condition/NotCondition.target Lnet/minecraft/world/level/levelgen/material/condition/MaterialCondition;
      // 9: return
   }

   @Override
   public MapCodec<NotCondition> codec() {
      return CODEC;
   }

   @Override
   public ConditionEvaluator compile(final MaterialRuleContext context) {
      ConditionEvaluator target = this.target.compile(context);
      return () -> !target.test();
   }
}
