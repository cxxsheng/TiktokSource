package com.bytedance.ott.sourceui.api.utils;

import android.content.Context;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CastSourceUIUtilsKt {
    public static final float dip2Px(Context context, float f) {
        if (context != null) {
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "this.resources");
            return (f * resources.getDisplayMetrics().density) + 0.5f;
        }
        return 0.0f;
    }
}
