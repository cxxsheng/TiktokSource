package com.ss.android.ugc.aweme.aicreation;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_aigc_async_task_query_gap")
/* loaded from: classes2.dex */
public final class AICreationQueueQueryTaskInterval {
    public static final AICreationQueueQueryTaskInterval INSTANCE = new AICreationQueueQueryTaskInterval();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(61));

    public final int getValue() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
