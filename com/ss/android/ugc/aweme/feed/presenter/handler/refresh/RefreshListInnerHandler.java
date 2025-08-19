package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.AbstractC1020580cYX;
import X.C1020630cYc;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchGroupHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes17.dex */
public final class RefreshListInnerHandler extends RecommendFeedFetchGroupHandler {
    public RefreshListInnerHandler() {
        super(true);
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        AbstractC1020580cYX abstractC1020580cYXRequest = interfaceC1020340cY9.request();
        c1020630cYcLIZIZ.f = 0L;
        int i = abstractC1020580cYXRequest.LIZIZ;
        c1020630cYcLIZIZ.d = i;
        c1020630cYcLIZIZ.e = abstractC1020580cYXRequest.LIZJ;
        if (i == 0) {
            c1020630cYcLIZIZ.g = false;
        }
        return Unit.INSTANCE;
    }
}
