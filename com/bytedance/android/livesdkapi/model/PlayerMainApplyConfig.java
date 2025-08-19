package com.bytedance.android.livesdkapi.model;

import X.C903150ZOk;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayerMainApplyConfig {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;
    public final C903150ZOk LJII;

    public PlayerMainApplyConfig() {
        this(0, 0, 0, 0, false, false, 0, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerMainApplyConfig)) {
            return false;
        }
        PlayerMainApplyConfig playerMainApplyConfig = (PlayerMainApplyConfig) obj;
        return this.LIZ == playerMainApplyConfig.LIZ && this.LIZIZ == playerMainApplyConfig.LIZIZ && this.LIZJ == playerMainApplyConfig.LIZJ && this.LIZLLL == playerMainApplyConfig.LIZLLL && this.LJ == playerMainApplyConfig.LJ && this.LJFF == playerMainApplyConfig.LJFF && this.LJI == playerMainApplyConfig.LJI && Intrinsics.areEqual(this.LJII, playerMainApplyConfig.LJII);
    }

    public final int hashCode() {
        int i = ((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31;
        C903150ZOk c903150ZOk = this.LJII;
        return i + (c903150ZOk == null ? 0 : c903150ZOk.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerMainApplyConfig(containerLeftMargin=");
        sb.append(this.LIZ);
        sb.append(", containerGravity=");
        sb.append(this.LIZIZ);
        sb.append(", containerVideoWidth=");
        sb.append(this.LIZJ);
        sb.append(", containerVideoHeight=");
        sb.append(this.LIZLLL);
        sb.append(", bgNeedUpdate=");
        sb.append(this.LJ);
        sb.append(", enableLandStyle=");
        sb.append(this.LJFF);
        sb.append(", containerTopMargin=");
        sb.append(this.LJI);
        sb.append(", displayRatio=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getBgNeedUpdate() {
        return this.LJ;
    }

    public final int getContainerGravity() {
        return this.LIZIZ;
    }

    public final int getContainerLeftMargin() {
        return this.LIZ;
    }

    public final int getContainerVideoHeight() {
        return this.LIZLLL;
    }

    public final int getContainerVideoWidth() {
        return this.LIZJ;
    }

    public final C903150ZOk getDisplayRatio() {
        return this.LJII;
    }

    public PlayerMainApplyConfig(int i, int i2, int i3, int i4, boolean z, boolean z2, int i5, C903150ZOk c903150ZOk, int i6) {
        i = (i6 & 1) != 0 ? 0 : i;
        i2 = (i6 & 2) != 0 ? 0 : i2;
        i3 = (i6 & 4) != 0 ? 0 : i3;
        i4 = (i6 & 8) != 0 ? 0 : i4;
        z = (i6 & 16) != 0 ? false : z;
        z2 = (i6 & 32) != 0 ? false : z2;
        i5 = (i6 & 64) != 0 ? -1 : i5;
        c903150ZOk = (i6 & 128) != 0 ? null : c903150ZOk;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = i5;
        this.LJII = c903150ZOk;
    }
}
