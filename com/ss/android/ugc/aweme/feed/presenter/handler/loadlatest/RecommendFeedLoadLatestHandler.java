package com.ss.android.ugc.aweme.feed.presenter.handler.loadlatest;

import X.AbstractC1020580cYX;
import X.C1020630cYc;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchGroupHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RecommendFeedLoadLatestHandler extends RecommendFeedFetchGroupHandler {
    public final int count;

    public RecommendFeedLoadLatestHandler(int i) {
        super(true);
        this.count = i;
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        AbstractC1020580cYX abstractC1020580cYXRequest = interfaceC1020340cY9.request();
        Intrinsics.checkNotNull(abstractC1020580cYXRequest, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.helper.FeedRequestParams.LoadLatestRequest");
        AbstractC1020580cYX abstractC1020580cYX = abstractC1020580cYXRequest;
        c1020630cYcLIZIZ.d = abstractC1020580cYX.LIZIZ;
        c1020630cYcLIZIZ.e = abstractC1020580cYX.LIZJ;
        abstractC1020580cYX.LJIIL = this.count;
        return Unit.INSTANCE;
    }
}
