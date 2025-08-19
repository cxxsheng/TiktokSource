package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AutoPlayRepo {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(316));

    public static Keva LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ().getBoolean(key, false);
    }

    public static void LIZJ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ().storeBoolean(key, z);
    }
}
