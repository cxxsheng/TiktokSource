package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C0LN8;
import X.C1020630cYc;
import X.C1020750cYo;
import X.C1020790cYs;
import X.C225700nE;
import X.C928130a9Q;
import X.C928150a9S;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FeedLiveWatchHistoryResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C1020790cYs Companion = new Object() { // from class: X.0cYs
    };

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
        List<Aweme> items;
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        if (C225700nE.LIZ > 0 && c1020630cYcLIZIZ.d == 0) {
            LiveOuterService.LLLLLLIL().LLJIJIL();
            C928130a9Q c928130a9Q = C928130a9Q.LIZ;
            C928150a9S c928150a9S = C928150a9S.LJFF;
            if (c1020630cYcLIZIZ.e == 1) {
                c928130a9Q.LJIJI(c928150a9S, C0LN8.LIZIZ);
            }
            if (c1020630cYcLIZIZ.e != 2) {
                c928130a9Q.LJIJ(c928150a9S);
            }
            FeedItemList feedItemList = c1020750cYoRequest.LIZ;
            if (feedItemList != null && (items = feedItemList.getItems()) != null) {
                c928130a9Q.LJIILJJIL(c928150a9S, items);
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
