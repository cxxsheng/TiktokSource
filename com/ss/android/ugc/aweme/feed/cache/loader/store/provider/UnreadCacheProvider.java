package com.ss.android.ugc.aweme.feed.cache.loader.store.provider;

import X.InterfaceC1240360iH1;
import com.ss.android.ugc.aweme.feed.cache.loader.UnconsumedVideoDownloader;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UnreadCacheProvider implements InterfaceC1240360iH1 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(839));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 144));
    public boolean LIZJ;

    @Override // X.InterfaceC1240400iH5
    public final String LIZIZ() {
        return "UnreadData";
    }

    @Override // X.InterfaceC1240400iH5
    public final void LJIILIIL(String str) {
    }

    @Override // X.InterfaceC1240400iH5
    public final ProviderDataChannel LJIIIZ() {
        return ProviderDataChannel.UNCONSUMED_DATA;
    }

    public final FeedItemList LIZ() {
        return (FeedItemList) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1240400iH5
    public final boolean LIZLLL() {
        RestoreScene restoreSceneLIZJ;
        if (!((IRecommendFeedRestoreService) this.LIZ.getValue()).LJFF() || (restoreSceneLIZJ = ((IRecommendFeedRestoreService) this.LIZ.getValue()).LIZJ()) == null || restoreSceneLIZJ.getPriority() < 100) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1240400iH5
    public final String LJIIL() {
        FeedItemList feedItemListLIZ;
        List<Aweme> items;
        Aweme aweme;
        if (!LIZLLL() || (feedItemListLIZ = LIZ()) == null || (items = feedItemListLIZ.getItems()) == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) == null) {
            return null;
        }
        return aweme.getAid();
    }

    @Override // X.InterfaceC1240360iH1
    public final List<String> LJIIJJI() {
        List<Aweme> items;
        ArrayList arrayList = null;
        if (this.LIZJ) {
            FeedItemList feedItemListLIZ = LIZ();
            if (feedItemListLIZ != null && (items = feedItemListLIZ.getItems()) != null) {
                arrayList = new ArrayList();
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    String aid = ((Aweme) it.next()).getAid();
                    if (aid != null) {
                        arrayList.add(aid);
                    }
                }
            }
            return arrayList;
        }
        String strLJI = ((IRecommendFeedRestoreService) this.LIZ.getValue()).LJI();
        if (strLJI == null || strLJI.length() <= 0) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(strLJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1240400iH5
    public final FeedItemList LJIIJ(String str) {
        List<Aweme> items;
        String aid;
        FeedItemList feedItemListM841clone;
        List<Aweme> items2;
        List<Aweme> items3;
        String aid2;
        List<Aweme> items4;
        Aweme aweme;
        if (str == null) {
            return null;
        }
        List<InterfaceC1240360iH1> list = UnconsumedVideoDownloader.LIZ;
        if (!UnconsumedVideoDownloader.LIZ()) {
            UnconsumedVideoDownloader.LIZJ.add(str);
        }
        FeedItemList feedItemListLIZ = LIZ();
        if (feedItemListLIZ != null && (items3 = feedItemListLIZ.getItems()) != null && items3.size() == 1) {
            FeedItemList feedItemListLIZ2 = LIZ();
            if (feedItemListLIZ2 != null && (items4 = feedItemListLIZ2.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items4)) != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid2, str)) {
                return LIZ();
            }
        }
        FeedItemList feedItemListLIZ3 = LIZ();
        if (feedItemListLIZ3 != null && (items = feedItemListLIZ3.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Aweme aweme2 = (Aweme) next;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, str)) {
                    if (next != null) {
                        FeedItemList feedItemListLIZ4 = LIZ();
                        if (feedItemListLIZ4 != null && (items2 = feedItemListLIZ4.getItems()) != null) {
                            items2.remove(next);
                        }
                        FeedItemList feedItemListLIZ5 = LIZ();
                        if (feedItemListLIZ5 != null && (feedItemListM841clone = feedItemListLIZ5.m841clone()) != null) {
                            feedItemListM841clone.setItems(CollectionsKt__CollectionsKt.mutableListOf(next));
                            return feedItemListM841clone;
                        }
                    }
                }
            }
        }
        return null;
    }
}
