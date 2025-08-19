package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule", f = "SearchAiLoadHistoryModule.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {400}, m = "fetchLatestData", n = {"this", "tsNow", "feedModel", "useNetwork", "useLoadMore", "lateInitLoading", "fromNetwork"}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "Z$2", "I$0"})
/* loaded from: classes20.dex */
public final class SearchAiLoadHistoryModule$fetchLatestData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SearchAiLoadHistoryModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiLoadHistoryModule$fetchLatestData$1(SearchAiLoadHistoryModule searchAiLoadHistoryModule, Continuation<? super SearchAiLoadHistoryModule$fetchLatestData$1> continuation) {
        super(continuation);
        this.this$0 = searchAiLoadHistoryModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LLJLL(false, false, false, false, false, null, this);
    }
}
