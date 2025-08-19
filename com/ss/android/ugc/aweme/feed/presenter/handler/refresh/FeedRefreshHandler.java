package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.AbstractC1020580cYX;
import X.C1020630cYc;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchGroupHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* loaded from: classes17.dex */
public final class FeedRefreshHandler extends RecommendFeedFetchGroupHandler {
    public FeedRefreshHandler() {
        super(true);
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        Object objTriggerChildren = triggerChildren(interfaceC1020340cY9, continuation);
        if (objTriggerChildren == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objTriggerChildren;
        }
        return Unit.INSTANCE;
    }
}
