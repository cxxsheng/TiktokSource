package com.ss.android.ugc.aweme.c2page.common.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow", f = "C2FeedAbsFlow.kt", i = {0, 0}, l = {344}, m = "request", n = {"this", "requestParams"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class C2FeedAbsFlow$request$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C2FeedAbsFlow<PARAM, RESP, K> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2FeedAbsFlow$request$1(C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow, Continuation<? super C2FeedAbsFlow$request$1> continuation) {
        super(continuation);
        this.this$0 = c2FeedAbsFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Wl1(null, this);
    }
}
