package com.ss.android.ugc.aweme.feedback;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedbackServiceProxy {
    public static final FeedbackServiceProxy INSTANCE = new FeedbackServiceProxy();
    public static final Lazy feedbackService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(908));
    public static final Lazy feedbackRuntimeBehaviorService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(907));

    public final IFeedbackRuntimeBehaviorService getFeedbackRuntimeBehaviorService() {
        Object value = feedbackRuntimeBehaviorService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IFeedbackRuntimeBehaviorService) value;
    }

    public final IFeedbackService getFeedbackService() {
        Object value = feedbackService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IFeedbackService) value;
    }
}
