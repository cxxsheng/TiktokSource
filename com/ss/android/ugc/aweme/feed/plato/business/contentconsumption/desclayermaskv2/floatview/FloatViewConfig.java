package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes20.dex */
public final class FloatViewConfig {
    public final float LIZ;
    public final float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public float LJIILLIIL;
    public float LJIIZILJ;
    public float LJIJ;
    public float LJIJI;
    public float LJIJJ;
    public float LJIJJLI;
    public final boolean LJIL;
    public int LJJ;
    public boolean LJJI;
    public long LJJIFFI;
    public long LJJII;
    public boolean LJJIII;
    public final boolean LJJIIJ;
    public boolean LJJIIJZLJL;

    public FloatViewConfig() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Boolean.valueOf(this.LJIILIIL), Float.valueOf(this.LJIILJJIL), Float.valueOf(this.LJIILL), Float.valueOf(this.LJIILLIIL), Float.valueOf(this.LJIIZILJ), Float.valueOf(this.LJIJ), Float.valueOf(this.LJIJI), Float.valueOf(this.LJIJJ), Float.valueOf(this.LJIJJLI), Boolean.valueOf(this.LJIL), Integer.valueOf(this.LJJ), Boolean.valueOf(this.LJJI), Long.valueOf(this.LJJIFFI), Long.valueOf(this.LJJII), Boolean.valueOf(this.LJJIII), Boolean.valueOf(this.LJJIIJ), Boolean.valueOf(this.LJJIIJZLJL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FloatViewConfig) {
            return CheckNpe.checkEqual(((FloatViewConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatViewConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final void setAdsorptionLeftEnd(float f) {
        this.LJIILL = f;
    }

    public final void setAdsorptionLeftFlag(boolean z) {
        this.LJIIJ = z;
    }

    public final void setAdsorptionLeftStart(float f) {
        this.LJIILJJIL = f;
    }

    public final void setDragFlag(boolean z) {
        this.LJJIII = z;
    }

    public final void setNeedLRWeltWhenDrag(boolean z) {
        this.LJJIIJZLJL = z;
    }

    public FloatViewConfig(int i) {
        this.LIZ = 0.0f;
        this.LIZIZ = 0.0f;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
        this.LJ = 0.0f;
        this.LJFF = 0.0f;
        this.LJI = 0.0f;
        this.LJII = 0.0f;
        this.LJIIIIZZ = 0.0f;
        this.LJIIIZ = 0.0f;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LJIIL = false;
        this.LJIILIIL = false;
        this.LJIILJJIL = 0.0f;
        this.LJIILL = Float.MAX_VALUE;
        this.LJIILLIIL = 0.0f;
        this.LJIIZILJ = Float.MAX_VALUE;
        this.LJIJ = 0.0f;
        this.LJIJI = Float.MAX_VALUE;
        this.LJIJJ = 0.0f;
        this.LJIJJLI = Float.MAX_VALUE;
        this.LJIL = false;
        this.LJJ = 1;
        this.LJJI = true;
        this.LJJIFFI = 250L;
        this.LJJII = 500L;
        this.LJJIII = true;
        this.LJJIIJ = false;
        this.LJJIIJZLJL = false;
    }
}
