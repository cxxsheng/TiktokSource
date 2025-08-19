package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020430cYI;
import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class PrefetchBootFeedResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C1020430cYI Companion = new Object() { // from class: X.0cYI
    };
    public static final Set<String> pendingDupIdSet = new LinkedHashSet();

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final boolean isPrefetchData(C1020750cYo<FeedItemList> c1020750cYo) {
        Bundle bundle = c1020750cYo.LIZJ;
        if (bundle == null || !bundle.getBoolean("is_from_boot_prefetch", false)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FeedItemList feedItemList;
        List<Aweme> items;
        List<Aweme> items2;
        String aid;
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        if (isPrefetchData(c1020750cYoRequest)) {
            if (c1020630cYcLIZIZ.getListCount() > 0) {
                return Unit.INSTANCE;
            }
            c1020630cYcLIZIZ.f2816m = true;
            FeedItemList feedItemList2 = c1020750cYoRequest.LIZ;
            if (feedItemList2 != null && (items2 = feedItemList2.getItems()) != null) {
                for (Aweme aweme : items2) {
                    if (aweme != null && (aid = aweme.getAid()) != null && aid.length() > 0) {
                        Set<String> set = pendingDupIdSet;
                        String aid2 = aweme.getAid();
                        Intrinsics.checkNotNull(aid2);
                        set.add(aid2);
                    }
                }
            }
        } else if ((!pendingDupIdSet.isEmpty()) && (feedItemList = c1020750cYoRequest.LIZ) != null && (items = feedItemList.getItems()) != null) {
            Boxing.boxBoolean(CollectionsKt__MutableCollectionsKt.removeAll((List) items, (Function1) AFLambdaS381S0000000_23.get$arr$(212)));
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
