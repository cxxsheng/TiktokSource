package com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent", f = "SearchAiBottomAgent.kt", i = {0}, l = {233}, m = "handleGetAiAgentInfo", n = {"this"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class SearchAiBottomAgent$handleGetAiAgentInfo$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SearchAiBottomAgent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiBottomAgent$handleGetAiAgentInfo$1(SearchAiBottomAgent searchAiBottomAgent, Continuation<? super SearchAiBottomAgent$handleGetAiAgentInfo$1> continuation) {
        super(continuation);
        this.this$0 = searchAiBottomAgent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
