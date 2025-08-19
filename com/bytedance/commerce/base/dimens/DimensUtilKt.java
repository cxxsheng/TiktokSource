package com.bytedance.commerce.base.dimens;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import com.bytedance.commerce.base.context.ApplicationUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DimensUtilKt {
    public static final int getDp(Number number) {
        float fFloatValue = number.floatValue();
        Resources resources = ApplicationUtil.INSTANCE.getApplication().getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "ApplicationUtil.application.resources");
        return (int) TypedValue.applyDimension(1, fFloatValue, resources.getDisplayMetrics());
    }

    public static final int dp2Px(Context context, float f) {
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        return (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }
}
