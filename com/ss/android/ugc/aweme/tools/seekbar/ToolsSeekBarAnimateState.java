package com.ss.android.ugc.aweme.tools.seekbar;

import X.C1098904Bk;
import X.C1501905na;
import X.InterpolatorC729390ScY;
import android.animation.ArgbEvaluator;
import android.view.animation.Interpolator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ToolsSeekBarAnimateState {
    public static final Lazy<InterpolatorC729390ScY> LJIIZILJ;
    public static final int LJIJ;
    public static final ToolsSeekBarAnimateState LJIJI;
    public static final ToolsSeekBarAnimateState LJIJJ;
    public static final ToolsSeekBarAnimateState LJIJJLI;
    public static final Lazy<ArgbEvaluator> LJIL;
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
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final float LJIILIIL;
    public final float LJIILJJIL;
    public final boolean LJIILL;
    public final Interpolator LJIILLIIL;

    public ToolsSeekBarAnimateState() {
        this(0.0f, 0.0f, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, false, 131071);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Float.valueOf(this.LJIILIIL), Float.valueOf(this.LJIILJJIL), Boolean.valueOf(this.LJIILL), this.LJIILLIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ToolsSeekBarAnimateState) {
            return CheckNpe.checkEqual(((ToolsSeekBarAnimateState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToolsSeekBarAnimateState:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    static {
        new Object() { // from class: X.1HTq
        };
        LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(725));
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80151415");
        LJIJ = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        LJIJI = new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(34), 255, 872415231, 0, C1098904Bk.LIZIZ(0), C1098904Bk.LIZIZ(0), 0.0f, 0.0f, false, 123983);
        LJIJJ = new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(36), 255, 872415231, 0, C1098904Bk.LIZIZ(6), C1098904Bk.LIZIZ(6), 0.0f, 0.0f, false, 123983);
        LJIJJLI = new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(43), 204, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 0, C1098904Bk.LIZIZ(8), C1098904Bk.LIZIZ(15), 0.0f, C1098904Bk.LIZIZ(0), false, 74831);
        LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(228));
    }

    public ToolsSeekBarAnimateState(float f, float f2, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f3, float f4, boolean z, Interpolator interpolator) {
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
        this.LJIIJ = i8;
        this.LJIIJJI = i9;
        this.LJIIL = i10;
        this.LJIILIIL = f3;
        this.LJIILJJIL = f4;
        this.LJIILL = z;
        this.LJIILLIIL = interpolator;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ToolsSeekBarAnimateState(float f, float f2, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f3, float f4, boolean z, int i11) {
        InterpolatorC729390ScY value;
        f = (i11 & 1) != 0 ? 1.0f : f;
        f2 = (i11 & 2) != 0 ? 1.0f : f2;
        j = (i11 & 4) != 0 ? 400L : j;
        i = (i11 & 8) != 0 ? 0 : i;
        i2 = (i11 & 16) != 0 ? 0 : i2;
        i3 = (i11 & 32) != 0 ? 0 : i3;
        i4 = (i11 & 64) != 0 ? C1098904Bk.LIZIZ(2) : i4;
        i5 = (i11 & 128) != 0 ? C1098904Bk.LIZIZ(20) : i5;
        i6 = (i11 & 256) != 0 ? 51 : i6;
        i7 = (i11 & 512) != 0 ? 1476395007 : i7;
        i8 = (i11 & 1024) != 0 ? 255 : i8;
        i9 = (i11 & 2048) != 0 ? C1098904Bk.LIZIZ(4) : i9;
        i10 = (i11 & 4096) != 0 ? C1098904Bk.LIZIZ(4) : i10;
        f3 = (i11 & 8192) != 0 ? C1501905na.LIZLLL(4) : f3;
        f4 = (i11 & 16384) != 0 ? 0.0f : f4;
        z = (32768 & i11) != 0 ? false : z;
        if ((i11 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            value = LJIIZILJ.getValue();
        } else {
            value = null;
        }
        this(f, f2, j, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, f3, f4, z, value);
    }
}
