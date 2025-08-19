package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedItemFailHandler extends TetrisHandlerGroup<C1020750cYo<FeedItemList>, C1020630cYc> {
    public FeedItemFailHandler() {
        super(false);
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        FeedItemList feedItemList;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1020750cYo<FeedItemList> c1020750cYoRequest = chain.request();
        if (chain.LIZIZ().d == 0 && (feedItemList = c1020750cYoRequest.LIZ) != null) {
            Intrinsics.checkNotNull(feedItemList);
            if (feedItemList.status_code == 13315) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup
    public Object handleSelf(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        c1020750cYoRequest.LIZ = null;
        c1020750cYoRequest.LIZIZ = new ApiServerException(13315);
        return Unit.INSTANCE;
    }
}
