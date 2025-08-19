package com.ss.android.ugc.aweme.aicreation;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_aigc_async_task_query_limit")
/* loaded from: classes2.dex */
public final class AICreationQueueQueryTaskSize {
    public static final AICreationQueueQueryTaskSize INSTANCE = new AICreationQueueQueryTaskSize();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(62));

    public final int getValue() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
