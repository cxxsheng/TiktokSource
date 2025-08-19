package com.ss.android.ugc.aweme.listen.v2.datasource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow", f = "ListenAwemeRecommendFlow.kt", i = {0, 0}, l = {116}, m = "request", n = {"this", "type"}, s = {"L$0", "L$1"})
/* loaded from: classes20.dex */
public final class ListenAwemeRecommendFlow$request$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ListenAwemeRecommendFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeRecommendFlow$request$1(ListenAwemeRecommendFlow listenAwemeRecommendFlow, Continuation<? super ListenAwemeRecommendFlow$request$1> continuation) {
        super(continuation);
        this.this$0 = listenAwemeRecommendFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Jl1(null, null, this);
    }
}
