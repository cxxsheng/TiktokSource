package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C1022650cbs;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class HandleRefreshCacheManagerHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        FeedItemList feedItemList = interfaceC1020340cY9.request().LIZ;
        if (feedItemList == null) {
            return Unit.INSTANCE;
        }
        if (c1020630cYcLIZIZ.getListQueryType() == 1 && feedItemList.getItems() != null && c1020630cYcLIZIZ.getData() != null && c1020630cYcLIZIZ.getData().getItems() != null && c1020630cYcLIZIZ.LJJJJZ() != null) {
            C1022650cbs c1022650cbsLJJJJZ = c1020630cYcLIZIZ.LJJJJZ();
            Intrinsics.checkNotNull(c1022650cbsLJJJJZ);
            c1022650cbsLJJJJZ.LIZ = 0;
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
