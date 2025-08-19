package com.ss.android.ugc.aweme.feed.ui.seekbar;

import X.C0XUJ;
import X.C1681850tl6;
import X.C217800lx;
import X.C23573095k;
import X.C3111012k;
import X.InterpolatorC836940Wld;
import android.animation.ArgbEvaluator;
import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.experiment.SeekBarUiLighterAB;
import com.ss.android.ugc.aweme.experiment.SeekBarWeakenAB;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarAlignDraggingAndActiveAB;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarChapterEnhanceAB;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarTrackingPlayProgressAb;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeekBarAnimateState {
    public static final C1681850tl6 LJJ = new C1681850tl6();
    public static final Lazy<C0XUJ> LJJI;
    public static final Lazy<InterpolatorC836940Wld> LJJIFFI;
    public static final Lazy<InterpolatorC836940Wld> LJJII;
    public static final Interpolator LJJIII;
    public static final SeekBarAnimateState LJJIIJ;
    public static final SeekBarAnimateState LJJIIJZLJL;
    public static final SeekBarAnimateState LJJIIZ;
    public static final SeekBarAnimateState LJJIIZI;
    public static final SeekBarAnimateState LJJIJ;
    public static final SeekBarAnimateState LJJIJIIJI;
    public static final SeekBarAnimateState LJJIJIIJIL;
    public static final SeekBarAnimateState LJJIJIL;
    public static final SeekBarAnimateState LJJIJL;
    public static final SeekBarAnimateState LJJIJLIJ;
    public static final SeekBarAnimateState LJJIL;
    public static final SeekBarAnimateState LJJIZ;
    public static final SeekBarAnimateState LJJJ;
    public static final SeekBarAnimateState LJJJI;
    public static final SeekBarAnimateState LJJJIL;
    public static final SeekBarAnimateState LJJJJ;
    public static final SeekBarAnimateState LJJJJI;
    public static final SeekBarAnimateState LJJJJIZL;
    public static final SeekBarAnimateState LJJJJJ;
    public static final SeekBarAnimateState LJJJJJL;
    public static final SeekBarAnimateState LJJJJL;
    public static final SeekBarAnimateState LJJJJLI;
    public static final SeekBarAnimateState LJJJJLL;
    public static final SeekBarAnimateState LJJJJZ;
    public static final SeekBarAnimateState LJJJJZI;
    public static final SeekBarAnimateState LJJJLIIL;
    public static final int LJJJLL;
    public static final int LJJJLZIJ;
    public static final int LJJJZ;
    public static final int LJJL;
    public static final int LJJLI;
    public static final int LJJLIIIIJ;
    public static final int LJJLIIIJ;
    public static final SeekBarAnimateState LJJLIIIJILLIZJL;
    public static final SeekBarAnimateState LJJLIIIJJI;
    public static final Lazy<SeekBarAnimateState> LJJLIIIJJIZ;
    public static final SeekBarAnimateState LJJLIIIJL;
    public static final SeekBarAnimateState LJJLIIIJLJLI;
    public static final SeekBarAnimateState LJJLIIIJLLLLLLLZ;
    public static final Lazy<ArgbEvaluator> LJJLIIJ;
    public final int LIZ;
    public final float LIZIZ;
    public float LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final long LJIIJJI;
    public int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final float LJIILL;
    public final float LJIILLIIL;
    public final boolean LJIIZILJ;
    public final Interpolator LJIJ;
    public final long LJIJI;
    public final int LJIJJ;
    public String LJIJJLI;
    public boolean LJIL;

    static {
        Lazy<C0XUJ> lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(412));
        LJJI = lazy;
        Lazy<InterpolatorC836940Wld> lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(411));
        LJJIFFI = lazy2;
        LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(413));
        C0XUJ value = C3111012k.LIZ ? lazy2.getValue() : lazy.getValue();
        LJJIII = value;
        int iLIZLLL = C23573095k.LIZLLL(10);
        int iLIZLLL2 = C23573095k.LIZLLL(10);
        long j = C217800lx.LIZ;
        LJJIIJ = new SeekBarAnimateState(0, 0.0f, 0.0f, j, 0, iLIZLLL, iLIZLLL2, 0, 0, 0, 520093695, 0L, 0, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8121234);
        long j2 = ((Number) SeekBarWeakenAB.LIZ.getValue()).intValue() == 3 ? 600L : j;
        LJJIIJZLJL = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, 0, 76, 520093695, 0L, 87, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8120726);
        LJJIIZ = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, 0, 76, 872415231, 0L, 87, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8120726);
        LJJIIZI = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, 0, 153, 1291845631, 4293322470L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118678);
        LJJIJ = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, 0, 128, 1090519039, 4291217094L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118678);
        LJJIJIIJI = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, 0, 102, 872415231, 4289111718L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118678);
        LJJIJIIJIL = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, 0, 76, 654311423, 4286019447L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118678);
        LJJIJIL = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, 0, 51, 654311423, 4283782485L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118678);
        LJJIJL = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, SeekBarUiLighterAB.LIZIZ() ? C23573095k.LIZLLL(19) : C23573095k.LIZLLL(18), 178, 1291845631, 4294177780L, 255, SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), 0.0f, 0.0f, false, value, 0L, 0, 8093846);
        LJJIJLIJ = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, SeekBarUiLighterAB.LIZIZ() ? C23573095k.LIZLLL(19) : C23573095k.LIZLLL(18), 153, 1090519039, 4294177780L, 255, SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), 0.0f, 0.0f, false, value, 0L, 0, 8093846);
        LJJIL = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, SeekBarUiLighterAB.LIZIZ() ? C23573095k.LIZLLL(19) : C23573095k.LIZLLL(18), 128, 872415231, 4294177780L, 255, SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), 0.0f, 0.0f, false, value, 0L, 0, 8093846);
        LJJIZ = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, SeekBarUiLighterAB.LIZIZ() ? C23573095k.LIZLLL(19) : C23573095k.LIZLLL(18), 102, 654311423, 4294177780L, 255, SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), 0.0f, 0.0f, false, value, 0L, 0, 8093846);
        LJJJ = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, SeekBarUiLighterAB.LIZIZ() ? C23573095k.LIZLLL(19) : C23573095k.LIZLLL(18), 76, 654311423, 4294177780L, 255, SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), 0.0f, 0.0f, false, value, 0L, 0, 8093846);
        LJJJI = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, SeekBarUiLighterAB.LIZIZ() ? C23573095k.LIZLLL(19) : C23573095k.LIZLLL(18), 102, 536870911, 4294177780L, 255, SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), 0.0f, 0.0f, false, value, 0L, 0, 8093846);
        LJJJIL = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, 0, 0, 0, SeekBarUiLighterAB.LIZIZ() ? C23573095k.LIZLLL(19) : C23573095k.LIZLLL(18), 102, 536870911, 4294177780L, 255, SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), SeekBarUiLighterAB.LIZ() ? C23573095k.LIZLLL(5) : C23573095k.LIZLLL(4), 0.0f, 0.0f, false, value, 0L, 0, 8093942);
        LJJJJ = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, 0, 0, 0, 0, 153, 1291845631, 4293322470L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118774);
        LJJJJI = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, 0, 0, 0, 0, 128, 1090519039, 4291217094L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118774);
        LJJJJIZL = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, 0, 0, 0, 0, 102, 872415231, 4289111718L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118774);
        LJJJJJ = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, 0, 0, 0, 0, 76, 654311423, 4286019447L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118774);
        LJJJJJL = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, 0, 0, 0, 0, 51, 654311423, 4283782485L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118774);
        LJJJJL = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, 0, 0, 0, 0, 76, 536870911, 4289703855L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118774);
        LJJJJLI = new SeekBarAnimateState(0, 0.0f, 0.0f, j2, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, 0, 76, 536870911, 4289703855L, 255, 0, 0, 0.0f, 0.0f, false, value, 0L, 0, 8118678);
        int iLIZLLL3 = SeekBarWeakenAB.LIZ() ? C23573095k.LIZLLL(8) : C23573095k.LIZLLL(6);
        LJJJJLL = new SeekBarAnimateState(2, 0.0f, 0.0f, j, 0, 0, 0, 0, C23573095k.LIZLLL(20), SeekBarChapterEnhanceAB.LIZ() ? 191 : 255, 872415231, 0L, 0, iLIZLLL3, iLIZLLL3, 0.0f, 0.0f, false, value, 0L, 0, 8100086);
        LJJJJZ = new SeekBarAnimateState(2, 0.0f, 0.0f, j, 0, 0, 0, 0, C23573095k.LIZLLL(20), 255, 872415231, 0L, 0, iLIZLLL3, iLIZLLL3, 0.0f, 0.0f, false, value, 4278242500L, 0, 7575798);
        LJJJJZI = new SeekBarAnimateState(2, 0.0f, 0.0f, j, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, C23573095k.LIZLLL(20), SeekBarChapterEnhanceAB.LIZ() ? 191 : 255, 872415231, 0L, 0, iLIZLLL3, iLIZLLL3, 0.0f, 0.0f, false, value, 0L, 0, 8099990);
        LJJJLIIL = new SeekBarAnimateState(2, 0.0f, 0.0f, j, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, C23573095k.LIZLLL(20), 255, 872415231, 0L, 0, iLIZLLL3, iLIZLLL3, 0.0f, 0.0f, false, value, 4278242500L, 0, 7575702);
        int iLIZLLL4 = SeekBarWeakenAB.LIZIZ() ? C23573095k.LIZLLL(24) : SeekBarWeakenAB.LIZ() ? C23573095k.LIZLLL(20) : C23573095k.LIZLLL(28);
        LJJJLL = iLIZLLL4;
        int iLIZLLL5 = (!SeekBarWeakenAB.LIZIZ() && SeekBarWeakenAB.LIZ()) ? C23573095k.LIZLLL(8) : C23573095k.LIZLLL(8);
        LJJJLZIJ = iLIZLLL5;
        int iLIZLLL6 = SeekBarWeakenAB.LIZIZ() ? C23573095k.LIZLLL(12) : SeekBarWeakenAB.LIZ() ? C23573095k.LIZLLL(8) : C23573095k.LIZLLL(16);
        LJJJZ = iLIZLLL6;
        LJJL = SeekBarWeakenAB.LIZIZ() ? C23573095k.LIZLLL(6) : SeekBarWeakenAB.LIZ() ? C23573095k.LIZLLL(4) : C23573095k.LIZLLL(8);
        LJJLI = SeekBarWeakenAB.LIZIZ() ? C23573095k.LIZLLL(8) : SeekBarWeakenAB.LIZ() ? C23573095k.LIZLLL(4) : C23573095k.LIZLLL(12);
        int i = ((Boolean) SeekBarAlignDraggingAndActiveAB.LIZ.getValue()).booleanValue() ? 654311423 : -13092808;
        LJJLIIIIJ = i;
        int i2 = SeekBarTrackingPlayProgressAb.LIZJ ? 87 : 204;
        LJJLIIIJ = i2;
        SeekBarAnimateState seekBarAnimateState = new SeekBarAnimateState(1, 0.0f, 0.0f, j, 0, 0, 0, 0, iLIZLLL4, i2, i, 0L, 0, iLIZLLL5, iLIZLLL6, 0.0f, 0.0f, false, value, 0L, 0, 8100086);
        LJJLIIIJILLIZJL = new SeekBarAnimateState(1, 0.0f, 0.0f, j, 0, 0, 0, 0, iLIZLLL4, i2, i, 0L, 0, iLIZLLL5, iLIZLLL6, 0.0f, 0.0f, false, value, 4278242500L, 0, 7575798);
        LJJLIIIJJI = new SeekBarAnimateState(1, 0.0f, 0.0f, j, 0, C23573095k.LIZLLL(10), C23573095k.LIZLLL(10), 0, iLIZLLL4, i2, i, 0L, 0, iLIZLLL5, iLIZLLL6, 0.0f, 0.0f, false, value, 0L, 0, 8099990);
        LJJLIIIJJIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(410));
        LJJLIIIJL = new SeekBarAnimateState(1, 0.0f, 0.0f, j, 0, 0, 0, 0, C23573095k.LIZLLL(28), i2, i, 0L, 0, C23573095k.LIZLLL(24), C23573095k.LIZLLL(24), C23573095k.LIZIZ(24), 0.0f, false, value, 0L, 0, 8067318);
        LJJLIIIJLJLI = new SeekBarAnimateState(1, 0.0f, 0.0f, j, C23573095k.LIZLLL(4), 0, 0, 0, C23573095k.LIZLLL(40), i2, i, 0L, 0, C23573095k.LIZLLL(6), C23573095k.LIZLLL(31), 0.0f, C23573095k.LIZIZ(16), true, value, 0L, 0, 7903462);
        LJJLIIIJLLLLLLLZ = seekBarAnimateState;
        LJJLIIJ = LazyKt__LazyJVMKt.lazy((SeekBarAnimateState$Companion$argbEvaluator$2) new Function0<ArgbEvaluator>() { // from class: com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState$Companion$argbEvaluator$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ArgbEvaluator invoke() {
                return new ArgbEvaluator();
            }
        });
    }

    public final SeekBarAnimateState LIZ() {
        return new SeekBarAnimateState(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJ, this.LJIJJLI, this.LJIL);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SeekBarAnimateState(int i, float f, float f2, long j, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, int i10, int i11, float f3, float f4, boolean z, Interpolator interpolator, long j3, int i12, int i13) {
        int i14 = i12;
        boolean z2 = z;
        float f5 = f4;
        int iLIZLLL = i11;
        int iLIZLLL2 = i10;
        int i15 = i9;
        int i16 = i7;
        int i17 = i8;
        long j4 = j3;
        int iLIZLLL3 = i6;
        float fLIZIZ = f3;
        int iLIZLLL4 = i5;
        int i18 = i4;
        int i19 = i2;
        long j5 = j;
        float f6 = f2;
        C0XUJ value = interpolator;
        int i20 = i3;
        long j6 = j2;
        float f7 = (i13 & 2) != 0 ? 1.0f : f;
        f6 = (i13 & 4) != 0 ? 1.0f : f6;
        j5 = (i13 & 8) != 0 ? 400L : j5;
        i19 = (i13 & 16) != 0 ? 0 : i19;
        i20 = (i13 & 32) != 0 ? 0 : i20;
        i18 = (i13 & 64) != 0 ? 0 : i18;
        iLIZLLL4 = (i13 & 128) != 0 ? C23573095k.LIZLLL(3) : iLIZLLL4;
        iLIZLLL3 = (i13 & 256) != 0 ? C23573095k.LIZLLL(18) : iLIZLLL3;
        i16 = (i13 & 512) != 0 ? 51 : i16;
        i17 = (i13 & 1024) != 0 ? 352321535 : i17;
        j6 = (i13 & 2048) != 0 ? 4294967295L : j6;
        i15 = (i13 & 4096) != 0 ? 255 : i15;
        iLIZLLL2 = (i13 & 8192) != 0 ? C23573095k.LIZLLL(4) : iLIZLLL2;
        iLIZLLL = (i13 & 16384) != 0 ? C23573095k.LIZLLL(4) : iLIZLLL;
        fLIZIZ = (32768 & i13) != 0 ? C23573095k.LIZIZ(4) : fLIZIZ;
        f5 = (65536 & i13) != 0 ? 0.0f : f5;
        z2 = (131072 & i13) != 0 ? false : z2;
        if ((262144 & i13) != 0) {
            LJJ.getClass();
            value = LJJI.getValue();
        }
        this(i, f7, f6, j5, i19, i20, i18, iLIZLLL4, iLIZLLL3, i16, i17, j6, i15, iLIZLLL2, iLIZLLL, fLIZIZ, f5, z2, value, (524288 & i13) != 0 ? 4294967295L : j4, (i13 & 1048576) != 0 ? -1 : i14, null, false);
    }

    public SeekBarAnimateState(int i, float f, float f2, long j, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, int i10, int i11, float f3, float f4, boolean z, Interpolator interpolator, long j3, int i12, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = j;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = i5;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = i7;
        this.LJIIJ = i8;
        this.LJIIJJI = j2;
        this.LJIIL = i9;
        this.LJIILIIL = i10;
        this.LJIILJJIL = i11;
        this.LJIILL = f3;
        this.LJIILLIIL = f4;
        this.LJIIZILJ = z;
        this.LJIJ = interpolator;
        this.LJIJI = j3;
        this.LJIJJ = i12;
        this.LJIJJLI = str;
        this.LJIL = z2;
    }
}
