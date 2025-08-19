package com.bytedance.android.livesdkapi.model;

import X.C903150ZOk;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayerMainRenderLayoutConfig {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final float LJFF;
    public final int LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final C903150ZOk LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerMainRenderLayoutConfig() {
        this(0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0.0f, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerMainRenderLayoutConfig)) {
            return false;
        }
        PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig = (PlayerMainRenderLayoutConfig) obj;
        return this.LIZ == playerMainRenderLayoutConfig.LIZ && this.LIZIZ == playerMainRenderLayoutConfig.LIZIZ && this.LIZJ == playerMainRenderLayoutConfig.LIZJ && this.LIZLLL == playerMainRenderLayoutConfig.LIZLLL && this.LJ == playerMainRenderLayoutConfig.LJ && Float.compare(this.LJFF, playerMainRenderLayoutConfig.LJFF) == 0 && this.LJI == playerMainRenderLayoutConfig.LJI && this.LJII == playerMainRenderLayoutConfig.LJII && this.LJIIIIZZ == playerMainRenderLayoutConfig.LJIIIIZZ && this.LJIIIZ == playerMainRenderLayoutConfig.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, playerMainRenderLayoutConfig.LJIIJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + this.LJI) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        C903150ZOk c903150ZOk = this.LJIIJ;
        return iFloatToIntBits + (c903150ZOk == null ? 0 : c903150ZOk.hashCode());
    }

    public final String toString() {
        return "PlayerMainRenderLayoutConfig(containerWidth=" + this.LIZ + ", containerHeight=" + this.LIZIZ + ", topMargin=" + this.LIZJ + ", leftMargin=" + this.LIZLLL + ", isPortrait=" + this.LJ + ", videoRatio=" + this.LJFF + ", wrapperWidth=" + this.LJI + ", wrapperHeight=" + this.LJII + ", enableLandStyle=" + this.LJIIIIZZ + ", isFoldScreen=" + this.LJIIIZ + ", displayRatio=" + this.LJIIJ + ')';
    }

    public static PlayerMainRenderLayoutConfig LIZ(PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig, int i, int i2, int i3, boolean z) {
        return new PlayerMainRenderLayoutConfig(playerMainRenderLayoutConfig.LIZ, playerMainRenderLayoutConfig.LIZIZ, playerMainRenderLayoutConfig.LIZJ, i, playerMainRenderLayoutConfig.LJ, playerMainRenderLayoutConfig.LJFF, i2, i3, z, playerMainRenderLayoutConfig.LJIIIZ, playerMainRenderLayoutConfig.LJIIJ);
    }

    public /* synthetic */ PlayerMainRenderLayoutConfig(int i, int i2, int i3, boolean z, float f, int i4) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, 0, (i4 & 16) != 0 ? true : z, (i4 & 32) != 0 ? 0.0f : f, 0, 0, false, false, null);
    }

    public PlayerMainRenderLayoutConfig(int i, int i2, int i3, int i4, boolean z, float f, int i5, int i6, boolean z2, boolean z3, C903150ZOk c903150ZOk) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = z;
        this.LJFF = f;
        this.LJI = i5;
        this.LJII = i6;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
        this.LJIIJ = c903150ZOk;
    }
}
