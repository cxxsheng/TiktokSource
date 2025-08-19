package com.ss.android.ugc.aweme.feed.cache.loader.store.provider;

import X.InterfaceC1240360iH1;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedListRestoreService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class UnreadCacheProviderV2 implements InterfaceC1240360iH1 {
    public final Set<String> LIZ = new LinkedHashSet();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(840));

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

    @Override // X.InterfaceC1240400iH5
    public final boolean LIZLLL() {
        return ((IRecommendFeedListRestoreService) this.LIZIZ.getValue()).LJ();
    }

    @Override // X.InterfaceC1240360iH1
    public final List<String> LJIIJJI() {
        List<String> listLIZ = ((IRecommendFeedListRestoreService) this.LIZIZ.getValue()).LIZ();
        if (listLIZ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (!this.LIZ.contains(obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1240400iH5
    public final String LJIIL() {
        List<String> listLIZ;
        String str = null;
        if (!LIZLLL() || (listLIZ = ((IRecommendFeedListRestoreService) this.LIZIZ.getValue()).LIZ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (this.LIZ.add(next)) {
                str = next;
                break;
            }
        }
        return str;
    }

    @Override // X.InterfaceC1240400iH5
    public final FeedItemList LJIIJ(String str) {
        if (str == null) {
            return null;
        }
        this.LIZ.add(str);
        return ((IRecommendFeedListRestoreService) this.LIZIZ.getValue()).LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(str));
    }
}
