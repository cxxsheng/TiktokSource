package com.ss.android.ugc.aweme.familiar.feed.pinch.experiment;

import X.C21620319cc;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.math.MathKt__MathJVMKt;

@ABKey("feed_pinch_enable_big_font")
/* loaded from: classes18.dex */
public final class PinchLargeFontExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(359));
    public static final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public static boolean LIZ() {
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (!LargeFontModeService.LIZ().isElderModeEnable() && C21620319cc.LIZIZ.LIZIZ() == FeedFontMode.SCALE_100) {
            return false;
        }
        return true;
    }
}
