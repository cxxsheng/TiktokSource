package com.ss.android.ugc.aweme.feed.cache.info;

import X.C03B8;
import X.InterfaceC794202wj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* loaded from: classes12.dex */
public final class FeedCacheInfoExt implements ICacheInfoExt {
    public static final List<InterfaceC794202wj> LIZIZ = new ArrayList();

    public static FeedCacheInfoExt LIZIZ() {
        return new FeedCacheInfoExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.info.ICacheInfoExt
    public final String source() {
        return "feed_cache";
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.info.ICacheInfoExt
    public final List<C03B8> LIZ() {
        List<InterfaceC794202wj> list = LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC794202wj> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, it.next().LIZ());
        }
        return arrayList;
    }
}
