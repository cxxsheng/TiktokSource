package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

@ABKey("enable_large_transaction_not_replace_intent")
/* loaded from: classes10.dex */
public final class EnableLargeTransactionNotReplaceIntent {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS315S0000000_17.get$arr$(87));

    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_large_transaction_not_replace_intent", 31744, false);
    }
}
