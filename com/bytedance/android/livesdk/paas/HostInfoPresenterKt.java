package com.bytedance.android.livesdk.paas;

import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class HostInfoPresenterKt {
    public static final <T> CallResult<T> onSaaS(CallScope<T> callScope, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(callScope, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return callScope.getCallResult();
    }
}
