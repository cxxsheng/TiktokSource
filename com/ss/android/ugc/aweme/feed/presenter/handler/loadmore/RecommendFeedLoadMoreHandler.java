package com.ss.android.ugc.aweme.feed.presenter.handler.loadmore;

import X.AbstractC1020580cYX;
import X.AbstractC1020990cZC;
import X.C1020620cYb;
import X.C1020630cYc;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchGroupHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* loaded from: classes17.dex */
public final class RecommendFeedLoadMoreHandler extends RecommendFeedFetchGroupHandler {
    public RecommendFeedLoadMoreHandler() {
        super(true);
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        AbstractC1020580cYX abstractC1020580cYXRequest = interfaceC1020340cY9.request();
        c1020630cYcLIZIZ.i = null;
        if (abstractC1020580cYXRequest instanceof C1020620cYb) {
            AbstractC1020990cZC abstractC1020990cZC = ((C1020620cYb) abstractC1020580cYXRequest).LJIIZILJ;
            c1020630cYcLIZIZ.i = abstractC1020990cZC;
            if (abstractC1020990cZC != null && abstractC1020990cZC.LIZ() != -1) {
                Object objTriggerChildren = triggerChildren(interfaceC1020340cY9, continuation);
                if (objTriggerChildren == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objTriggerChildren;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        Object objTriggerChildren2 = triggerChildren(interfaceC1020340cY9, continuation);
        if (objTriggerChildren2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objTriggerChildren2;
        }
        return Unit.INSTANCE;
    }
}
