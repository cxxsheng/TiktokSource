package com.bytedance.android.shopping.utils;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class LargeFontModeUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(713));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(714));

    public static float LIZ() {
        if (((Number) LIZIZ.getValue()).intValue() == 1) {
            return ((Number) LIZ.getValue()).floatValue();
        }
        return 1.0f;
    }
}
