package com.bytedance.im.core.model.cache;

import com.bytedance.im.core.model.Conversation;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes.dex */
public final class ConversationMemoryLIRSCache extends LIRSCache<String, Conversation> {
    public final int LJFF;

    public ConversationMemoryLIRSCache() {
        this(0, 0);
    }

    @Override // com.bytedance.im.core.model.cache.LIRSCache
    public final void LIZJ() {
        int size = size();
        int i = this.LJFF;
        if (size <= i || i < 0) {
            return;
        }
        ConcurrentHashMap<K, V> concurrentHashMap = this.LIZLLL;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            arrayList.add(new Pair(Long.valueOf(((Conversation) entry.getValue()).getSortOrder()), entry.getKey()));
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.bytedance.im.core.model.cache.ConversationMemoryLIRSCache$tryRemoveCache$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t3).getFirst(), (Long) ((Pair) t2).getFirst());
            }
        });
        if (listSortedWith != null) {
            int size2 = listSortedWith.size();
            int i2 = this.LJFF;
            if (size2 > i2) {
                Iterator it = listSortedWith.subList(i2, listSortedWith.size() - 1).iterator();
                while (it.hasNext()) {
                    remove(((Pair) it.next()).getSecond());
                }
            }
        }
    }

    public ConversationMemoryLIRSCache(int i, int i2) {
        super(3, i, i2);
        this.LJFF = i2;
    }
}
