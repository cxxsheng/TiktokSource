package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiLegacyFeedViewModule", f = "SearchAiLegacyFeedViewModule.kt", i = {0, 0, 1, 1}, l = {253, 284}, m = "insertAiDefaultCards", n = {"this", "insertBottomLynxCard", "this", "insertBottomLynxCard"}, s = {"L$0", "Z$0", "L$0", "Z$0"})
/* loaded from: classes20.dex */
public final class SearchAiLegacyFeedViewModule$insertAiDefaultCards$1 extends ContinuationImpl {
    public Object L$0;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SearchAiLegacyFeedViewModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiLegacyFeedViewModule$insertAiDefaultCards$1(SearchAiLegacyFeedViewModule searchAiLegacyFeedViewModule, Continuation<? super SearchAiLegacyFeedViewModule$insertAiDefaultCards$1> continuation) {
        super(continuation);
        this.this$0 = searchAiLegacyFeedViewModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LLJILJILJ(false, false, false, this);
    }
}
