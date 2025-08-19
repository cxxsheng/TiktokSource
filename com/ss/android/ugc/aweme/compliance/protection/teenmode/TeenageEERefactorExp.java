package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("teenage_exit_enter_refactor_exp")
/* loaded from: classes13.dex */
public final class TeenageEERefactorExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(430));

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static Object LIZ(Function0 old, Function0 function0) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(function0, "new");
        if (LIZIZ()) {
            return function0.invoke();
        }
        return old.invoke();
    }
}
