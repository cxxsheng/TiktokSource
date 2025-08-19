package com.bytedance.dux.tools;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class DuxUnitExtensionKt {
    public static final float dp2px(float f) {
        return f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }

    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return MathKt__MathJVMKt.roundToInt(number.floatValue() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
    }

    public static final int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    public static final int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            return displayMetrics.widthPixels;
        }
        return 0;
    }

    public static final int LJ(int i) {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static final int dp2px(int i) {
        return (int) ((i * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final int LIZLLL(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return MathKt__MathJVMKt.roundToInt(f / context.getResources().getDisplayMetrics().density);
    }
}
