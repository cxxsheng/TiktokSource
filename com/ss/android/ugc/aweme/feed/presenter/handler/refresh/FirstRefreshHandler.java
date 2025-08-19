package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.AbstractC1020580cYX;
import X.C0UFE;
import X.C1020510cYQ;
import X.C1020630cYc;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchGroupHandler;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FirstRefreshHandler extends RecommendFeedFetchGroupHandler {
    public FirstRefreshHandler() {
        super(false);
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.request() instanceof C1020510cYQ;
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        String str;
        AbstractC1020580cYX abstractC1020580cYXRequest = interfaceC1020340cY9.request();
        Intrinsics.checkNotNull(abstractC1020580cYXRequest, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.helper.FeedRequestParams.OpenRequest");
        C1020510cYQ c1020510cYQ = (C1020510cYQ) abstractC1020580cYXRequest;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("card_type", c1020510cYQ.LJIJI);
        C0UFE c0ufe = c1020510cYQ.LJIL;
        if (c0ufe != null && (str = c0ufe.LIZ) != null) {
            linkedHashMap.put("ug_lh", str);
        }
        c1020510cYQ.LJIIIZ = linkedHashMap;
        return Unit.INSTANCE;
    }
}
