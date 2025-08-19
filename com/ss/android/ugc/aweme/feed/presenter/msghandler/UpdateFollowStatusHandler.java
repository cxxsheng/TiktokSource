package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C215000lV;
import X.C398360Fct;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class UpdateFollowStatusHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        FeedItemList feedItemList;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (C215000lV.LIZ && (feedItemList = chain.request().LIZ) != null && (items = feedItemList.getItems()) != null && (!(items instanceof Collection) || !items.isEmpty())) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                User author = ((Aweme) it.next()).getAuthor();
                if (author != null && author.followStatusErrCode == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<Aweme> items;
        FeedItemList feedItemList = interfaceC1020340cY9.request().LIZ;
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                C398360Fct.LIZ(((Aweme) it.next()).getAuthor(), "homepage_hot");
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
