package com.ss.android.ugc.aweme.c2feed.exp;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

@ABKey("c2_card_large_font_exp")
/* loaded from: classes18.dex */
public final class C2CardLargeFontExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(54));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static float LIZIZ(float f, float f2, float f3) {
        float fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
        if (fontScale == FontMode.LargeFont115.getFontScale()) {
            return f2;
        }
        if (fontScale == FontMode.LargeFont130.getFontScale()) {
            return f3;
        }
        return f;
    }

    public static void LIZJ(DuxTextView duxTextView, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(duxTextView, "<this>");
        float fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
        if (fontScale == FontMode.LargeFont115.getFontScale()) {
            duxTextView.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else if (fontScale == FontMode.LargeFont130.getFontScale()) {
            duxTextView.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            duxTextView.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}
