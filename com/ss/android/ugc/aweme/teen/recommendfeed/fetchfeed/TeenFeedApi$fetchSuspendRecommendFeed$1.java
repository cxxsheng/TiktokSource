package com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi", f = "TeenFeedApi.kt", i = {0}, l = {85}, m = "fetchSuspendRecommendFeed", n = {"this"}, s = {"L$0"})
/* loaded from: classes22.dex */
public final class TeenFeedApi$fetchSuspendRecommendFeed$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TeenFeedApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenFeedApi$fetchSuspendRecommendFeed$1(TeenFeedApi teenFeedApi, Continuation<? super TeenFeedApi$fetchSuspendRecommendFeed$1> continuation) {
        super(continuation);
        this.this$0 = teenFeedApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(0, null, null, null, null, false, this);
    }
}
