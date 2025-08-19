package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.AbstractC1020580cYX;
import X.C1020630cYc;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchGroupHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RearRefreshRequestHandler extends RecommendFeedFetchGroupHandler {
    public RearRefreshRequestHandler() {
        super(true);
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (chain.LIZIZ().getListQueryType() == 8) {
            return true;
        }
        return false;
    }
}
