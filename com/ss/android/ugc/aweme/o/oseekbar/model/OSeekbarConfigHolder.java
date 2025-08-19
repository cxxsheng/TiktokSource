package com.ss.android.ugc.aweme.o.oseekbar.model;

import X.C1682550tmE;
import X.C1682590tmI;
import android.graphics.Color;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class OSeekbarConfigHolder {
    public static boolean LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(584));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(583));
    public static final int LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public static SeekbarConfig LIZIZ() {
        SeekbarConfig seekbarConfig = new SeekbarConfig();
        BackgroundConfig backgroundConfig = seekbarConfig.getBackgroundConfig();
        if (backgroundConfig != null) {
            backgroundConfig.setAlpha(51);
        }
        BackgroundConfig backgroundConfig2 = seekbarConfig.getBackgroundConfig();
        if (backgroundConfig2 != null) {
            backgroundConfig2.setColor(-1);
        }
        ThumbConfig thumbConfig = seekbarConfig.getThumbConfig();
        if (thumbConfig != null) {
            thumbConfig.setColor(-1);
        }
        ThumbConfig thumbConfig2 = seekbarConfig.getThumbConfig();
        if (thumbConfig2 != null) {
            thumbConfig2.LIZ = C1682550tmE.LIZJ;
        }
        ThumbConfig thumbConfig3 = seekbarConfig.getThumbConfig();
        if (thumbConfig3 != null) {
            thumbConfig3.LIZIZ = C1682550tmE.LIZJ;
        }
        ThumbConfig thumbConfig4 = seekbarConfig.getThumbConfig();
        if (thumbConfig4 != null) {
            thumbConfig4.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ProgressConfig progressConfig = seekbarConfig.getProgressConfig();
        if (progressConfig != null) {
            progressConfig.setColor(-1);
        }
        seekbarConfig.LJFF = LIZLLL + C1682550tmE.LIZ;
        return seekbarConfig;
    }

    public static SeekbarConfig LIZJ() {
        SeekbarConfig seekbarConfig = new SeekbarConfig();
        BackgroundConfig backgroundConfig = seekbarConfig.getBackgroundConfig();
        if (backgroundConfig != null) {
            backgroundConfig.setAlpha(51);
        }
        BackgroundConfig backgroundConfig2 = seekbarConfig.getBackgroundConfig();
        if (backgroundConfig2 != null) {
            backgroundConfig2.setColor(-3684408);
        }
        BackgroundConfig backgroundConfig3 = seekbarConfig.getBackgroundConfig();
        if (backgroundConfig3 != null) {
            backgroundConfig3.LIZJ = true;
        }
        ThumbConfig thumbConfig = seekbarConfig.getThumbConfig();
        if (thumbConfig != null) {
            thumbConfig.setColor(-1);
        }
        ThumbConfig thumbConfig2 = seekbarConfig.getThumbConfig();
        if (thumbConfig2 != null) {
            thumbConfig2.LIZ = C1682550tmE.LIZLLL;
        }
        ThumbConfig thumbConfig3 = seekbarConfig.getThumbConfig();
        if (thumbConfig3 != null) {
            thumbConfig3.LIZIZ = C1682550tmE.LJI;
        }
        ThumbConfig thumbConfig4 = seekbarConfig.getThumbConfig();
        if (thumbConfig4 != null) {
            thumbConfig4.LIZJ = C1682550tmE.LIZIZ;
        }
        ProgressConfig progressConfig = seekbarConfig.getProgressConfig();
        if (progressConfig != null) {
            progressConfig.setAlpha(204);
        }
        ProgressConfig progressConfig2 = seekbarConfig.getProgressConfig();
        if (progressConfig2 != null) {
            progressConfig2.setColor(-1);
        }
        seekbarConfig.LJFF = LIZLLL + C1682550tmE.LJ;
        return seekbarConfig;
    }

    public static void LIZ(SeekbarConfig seekbarConfig) {
        if (seekbarConfig.getBackgroundConfig().LIZ < 0) {
            seekbarConfig.getBackgroundConfig().setAlpha(Color.alpha(seekbarConfig.getBackgroundConfig().LIZIZ));
        }
        if (seekbarConfig.getProgressConfig().LIZ < 0) {
            seekbarConfig.getProgressConfig().setAlpha(Color.alpha(seekbarConfig.getProgressConfig().LIZIZ));
        }
        C1682590tmI c1682590tmI = seekbarConfig.LIZJ;
        if (c1682590tmI.LIZ < 0) {
            c1682590tmI.LIZ = Color.alpha(c1682590tmI.LIZIZ);
        }
        if (seekbarConfig.getThumbConfig().LIZLLL < 0) {
            seekbarConfig.getThumbConfig().setAlpha(Color.alpha(seekbarConfig.getThumbConfig().LJ));
        }
    }
}
