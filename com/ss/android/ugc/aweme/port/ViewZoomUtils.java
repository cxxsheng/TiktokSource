package com.ss.android.ugc.aweme.port;

import X.C0QX4;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes9.dex */
public final class ViewZoomUtils {
    public static final ViewZoomUtils LIZ = new ViewZoomUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(356));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(265));

    public static void LJ(TextView textView, float f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        float textSize = textView.getTextSize();
        if (textSize > 0.0f) {
            textView.setTextSize(0, textSize * f);
        }
    }

    public static void LIZLLL(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getLayoutParams() == null) {
            return;
        }
        int i = view.getLayoutParams().width;
        int i2 = view.getLayoutParams().height;
        if (i > 0) {
            view.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(i * f);
        }
        if (i2 > 0) {
            view.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(i2 * f);
        }
    }

    public final void LIZ(ViewGroup view, float f, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(R.id.n96);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(tag, bool)) {
            view.setTag(R.id.n96, bool);
            view.addOnLayoutChangeListener(new C0QX4(view, z));
            LIZIZ(this, view, ((Number) LIZJ.getValue()).floatValue(), f, true, z, false, 32);
        }
    }

    public static void LIZJ(float f, float f2, View view, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(R.id.n95);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(tag, bool) && !z2) {
            return;
        }
        view.setTag(R.id.n95, bool);
        LIZLLL(f, view);
        if (f2 > 1.0f && (view instanceof TextView)) {
            LJ((TextView) view, f2);
        }
        if (z) {
            view.requestLayout();
        }
    }

    public static void LIZIZ(ViewZoomUtils viewZoomUtils, ViewGroup view, float f, float f2, boolean z, boolean z2, boolean z3, int i) {
        boolean z4 = z3;
        float f3 = f2;
        if ((i & 4) != 0) {
            f3 = 1.0f;
        }
        boolean z5 = true;
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) == 0) {
            z5 = z2;
        }
        if ((i & 32) != 0) {
            z4 = false;
        }
        viewZoomUtils.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (z5) {
            LIZJ(f, f3, view, false, z4);
        }
        int childCount = view.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(view, i2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            boolean z6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup;
            ViewZoomUtils viewZoomUtils2 = LIZ;
            if (z6) {
                LIZIZ(viewZoomUtils2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, f, f3, false, false, z4, 16);
            } else {
                LIZJ(f, f3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, false, z4);
            }
        }
        if (z) {
            view.requestLayout();
        }
    }
}
