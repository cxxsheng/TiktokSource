package com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar;

import X.InterpolatorC729380ScX;
import android.animation.ArgbEvaluator;
import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TeenSeekBarAnimateState {
    public static final TeenSeekBarAnimateState LJIILJJIL;
    public static final TeenSeekBarAnimateState LJIILL;
    public static final TeenSeekBarAnimateState LJIILLIIL;
    public static final TeenSeekBarAnimateState LJIIZILJ;
    public static final TeenSeekBarAnimateState LJIJ;
    public static final Lazy<ArgbEvaluator> LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(225));
    public final float LIZ;
    public final float LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final float LJIIJ;
    public final boolean LJIIJJI;
    public final Interpolator LJIIL;
    public final long LJIILIIL;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public TeenSeekBarAnimateState() {
        float f = 0.0f;
        long j = 0;
        this(f, f, j, 0, (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), f, (boolean) (0 == true ? 1 : 0), j, 16383);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), this.LJIIL, Long.valueOf(this.LJIILIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TeenSeekBarAnimateState) {
            return CheckNpe.checkEqual(((TeenSeekBarAnimateState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenSeekBarAnimateState:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        float f = 0.0f;
        long j = 0;
        float f2 = 0.0f;
        long j2 = 0;
        LJIILJJIL = new TeenSeekBarAnimateState(f, f, j, 0, (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), 87, (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), f, (boolean) (0 == true ? 1 : 0), j, 16255);
        float f3 = 0.0f;
        float f4 = 0.0f;
        double d = 10;
        int i = 255;
        int i2 = 872415231;
        double d2 = 6;
        double d3 = 0;
        long j3 = 0;
        LJIILL = new TeenSeekBarAnimateState(f2, f2, j2, 0, UnitUtils.dp2px(d), i, i2, (int) (0 == true ? 1 : 0), UnitUtils.dp2px(d2), UnitUtils.dp2px(d2), UnitUtils.dp2px(d3), (boolean) (0 == true ? 1 : 0), j2, 14479);
        LJIILLIIL = new TeenSeekBarAnimateState(f3, f3, 0L, 0, UnitUtils.dp2px(d), i, i2, (int) (0 == true ? 1 : 0), UnitUtils.dp2px(d2), UnitUtils.dp2px(d2), UnitUtils.dp2px(d3), (boolean) (0 == true ? 1 : 0), 4278242500L, 6287);
        double d4 = 18;
        int i3 = 204;
        int i4 = -13092808;
        double d5 = 8;
        double d6 = 16;
        LJIIZILJ = new TeenSeekBarAnimateState(f4, f4, j3, (int) (0 == true ? 1 : 0), UnitUtils.dp2px(d4), i3, i4, (int) (0 == true ? 1 : 0), UnitUtils.dp2px(d5), UnitUtils.dp2px(d6), f4, (boolean) (0 == true ? 1 : 0), j3, 15503);
        LJIJ = new TeenSeekBarAnimateState(f4, f4, 0L, (int) (0 == true ? 1 : 0), UnitUtils.dp2px(d4), i3, i4, (int) (0 == true ? 1 : 0), UnitUtils.dp2px(d5), UnitUtils.dp2px(d6), f4, (boolean) (0 == true ? 1 : 0), 4278242500L, 7311);
    }

    public TeenSeekBarAnimateState(float f, float f2, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, float f3, boolean z, Interpolator interpolator, long j2) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = i5;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = i7;
        this.LJIIJ = f3;
        this.LJIIJJI = z;
        this.LJIIL = interpolator;
        this.LJIILIIL = j2;
    }

    public /* synthetic */ TeenSeekBarAnimateState(float f, float f2, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, float f3, boolean z, long j2, int i8) {
        InterpolatorC729380ScX interpolatorC729380ScX;
        long j3 = j2;
        boolean z2 = z;
        int iDp2px = i6;
        int i9 = i5;
        int iDp2px2 = i2;
        int i10 = i3;
        int i11 = i4;
        int i12 = i;
        int iDp2px3 = i7;
        long j4 = j;
        float f4 = f2;
        float f5 = f3;
        float f6 = (i8 & 1) != 0 ? 1.0f : f;
        f4 = (i8 & 2) != 0 ? 1.0f : f4;
        j4 = (i8 & 4) != 0 ? 400L : j4;
        i12 = (i8 & 8) != 0 ? 0 : i12;
        iDp2px2 = (i8 & 16) != 0 ? UnitUtils.dp2px(8) : iDp2px2;
        i10 = (i8 & 32) != 0 ? 51 : i10;
        i11 = (i8 & 64) != 0 ? 352321535 : i11;
        i9 = (i8 & 128) != 0 ? 255 : i9;
        iDp2px = (i8 & 256) != 0 ? UnitUtils.dp2px(4) : iDp2px;
        iDp2px3 = (i8 & 512) != 0 ? UnitUtils.dp2px(4) : iDp2px3;
        f5 = (i8 & 1024) != 0 ? 0.0f : f5;
        z2 = (i8 & 2048) != 0 ? false : z2;
        if ((i8 & 4096) != 0) {
            interpolatorC729380ScX = new InterpolatorC729380ScX(4.0f);
        } else {
            interpolatorC729380ScX = null;
        }
        this(f6, f4, j4, i12, iDp2px2, i10, i11, i9, iDp2px, iDp2px3, f5, z2, interpolatorC729380ScX, (i8 & 8192) != 0 ? 4294967295L : j3);
    }
}
