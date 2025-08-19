package com.ss.android.ugc.aweme.marketing.impl;

import com.ss.android.ugc.aweme.local_test.services.IEcomWidgetService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DebugUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(356));

    public static boolean LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((IEcomWidgetService) value).ignoreFrequencyControl();
    }
}
