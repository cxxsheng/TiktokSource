package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule", f = "SearchAiLoadHistoryModule.kt", i = {0, 0}, l = {618}, m = "updateHistory", n = {"this", "toUpdate"}, s = {"L$0", "L$1"})
/* loaded from: classes20.dex */
public final class SearchAiLoadHistoryModule$updateHistory$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SearchAiLoadHistoryModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiLoadHistoryModule$updateHistory$1(SearchAiLoadHistoryModule searchAiLoadHistoryModule, Continuation<? super SearchAiLoadHistoryModule$updateHistory$1> continuation) {
        super(continuation);
        this.this$0 = searchAiLoadHistoryModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.U0(null, 0L, this);
    }
}
