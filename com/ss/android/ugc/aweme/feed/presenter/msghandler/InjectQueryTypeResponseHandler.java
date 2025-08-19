package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class InjectQueryTypeResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final boolean isFeedItemEmpty(FeedItemList feedItemList) {
        if (feedItemList != null && feedItemList.getItems() != null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        c1020630cYcLIZIZ.mListQueryType = injectQueryType(c1020630cYcLIZIZ.getData(), c1020750cYoRequest.LIZ, c1020630cYcLIZIZ.d, c1020630cYcLIZIZ.getListQueryType());
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    private final int injectQueryType(FeedItemList feedItemList, FeedItemList feedItemList2, int i, int i2) {
        boolean z;
        if (i != 0) {
            return i2;
        }
        if (feedItemList2 != null && feedItemList2.isForceAppend()) {
            feedItemList2.resetForceAppend();
            z = true;
        } else {
            z = false;
        }
        if (!isFeedItemEmpty(feedItemList) && !isFeedItemEmpty(feedItemList2) && z) {
            return 4;
        }
        return i2;
    }
}
