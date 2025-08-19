package com.ss.android.ugc.aweme.dislike.filter.auto;

import X.InterfaceC794302wk;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedCacheFromNetFeedFilter implements IFeedAutoFilter {
    public static final List<InterfaceC794302wk> LIZ = new ArrayList();

    public static FeedCacheFromNetFeedFilter LIZJ() {
        return new FeedCacheFromNetFeedFilter();
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter
    public final String scene() {
        return "feed_cache";
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter
    public final List<Aweme> LIZ() {
        List<InterfaceC794302wk> list = LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC794302wk> it = list.iterator();
        while (it.hasNext()) {
            List<Aweme> listLIZ = it.next().LIZ();
            if (listLIZ == null) {
                listLIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, listLIZ);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter
    public final void LIZIZ(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Aweme> it = list.iterator();
        while (it.hasNext()) {
            String aid = it.next().getAid();
            if (aid != null) {
                arrayList.add(aid);
            }
        }
        feedCacheLoader.getClass();
        FeedCacheLoader.LIZ(arrayList);
    }
}
