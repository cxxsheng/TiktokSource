package com.ss.android.ugc.aweme.feature.api;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public interface SmartByteBenchService {
    Object getByteBenchScore(String str);

    public static final class Holder {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(338));

        public static SmartByteBenchService LIZ() {
            Object value = LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (SmartByteBenchService) value;
        }
    }
}
