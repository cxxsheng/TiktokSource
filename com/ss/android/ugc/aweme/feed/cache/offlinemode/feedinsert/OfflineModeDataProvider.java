package com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert;

import X.InterfaceC1240400iH5;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.ProviderDataChannel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class OfflineModeDataProvider implements InterfaceC1240400iH5 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(842));

    @Override // X.InterfaceC1240400iH5
    public final String LIZIZ() {
        return "OfflineMode";
    }

    @Override // X.InterfaceC1240400iH5
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1240400iH5
    public final void LJIILIIL(String str) {
    }

    @Override // X.InterfaceC1240400iH5
    public final ProviderDataChannel LJIIIZ() {
        return ProviderDataChannel.OFFLINE_DATA;
    }

    @Override // X.InterfaceC1240400iH5
    public final String LJIIL() {
        List<Aweme> items;
        Aweme aweme;
        FeedItemList feedItemList = (FeedItemList) this.LIZ.getValue();
        if (feedItemList != null && (items = feedItemList.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            return aweme.getAid();
        }
        return null;
    }

    @Override // X.InterfaceC1240400iH5
    public final FeedItemList LJIIJ(String str) {
        return (FeedItemList) this.LIZ.getValue();
    }
}
