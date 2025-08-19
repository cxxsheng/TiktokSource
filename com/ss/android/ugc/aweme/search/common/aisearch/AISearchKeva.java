package com.ss.android.ugc.aweme.search.common.aisearch;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class AISearchKeva {
    public static Boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(659));

    public static boolean LIZ() {
        Boolean bool = LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(((Keva) LIZIZ.getValue()).getBoolean("is_first_open", true));
        LIZ = boolValueOf;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }
}
