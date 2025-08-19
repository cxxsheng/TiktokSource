package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("enable_simple_publisher")
/* loaded from: classes9.dex */
public final class EnableSimplePublisher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(301));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(300));

    public static final int LIZJ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZJ() == 4 && LIZLLL()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZJ() == 2 && LIZLLL()) {
            return true;
        }
        return false;
    }
}
