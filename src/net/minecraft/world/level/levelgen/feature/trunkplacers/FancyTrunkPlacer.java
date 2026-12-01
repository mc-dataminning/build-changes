package net.minecraft.world.level.levelgen.feature.trunkplacers;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;

public class FancyTrunkPlacer extends TrunkPlacer {
   public static final MapCodec<FancyTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(i -> trunkPlacerParts(i).apply(i, FancyTrunkPlacer::new));
   private static final double TRUNK_HEIGHT_SCALE = 0.618;
   private static final double CLUSTER_DENSITY_MAGIC = 1.382;
   private static final double BRANCH_SLOPE = 0.381;
   private static final double BRANCH_LENGTH_MAGIC = 0.328;

   public FancyTrunkPlacer(final int baseHeight, final int heightRandA, final int heightRandB) {
      super(baseHeight, heightRandA, heightRandB);
   }

   @Override
   protected TrunkPlacerType<?> type() {
      return TrunkPlacerType.FANCY_TRUNK_PLACER;
   }

   @Override
   public List<FoliagePlacer.FoliageAttachment> placeTrunk(
      final WorldGenLevel level,
      final BiConsumer<BlockPos, BlockState> trunkSetter,
      final RandomSource random,
      final int treeHeight,
      final BlockPos origin,
      final TreeFeature tree
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.OutOfMemoryError: Java heap space
      //   at org.jetbrains.java.decompiler.util.collections.SFormsFastMapDirect.<init>(SFormsFastMapDirect.java:25)
      //   at org.jetbrains.java.decompiler.util.collections.SFormsFastMapDirect.getCopy(SFormsFastMapDirect.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.mergeInVarMaps(SFormsConstructor.java:246)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.ssaStatements(SFormsConstructor.java:108)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:95)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.splitVariables(SSAUConstructorSparseEx.java:43)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:88)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:238)
      //
      // Bytecode:
      // 000: bipush 5
      // 001: istore 7
      // 003: iload 4
      // 005: bipush 2
      // 006: iadd
      // 007: istore 8
      // 009: iload 8
      // 00b: i2d
      // 00c: ldc2_w 0.618
      // 00f: dmul
      // 010: invokestatic net/minecraft/util/Mth.floor (D)I
      // 013: istore 9
      // 015: aload 1
      // 016: aload 2
      // 017: aload 3
      // 018: aload 5
      // 01a: invokevirtual net/minecraft/core/BlockPos.below ()Lnet/minecraft/core/BlockPos;
      // 01d: aload 6
      // 01f: invokestatic net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer.placeBelowTrunkBlock (Lnet/minecraft/world/level/WorldGenLevel;Ljava/util/function/BiConsumer;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/levelgen/feature/TreeFeature;)V
      // 022: dconst_1
      // 023: dstore 10
      // 025: bipush 1
      // 026: ldc2_w 1.382
      // 029: dconst_1
      // 02a: iload 8
      // 02c: i2d
      // 02d: dmul
      // 02e: ldc2_w 13.0
      // 031: ddiv
      // 032: ldc2_w 2.0
      // 035: invokestatic java/lang/Math.pow (DD)D
      // 038: dadd
      // 039: invokestatic net/minecraft/util/Mth.floor (D)I
      // 03c: invokestatic java/lang/Math.min (II)I
      // 03f: istore 12
      // 041: aload 5
      // 043: invokevirtual net/minecraft/core/BlockPos.getY ()I
      // 046: iload 9
      // 048: iadd
      // 049: istore 13
      // 04b: iload 8
      // 04d: bipush 5
      // 04e: isub
      // 04f: istore 14
      // 051: new java/util/ArrayList
      // 054: dup
      // 055: invokespecial java/util/ArrayList.<init> ()V
      // 058: astore 15
      // 05a: aload 15
      // 05c: new net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer$FoliageCoords
      // 05f: dup
      // 060: aload 5
      // 062: iload 14
      // 064: invokevirtual net/minecraft/core/BlockPos.above (I)Lnet/minecraft/core/BlockPos;
      // 067: iload 13
      // 069: invokespecial net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer$FoliageCoords.<init> (Lnet/minecraft/core/BlockPos;I)V
      // 06c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 071: pop
      // 072: iload 14
      // 074: iflt 194
      // 077: iload 8
      // 079: iload 14
      // 07b: invokestatic net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer.treeShape (II)F
      // 07e: fstore 16
      // 080: fload 16
      // 082: fconst_0
      // 083: fcmpg
      // 084: ifge 08a
      // 087: goto 18e
      // 08a: bipush 0
      // 08b: istore 17
      // 08d: iload 17
      // 08f: iload 12
      // 091: if_icmpge 18e
      // 094: dconst_1
      // 095: dstore 18
      // 097: dconst_1
      // 098: fload 16
      // 09a: f2d
      // 09b: dmul
      // 09c: aload 3
      // 09d: invokeinterface net/minecraft/util/RandomSource.nextFloat ()F 1
      // 0a2: f2d
      // 0a3: ldc2_w 0.328
      // 0a6: dadd
      // 0a7: dmul
      // 0a8: dstore 20
      // 0aa: aload 3
      // 0ab: invokeinterface net/minecraft/util/RandomSource.nextFloat ()F 1
      // 0b0: fconst_2
      // 0b1: fmul
      // 0b2: f2d
      // 0b3: ldc2_w 3.141592653589793
      // 0b6: dmul
      // 0b7: dstore 22
      // 0b9: dload 20
      // 0bb: dload 22
      // 0bd: invokestatic java/lang/Math.sin (D)D
      // 0c0: dmul
      // 0c1: ldc2_w 0.5
      // 0c4: dadd
      // 0c5: dstore 24
      // 0c7: dload 20
      // 0c9: dload 22
      // 0cb: invokestatic java/lang/Math.cos (D)D
      // 0ce: dmul
      // 0cf: ldc2_w 0.5
      // 0d2: dadd
      // 0d3: dstore 26
      // 0d5: aload 5
      // 0d7: dload 24
      // 0d9: invokestatic net/minecraft/util/Mth.floor (D)I
      // 0dc: iload 14
      // 0de: bipush 1
      // 0df: isub
      // 0e0: dload 26
      // 0e2: invokestatic net/minecraft/util/Mth.floor (D)I
      // 0e5: invokevirtual net/minecraft/core/BlockPos.offset (III)Lnet/minecraft/core/BlockPos;
      // 0e8: astore 28
      // 0ea: aload 28
      // 0ec: bipush 5
      // 0ed: invokevirtual net/minecraft/core/BlockPos.above (I)Lnet/minecraft/core/BlockPos;
      // 0f0: astore 29
      // 0f2: aload 0
      // 0f3: aload 1
      // 0f4: aload 2
      // 0f5: aload 3
      // 0f6: aload 28
      // 0f8: aload 29
      // 0fa: bipush 0
      // 0fb: aload 6
      // 0fd: invokevirtual net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer.makeLimb (Lnet/minecraft/world/level/WorldGenLevel;Ljava/util/function/BiConsumer;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;ZLnet/minecraft/world/level/levelgen/feature/TreeFeature;)Z
      // 100: ifeq 188
      // 103: aload 5
      // 105: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // 108: aload 28
      // 10a: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // 10d: isub
      // 10e: istore 30
      // 110: aload 5
      // 112: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // 115: aload 28
      // 117: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // 11a: isub
      // 11b: istore 31
      // 11d: aload 28
      // 11f: invokevirtual net/minecraft/core/BlockPos.getY ()I
      // 122: i2d
      // 123: iload 30
      // 125: iload 30
      // 127: imul
      // 128: iload 31
      // 12a: iload 31
      // 12c: imul
      // 12d: iadd
      // 12e: i2d
      // 12f: invokestatic java/lang/Math.sqrt (D)D
      // 132: ldc2_w 0.381
      // 135: dmul
      // 136: dsub
      // 137: dstore 32
      // 139: dload 32
      // 13b: iload 13
      // 13d: i2d
      // 13e: dcmpl
      // 13f: ifle 147
      // 142: iload 13
      // 144: goto 14a
      // 147: dload 32
      // 149: d2i
      // 14a: istore 34
      // 14c: new net/minecraft/core/BlockPos
      // 14f: dup
      // 150: aload 5
      // 152: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // 155: iload 34
      // 157: aload 5
      // 159: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // 15c: invokespecial net/minecraft/core/BlockPos.<init> (III)V
      // 15f: astore 35
      // 161: aload 0
      // 162: aload 1
      // 163: aload 2
      // 164: aload 3
      // 165: aload 35
      // 167: aload 28
      // 169: bipush 0
      // 16a: aload 6
      // 16c: invokevirtual net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer.makeLimb (Lnet/minecraft/world/level/WorldGenLevel;Ljava/util/function/BiConsumer;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;ZLnet/minecraft/world/level/levelgen/feature/TreeFeature;)Z
      // 16f: ifeq 188
      // 172: aload 15
      // 174: new net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer$FoliageCoords
      // 177: dup
      // 178: aload 28
      // 17a: aload 35
      // 17c: invokevirtual net/minecraft/core/BlockPos.getY ()I
      // 17f: invokespecial net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer$FoliageCoords.<init> (Lnet/minecraft/core/BlockPos;I)V
      // 182: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 187: pop
      // 188: iinc 17 1
      // 18b: goto 08d
      // 18e: iinc 14 -1
      // 191: goto 072
      // 194: aload 0
      // 195: aload 1
      // 196: aload 2
      // 197: aload 3
      // 198: aload 5
      // 19a: aload 5
      // 19c: iload 9
      // 19e: invokevirtual net/minecraft/core/BlockPos.above (I)Lnet/minecraft/core/BlockPos;
      // 1a1: bipush 1
      // 1a2: aload 6
      // 1a4: invokevirtual net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer.makeLimb (Lnet/minecraft/world/level/WorldGenLevel;Ljava/util/function/BiConsumer;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;ZLnet/minecraft/world/level/levelgen/feature/TreeFeature;)Z
      // 1a7: pop
      // 1a8: aload 0
      // 1a9: aload 1
      // 1aa: aload 2
      // 1ab: aload 3
      // 1ac: iload 8
      // 1ae: aload 5
      // 1b0: aload 15
      // 1b2: aload 6
      // 1b4: invokevirtual net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer.makeBranches (Lnet/minecraft/world/level/WorldGenLevel;Ljava/util/function/BiConsumer;Lnet/minecraft/util/RandomSource;ILnet/minecraft/core/BlockPos;Ljava/util/List;Lnet/minecraft/world/level/levelgen/feature/TreeFeature;)V
      // 1b7: new java/util/ArrayList
      // 1ba: dup
      // 1bb: invokespecial java/util/ArrayList.<init> ()V
      // 1be: astore 16
      // 1c0: aload 15
      // 1c2: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1c7: astore 17
      // 1c9: aload 17
      // 1cb: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1d0: ifeq 203
      // 1d3: aload 17
      // 1d5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1da: checkcast net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer$FoliageCoords
      // 1dd: astore 18
      // 1df: aload 0
      // 1e0: iload 8
      // 1e2: aload 18
      // 1e4: invokevirtual net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer$FoliageCoords.getBranchBase ()I
      // 1e7: aload 5
      // 1e9: invokevirtual net/minecraft/core/BlockPos.getY ()I
      // 1ec: isub
      // 1ed: invokevirtual net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer.trimBranches (II)Z
      // 1f0: ifeq 200
      // 1f3: aload 16
      // 1f5: aload 18
      // 1f7: getfield net/minecraft/world/level/levelgen/feature/trunkplacers/FancyTrunkPlacer$FoliageCoords.attachment Lnet/minecraft/world/level/levelgen/feature/foliageplacers/FoliagePlacer$FoliageAttachment;
      // 1fa: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1ff: pop
      // 200: goto 1c9
      // 203: aload 16
      // 205: areturn
   }

   private boolean makeLimb(
      final WorldGenLevel level,
      final BiConsumer<BlockPos, BlockState> trunkSetter,
      final RandomSource random,
      final BlockPos startPos,
      final BlockPos endPos,
      final boolean doPlace,
      final TreeFeature tree
   ) {
      if (!doPlace && Objects.equals(startPos, endPos)) {
         return true;
      }

      BlockPos delta = endPos.offset(-startPos.getX(), -startPos.getY(), -startPos.getZ());
      int steps = this.getSteps(delta);
      float dx = (float)delta.getX() / steps;
      float dy = (float)delta.getY() / steps;
      float dz = (float)delta.getZ() / steps;

      for (int i = 0; i <= steps; i++) {
         BlockPos blockPos = startPos.offset(Mth.floor(0.5F + i * dx), Mth.floor(0.5F + i * dy), Mth.floor(0.5F + i * dz));
         if (doPlace) {
            this.placeLog(level, trunkSetter, random, blockPos, tree, state -> state.trySetValue(RotatedPillarBlock.AXIS, this.getLogAxis(startPos, blockPos)));
         } else if (!this.isFree(level, blockPos)) {
            return false;
         }
      }

      return true;
   }

   private int getSteps(final BlockPos pos) {
      int absX = Mth.abs(pos.getX());
      int absY = Mth.abs(pos.getY());
      int absZ = Mth.abs(pos.getZ());
      return Math.max(absX, Math.max(absY, absZ));
   }

   private Direction.Axis getLogAxis(final BlockPos startPos, final BlockPos blockPos) {
      Direction.Axis axis = Direction.Axis.Y;
      int xdiff = Math.abs(blockPos.getX() - startPos.getX());
      int zdiff = Math.abs(blockPos.getZ() - startPos.getZ());
      int maxdiff = Math.max(xdiff, zdiff);
      if (maxdiff > 0) {
         if (xdiff == maxdiff) {
            axis = Direction.Axis.X;
         } else {
            axis = Direction.Axis.Z;
         }
      }

      return axis;
   }

   private boolean trimBranches(final int height, final int localY) {
      return localY >= height * 0.2;
   }

   private void makeBranches(
      final WorldGenLevel level,
      final BiConsumer<BlockPos, BlockState> trunkSetter,
      final RandomSource random,
      final int height,
      final BlockPos origin,
      final List<FancyTrunkPlacer.FoliageCoords> foliageCoords,
      final TreeFeature tree
   ) {
      for (FancyTrunkPlacer.FoliageCoords endCoord : foliageCoords) {
         int branchBase = endCoord.getBranchBase();
         BlockPos baseCoord = new BlockPos(origin.getX(), branchBase, origin.getZ());
         if (!baseCoord.equals(endCoord.attachment.pos()) && this.trimBranches(height, branchBase - origin.getY())) {
            this.makeLimb(level, trunkSetter, random, baseCoord, endCoord.attachment.pos(), true, tree);
         }
      }
   }

   private static float treeShape(final int height, final int y) {
      if (y < height * 0.3F) {
         return -1.0F;
      }

      float radius = height / 2.0F;
      float adjacent = radius - y;
      float distance = Mth.sqrt(radius * radius - adjacent * adjacent);
      if (adjacent == 0.0F) {
         distance = radius;
      } else if (Math.abs(adjacent) >= radius) {
         return 0.0F;
      }

      return distance * 0.5F;
   }

   private static class FoliageCoords {
      private final FoliagePlacer.FoliageAttachment attachment;
      private final int branchBase;

      public FoliageCoords(final BlockPos pos, final int branchBase) {
         this.attachment = new FoliagePlacer.FoliageAttachment(pos, 0, false);
         this.branchBase = branchBase;
      }

      public int getBranchBase() {
         return this.branchBase;
      }
   }
}
