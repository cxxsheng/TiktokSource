package com.bytedance.im.core.model.cache;

import X.InterfaceC1866510yYw;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes.dex */
public class LIRSCache<K, V> implements InterfaceC1866510yYw<K, V> {
    public final Integer LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final ConcurrentHashMap<K, V> LIZLLL;
    public final CacheUseDatas<K> LJ;

    public LIRSCache() {
        this(null, 0, 0);
    }

    @Override // X.InterfaceC1866510yYw
    public final Map<String, String> LIZ() {
        return this.LJ.LIZIZ();
    }

    @Override // X.InterfaceC1866510yYw
    public final int size() {
        return this.LIZLLL.size();
    }

    @Override // X.InterfaceC1866510yYw
    public final void clear() {
        this.LJ.LIZ.clear();
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC1866510yYw
    public final Set<K> keySet() {
        Set<K> setKeySet = this.LIZLLL.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return setKeySet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LIZJ() {
        Integer num;
        long j;
        if (size() > this.LIZJ && (num = this.LIZ) != null) {
            if (num.intValue() == 1) {
                CacheUseDatas<K> cacheUseDatas = this.LJ;
                if (!cacheUseDatas.LIZ.isEmpty()) {
                    ConcurrentHashMap<K, CacheUseData> concurrentHashMap = cacheUseDatas.LIZ;
                    ArrayList arrayList = new ArrayList(concurrentHashMap.size());
                    for (Map.Entry<K, CacheUseData> entry : concurrentHashMap.entrySet()) {
                        arrayList.add(new Pair(Long.valueOf(entry.getValue().LIZJ), entry.getKey()));
                    }
                    List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.bytedance.im.core.model.cache.CacheUseDatas$sortByAccessTime$$inlined$sortedByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t3).getFirst(), (Long) ((Pair) t2).getFirst());
                        }
                    });
                    if (listSortedWith != null) {
                        int size = listSortedWith.size();
                        int i = this.LIZJ;
                        if (size > i) {
                            Iterator it = listSortedWith.subList(i, listSortedWith.size() - 1).iterator();
                            while (it.hasNext()) {
                                remove(((Pair) it.next()).getSecond());
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (num.intValue() == 2) {
                CacheUseDatas<K> cacheUseDatas2 = this.LJ;
                if (!cacheUseDatas2.LIZ.isEmpty()) {
                    ConcurrentHashMap<K, CacheUseData> concurrentHashMap2 = cacheUseDatas2.LIZ;
                    ArrayList arrayList2 = new ArrayList(concurrentHashMap2.size());
                    for (Map.Entry<K, CacheUseData> entry2 : concurrentHashMap2.entrySet()) {
                        arrayList2.add(new Pair(Integer.valueOf(entry2.getValue().LIZIZ), entry2.getKey()));
                    }
                    List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.bytedance.im.core.model.cache.CacheUseDatas$sortByUpdateTime$$inlined$sortedByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t3).getFirst(), (Integer) ((Pair) t2).getFirst());
                        }
                    });
                    if (listSortedWith2 != null) {
                        int size2 = listSortedWith2.size();
                        int i2 = this.LIZJ;
                        if (size2 > i2) {
                            Iterator it2 = listSortedWith2.subList(i2, listSortedWith2.size() - 1).iterator();
                            while (it2.hasNext()) {
                                remove(((Pair) it2.next()).getSecond());
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (num.intValue() == 4) {
                CacheUseDatas<K> cacheUseDatas3 = this.LJ;
                if (!cacheUseDatas3.LIZ.isEmpty()) {
                    ConcurrentHashMap<K, CacheUseData> concurrentHashMap3 = cacheUseDatas3.LIZ;
                    ArrayList arrayList3 = new ArrayList(concurrentHashMap3.size());
                    for (Map.Entry<K, CacheUseData> entry3 : concurrentHashMap3.entrySet()) {
                        if (entry3.getValue().LIZJ == -1) {
                            j = entry3.getValue().LIZ;
                        } else {
                            j = entry3.getValue().LIZJ;
                        }
                        arrayList3.add(new Pair(Long.valueOf(j), entry3.getKey()));
                    }
                    List listSortedWith3 = CollectionsKt___CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.bytedance.im.core.model.cache.CacheUseDatas$sortByAccessTimeAndInitTime$$inlined$sortedByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t3).getFirst(), (Long) ((Pair) t2).getFirst());
                        }
                    });
                    if (listSortedWith3 != null) {
                        int size3 = listSortedWith3.size();
                        int i3 = this.LIZJ;
                        if (size3 > i3) {
                            Iterator it3 = listSortedWith3.subList(i3, listSortedWith3.size() - 1).iterator();
                            while (it3.hasNext()) {
                                remove(((Pair) it3.next()).getSecond());
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1866510yYw
    public final boolean containsKey(K k) {
        if (k == null) {
            return false;
        }
        return this.LIZLLL.containsKey(k);
    }

    @Override // X.InterfaceC1866510yYw
    public V get(K k) {
        if (k == null) {
            return null;
        }
        this.LJ.LIZ(k);
        return this.LIZLLL.get(k);
    }

    @Override // X.InterfaceC1866510yYw
    public final V remove(K k) {
        if (k == null) {
            return null;
        }
        TypeIntrinsics.asMutableMap(this.LJ.LIZ).remove(k);
        return this.LIZLLL.remove(k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<V> LIZIZ(Function1<? super V, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Set<Map.Entry<K, V>> setEntrySet = this.LIZLLL.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            Map.Entry entry = (Map.Entry) obj;
            if (predicate.invoke((Object) entry.getValue()).booleanValue()) {
                this.LJ.LIZ(entry.getKey());
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Map.Entry) it.next()).getValue());
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    @Override // X.InterfaceC1866510yYw
    public V put(K k, V v) {
        if (k == null) {
            return null;
        }
        this.LJ.LIZJ(k);
        if (this.LIZLLL.containsKey(k)) {
            ConcurrentHashMap<K, V> concurrentHashMap = this.LIZLLL;
            Intrinsics.checkNotNull(v);
            return concurrentHashMap.put(k, v);
        }
        ConcurrentHashMap<K, V> concurrentHashMap2 = this.LIZLLL;
        Intrinsics.checkNotNull(v);
        V vPut = concurrentHashMap2.put(k, v);
        if (this.LIZIZ >= size()) {
            return vPut;
        }
        LIZJ();
        return vPut;
    }

    public LIRSCache(Integer num, int i, int i2) {
        this.LIZ = num;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new CacheUseDatas<>();
    }
}
