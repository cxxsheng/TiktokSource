package com.ss.android.ugc.aweme.search.component.ui.utils;

import X.C938603ev;
import Y.AUListenerS191S0100000_3;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class SearchAiViewUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(822));

    public static void LIZJ(TextView textView) {
        if (textView != null) {
            float textSize = textView.getTextSize();
            float fFloatValue = ((Number) LIZ.getValue()).floatValue();
            if (fFloatValue > 0.0f) {
                textSize *= fFloatValue;
            }
            textView.setTextSize(0, textSize);
        }
    }

    public static void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable background = view.getBackground();
        if (background != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(background.getAlpha(), 255);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(background, 52));
            valueAnimatorOfInt.start();
        }
    }

    public static void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable background = view.getBackground();
        if (background != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(background.getAlpha(), 0);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(background, 53));
            valueAnimatorOfInt.start();
        }
    }

    public static float LIZLLL(float f) {
        float fontScale;
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILargeFontModeService.class));
        if (iLargeFontModeService != null && (fontMode = iLargeFontModeService.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
        } else {
            fontScale = 1.0f;
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(Float.valueOf(C938603ev.LIZ(13)), new Pair(Float.valueOf(C938603ev.LIZ(14)), Float.valueOf(C938603ev.LIZ(15)))), TuplesKt.to(Float.valueOf(C938603ev.LIZ(15)), new Pair(Float.valueOf(C938603ev.LIZ(16)), Float.valueOf(C938603ev.LIZ(17)))));
        if (fontScale > 1.0f) {
            if (fontScale <= 1.15f) {
                Pair pair = (Pair) mapMapOf.get(Float.valueOf(f));
                if (pair != null) {
                    return ((Number) pair.getFirst()).floatValue();
                }
                return f;
            }
            Pair pair2 = (Pair) mapMapOf.get(Float.valueOf(f));
            if (pair2 == null) {
                return f;
            }
            return ((Number) pair2.getSecond()).floatValue();
        }
        return f;
    }
}
