package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter", f = "AiDoubleFeedLoadMorePresenter.kt", i = {}, l = {142}, m = "loadMoreData", n = {}, s = {})
/* loaded from: classes20.dex */
public final class AiDoubleFeedLoadMorePresenter$loadMoreData$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AiDoubleFeedLoadMorePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiDoubleFeedLoadMorePresenter$loadMoreData$1(AiDoubleFeedLoadMorePresenter aiDoubleFeedLoadMorePresenter, Continuation<? super AiDoubleFeedLoadMorePresenter$loadMoreData$1> continuation) {
        super(continuation);
        this.this$0 = aiDoubleFeedLoadMorePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.W(0, null, null, this);
    }
}
