package com.ss.android.ugc.aweme.abtest.bean;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("disable_mini_diversion")
/* loaded from: classes42.dex */
public final class DisableMiniDiversion {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(53));

    @JvmStatic
    public static final long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() > 0) {
            return true;
        }
        return false;
    }
}
