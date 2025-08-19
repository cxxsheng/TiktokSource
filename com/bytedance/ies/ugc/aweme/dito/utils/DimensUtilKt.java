package com.bytedance.ies.ugc.aweme.dito.utils;

import android.content.Context;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DimensUtilKt {
    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), ApplicationUtil.LIZ().getResources().getDisplayMetrics());
    }

    public static final int LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), ApplicationUtil.LIZ().getResources().getDisplayMetrics());
    }

    public static final int getPx2Dp(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) ((number.floatValue() / ApplicationUtil.LIZ().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final int dp2Px(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
