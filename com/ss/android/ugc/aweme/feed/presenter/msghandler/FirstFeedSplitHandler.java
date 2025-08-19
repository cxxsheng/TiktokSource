package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C0G0D;
import X.C1020630cYc;
import X.C1020710cYk;
import X.C1020750cYo;
import X.C1269800j2V;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FirstFeedSplitHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final void setAppendCacheFlag(FeedItemList feedItemList, C1020630cYc c1020630cYc) {
        if (c1020630cYc.getData() != null) {
            if (feedItemList != null && c1020630cYc.f2816m && c1020630cYc.getListQueryType() == 1 && c1020630cYc.e == 0) {
                feedItemList.setAppendCache(true);
            }
            c1020630cYc.f2816m = false;
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<Aweme> items;
        List<Aweme> items2;
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        FeedItemList feedItemList = c1020750cYoRequest.LIZ;
        C1020710cYk c1020710cYk = C1269800j2V.LIZJ;
        if (c1020710cYk != null) {
            int i = c1020710cYk.LJII;
            if (1 == i) {
                if (feedItemList != null && (items2 = feedItemList.getItems()) != null && !items2.isEmpty()) {
                    List<Aweme> items3 = feedItemList.getItems();
                    Intrinsics.checkNotNull(items3);
                    if (1 != items3.size()) {
                        if (c1020710cYk.LIZIZ && c1020710cYk.LJ == null) {
                            c1020710cYk.LJ = feedItemList;
                        } else if (c1020710cYk.LJFF == null) {
                            c1020710cYk.LJFF = feedItemList;
                        }
                        List<? extends Aweme> listLIZIZ = C0G0D.LIZIZ(feedItemList.getItems());
                        c1020710cYk.LIZLLL = listLIZIZ;
                        feedItemList.setItems(CollectionsKt__CollectionsKt.arrayListOf(listLIZIZ.get(0)));
                        C0G0D.LIZIZ(feedItemList.getItems());
                        CrashlyticsWrapper.log(4, "FirstFeedSplitter", "beforeDataHandle(): step1");
                    }
                }
                c1020710cYk.LJII = 3;
                CrashlyticsWrapper.log(4, "FirstFeedSplitter", "beforeDataHandle(): quit");
            } else if (2 == i && c1020710cYk.LIZJ) {
                c1020710cYk.LIZJ = false;
                if (feedItemList != null && (items = feedItemList.getItems()) != null) {
                    List<? extends Aweme> list = c1020710cYk.LIZLLL;
                    List<? extends Aweme> list2 = null;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("awemeList");
                        list = null;
                    }
                    List<? extends Aweme> list3 = c1020710cYk.LIZLLL;
                    if (list3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("awemeList");
                    } else {
                        list2 = list3;
                    }
                    items.addAll(0, list.subList(1, list2.size()));
                }
                CrashlyticsWrapper.log(4, "FirstFeedSplitter", "beforeDataHandle(): step2");
            }
            if (2 == c1020710cYk.LJII && feedItemList != null) {
                C0G0D.LIZIZ(feedItemList.getItems());
            }
        }
        C1020710cYk c1020710cYk2 = C1269800j2V.LIZJ;
        if (c1020710cYk2 != null && c1020710cYk2.LIZIZ()) {
            int listQueryType = c1020630cYcLIZIZ.getListQueryType();
            C1020710cYk c1020710cYk3 = C1269800j2V.LIZJ;
            if (c1020710cYk3 != null && 2 == c1020710cYk3.LJII && 1 == listQueryType && feedItemList != null) {
                feedItemList.setAppendCache(true);
                CrashlyticsWrapper.log(4, "FirstFeedSplitter", "preprocessData(): append");
            }
        } else {
            setAppendCacheFlag(feedItemList, c1020630cYcLIZIZ);
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
