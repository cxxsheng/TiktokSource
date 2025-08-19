package com.ss.android.ugc.aweme.pizza_impl.db.cache;

import X.C1789090wY4;
import X.C1789140wY9;
import X.C1789640wYx;
import X.C1789860wZJ;
import X.C1790010wZY;
import Y.AComparatorS86S0000000_35;
import android.content.Context;
import androidx.sqlite.db.SimpleSQLiteQuery;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS4S0000200_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS86S1000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PzDBCacheHelper {
    public final String LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public PzDBCacheHelper(String domain, String uid, Context context) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = domain;
        this.LIZIZ = uid;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS866S0100000_35(this, 282));
    }

    public static void LIZIZ(final String str, final long j, final int i, C1789640wYx c1789640wYx) {
        PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
        PzDBCacheManager.LJIIIIZZ(c1789640wYx, new Function1<PzJournalCacheDatabase, Unit>() { // from class: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$clear$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PzJournalCacheDatabase pzJournalCacheDatabase) {
                PzJournalCacheDatabase pzJournalCacheDatabase2 = pzJournalCacheDatabase;
                if (pzJournalCacheDatabase2 != null) {
                    int i2 = i;
                    long j2 = j;
                    String domain = str;
                    if (j2 > 0) {
                        if (domain != null && domain.length() != 0) {
                            Intrinsics.checkNotNullParameter(domain, "domain");
                            ConcurrentHashMap<Long, C1789860wZJ> concurrentHashMap = pzJournalCacheDatabase2.LIZJ;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry : concurrentHashMap.entrySet()) {
                                if (entry.getValue().LIZ.LJFF < j2 && Intrinsics.areEqual(entry.getValue().LIZ.LJ, domain)) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            Iterator it = linkedHashMap.keySet().iterator();
                            while (it.hasNext()) {
                                pzJournalCacheDatabase2.LIZJ(Long.valueOf(((Number) it.next()).longValue()));
                            }
                        } else {
                            ConcurrentHashMap<Long, C1789860wZJ> concurrentHashMap2 = pzJournalCacheDatabase2.LIZJ;
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry2 : concurrentHashMap2.entrySet()) {
                                if (entry2.getValue().LIZ.LJFF < j2) {
                                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            Iterator it2 = linkedHashMap2.keySet().iterator();
                            while (it2.hasNext()) {
                                pzJournalCacheDatabase2.LIZJ(Long.valueOf(((Number) it2.next()).longValue()));
                            }
                        }
                    }
                    int size = pzJournalCacheDatabase2.LIZJ.size() - i2;
                    if (size > 0) {
                        if (domain != null && domain.length() != 0) {
                            Intrinsics.checkNotNullParameter(domain, "domain");
                            ConcurrentHashMap<Long, C1789860wZJ> concurrentHashMap3 = pzJournalCacheDatabase2.LIZJ;
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry3 : concurrentHashMap3.entrySet()) {
                                if (Intrinsics.areEqual(entry3.getValue().LIZ.LJ, domain)) {
                                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                                }
                            }
                            Iterator it3 = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(linkedHashMap3.values(), new AComparatorS86S0000000_35(11)), size).iterator();
                            while (it3.hasNext()) {
                                pzJournalCacheDatabase2.LIZJ(((C1789860wZJ) it3.next()).LIZ.LIZ);
                            }
                        } else {
                            Collection<C1789860wZJ> collectionValues = pzJournalCacheDatabase2.LIZJ.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                            Iterator it4 = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(collectionValues, new AComparatorS86S0000000_35(10)), size).iterator();
                            while (it4.hasNext()) {
                                pzJournalCacheDatabase2.LIZJ(((C1789860wZJ) it4.next()).LIZ.LIZ);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(int i, long j, long j2, C1789640wYx c1789640wYx) {
        if (i == 0) {
            return;
        }
        PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
        PzDBCacheManager.LJIIIIZZ(c1789640wYx, new ALambdaS4S0000200_35(j, j2, 0));
    }

    public static void LJII(int i, long j, long j2, C1789640wYx c1789640wYx) {
        if (i == 0) {
            return;
        }
        PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
        PzDBCacheManager.LJIIIIZZ(c1789640wYx, new ALambdaS4S0000200_35(j, j2, 1));
    }

    public final List<C1789860wZJ> LJ(final String componentId, final long j, boolean z, final C1789640wYx c1789640wYx) {
        List<C1789860wZJ> list;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (z) {
            PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
            final String uid = this.LIZIZ;
            Intrinsics.checkNotNullParameter(uid, "uid");
            list = (List) PzDBCacheManager.LJFF(c1789640wYx, new Function0<List<? extends C1789860wZJ>>() { // from class: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$findJournalByComponentId$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<? extends C1789860wZJ> invoke() {
                    List<? extends C1789860wZJ> listSortedWith;
                    PzDBCacheManager pzDBCacheManager2 = PzDBCacheManager.LIZ;
                    PzJournalCacheDatabase pzJournalCacheDatabaseLIZ = PzDBCacheManager.LIZ().LIZ();
                    if (pzJournalCacheDatabaseLIZ != null) {
                        String componentId2 = componentId;
                        long j2 = j;
                        String uid2 = uid;
                        Intrinsics.checkNotNullParameter(componentId2, "componentId");
                        Intrinsics.checkNotNullParameter(uid2, "uid");
                        Map<Long, C1789860wZJ> mapLIZIZ = pzJournalCacheDatabaseLIZ.LIZIZ(componentId2);
                        if (mapLIZIZ == null) {
                            listSortedWith = CollectionsKt__CollectionsKt.emptyList();
                        } else if (pzJournalCacheDatabaseLIZ.LIZ) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry : mapLIZIZ.entrySet()) {
                                if (Intrinsics.areEqual(entry.getValue().LIZ.LIZLLL, uid2) && entry.getValue().LIZ.LJFF >= j2) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            listSortedWith = CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.values(), new AComparatorS86S0000000_35(15));
                        } else {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry2 : mapLIZIZ.entrySet()) {
                                if (Intrinsics.areEqual(entry2.getValue().LIZ.LIZLLL, uid2)) {
                                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                                if (((C1789860wZJ) entry3.getValue()).LIZ.LJFF >= j2) {
                                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                                }
                            }
                            listSortedWith = CollectionsKt___CollectionsKt.sortedWith(linkedHashMap3.values(), new AComparatorS86S0000000_35(16));
                        }
                    } else {
                        listSortedWith = null;
                    }
                    C1789640wYx c1789640wYx2 = c1789640wYx;
                    PzDBCacheManager pzDBCacheManager3 = PzDBCacheManager.LIZ;
                    PzDBCacheManager.LJ(c1789640wYx2);
                    return listSortedWith;
                }
            });
        } else {
            PzDBCacheManager pzDBCacheManager2 = PzDBCacheManager.LIZ;
            list = (List) PzDBCacheManager.LJFF(c1789640wYx, new Function0<List<? extends C1789860wZJ>>() { // from class: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$findJournalByComponentId$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<? extends C1789860wZJ> invoke() {
                    List<? extends C1789860wZJ> listSortedWith;
                    PzDBCacheManager pzDBCacheManager3 = PzDBCacheManager.LIZ;
                    PzJournalCacheDatabase pzJournalCacheDatabaseLIZ = PzDBCacheManager.LIZ().LIZ();
                    if (pzJournalCacheDatabaseLIZ != null) {
                        String componentId2 = componentId;
                        long j2 = j;
                        Intrinsics.checkNotNullParameter(componentId2, "componentId");
                        Map<Long, C1789860wZJ> mapLIZIZ = pzJournalCacheDatabaseLIZ.LIZIZ(componentId2);
                        if (mapLIZIZ == null) {
                            listSortedWith = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry : mapLIZIZ.entrySet()) {
                                if (entry.getValue().LIZ.LJFF >= j2) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            listSortedWith = CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.values(), new AComparatorS86S0000000_35(14));
                        }
                    } else {
                        listSortedWith = null;
                    }
                    C1789640wYx c1789640wYx2 = c1789640wYx;
                    PzDBCacheManager pzDBCacheManager4 = PzDBCacheManager.LIZ;
                    PzDBCacheManager.LJ(c1789640wYx2);
                    return listSortedWith;
                }
            });
        }
        if (this.LIZJ.getValue() != null) {
            if (z) {
                throw null;
            }
            throw null;
        }
        return list;
    }

    public final List LJFF(final int i, final long j, final C1789640wYx c1789640wYx, final String componentId, boolean z) {
        List list;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (z) {
            PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
            final String uid = this.LIZIZ;
            Intrinsics.checkNotNullParameter(uid, "uid");
            list = (List) PzDBCacheManager.LJFF(c1789640wYx, new Function0<List<? extends C1789860wZJ>>() { // from class: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$findJournalByComponentIdDesc$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<? extends C1789860wZJ> invoke() {
                    List<? extends C1789860wZJ> listTake;
                    PzDBCacheManager pzDBCacheManager2 = PzDBCacheManager.LIZ;
                    PzJournalCacheDatabase pzJournalCacheDatabaseLIZ = PzDBCacheManager.LIZ().LIZ();
                    if (pzJournalCacheDatabaseLIZ != null) {
                        String componentId2 = componentId;
                        long j2 = j;
                        String uid2 = uid;
                        int i2 = i;
                        Intrinsics.checkNotNullParameter(componentId2, "componentId");
                        Intrinsics.checkNotNullParameter(uid2, "uid");
                        Map<Long, C1789860wZJ> mapLIZIZ = pzJournalCacheDatabaseLIZ.LIZIZ(componentId2);
                        if (mapLIZIZ == null) {
                            listTake = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry : mapLIZIZ.entrySet()) {
                                if (Intrinsics.areEqual(entry.getValue().LIZ.LIZLLL, uid2) && entry.getValue().LIZ.LJFF >= j2) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.values(), new AComparatorS86S0000000_35(18)), i2);
                        }
                    } else {
                        listTake = null;
                    }
                    C1789640wYx c1789640wYx2 = c1789640wYx;
                    PzDBCacheManager pzDBCacheManager3 = PzDBCacheManager.LIZ;
                    PzDBCacheManager.LJ(c1789640wYx2);
                    return listTake;
                }
            });
        } else {
            PzDBCacheManager pzDBCacheManager2 = PzDBCacheManager.LIZ;
            list = (List) PzDBCacheManager.LJFF(c1789640wYx, new Function0<List<? extends C1789860wZJ>>() { // from class: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$findJournalByComponentIdDesc$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<? extends C1789860wZJ> invoke() {
                    List<? extends C1789860wZJ> listTake;
                    PzDBCacheManager pzDBCacheManager3 = PzDBCacheManager.LIZ;
                    PzJournalCacheDatabase pzJournalCacheDatabaseLIZ = PzDBCacheManager.LIZ().LIZ();
                    if (pzJournalCacheDatabaseLIZ != null) {
                        String componentId2 = componentId;
                        long j2 = j;
                        int i2 = i;
                        Intrinsics.checkNotNullParameter(componentId2, "componentId");
                        Map<Long, C1789860wZJ> mapLIZIZ = pzJournalCacheDatabaseLIZ.LIZIZ(componentId2);
                        if (mapLIZIZ == null) {
                            listTake = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry : mapLIZIZ.entrySet()) {
                                if (entry.getValue().LIZ.LJFF >= j2) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.values(), new AComparatorS86S0000000_35(17)), i2);
                        }
                    } else {
                        listTake = null;
                    }
                    C1789640wYx c1789640wYx2 = c1789640wYx;
                    PzDBCacheManager pzDBCacheManager4 = PzDBCacheManager.LIZ;
                    PzDBCacheManager.LJ(c1789640wYx2);
                    return listTake;
                }
            });
        }
        if (this.LIZJ.getValue() != null) {
            if (z) {
                throw null;
            }
            throw null;
        }
        return list;
    }

    public final List LJI(final int i, final long j, final C1789640wYx c1789640wYx, final String componentId, boolean z) {
        List list;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (z) {
            PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
            final String uid = this.LIZIZ;
            Intrinsics.checkNotNullParameter(uid, "uid");
            list = (List) PzDBCacheManager.LJFF(c1789640wYx, new Function0<List<? extends C1789860wZJ>>() { // from class: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$findJournalByConsumeStartTime$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<? extends C1789860wZJ> invoke() {
                    List<? extends C1789860wZJ> listTake;
                    Map<Long, C1789860wZJ> mapLIZIZ;
                    PzDBCacheManager pzDBCacheManager2 = PzDBCacheManager.LIZ;
                    PzJournalCacheDatabase pzJournalCacheDatabaseLIZ = PzDBCacheManager.LIZ().LIZ();
                    if (pzJournalCacheDatabaseLIZ != null) {
                        String componentId2 = componentId;
                        long j2 = j;
                        String uid2 = uid;
                        int i2 = i;
                        Intrinsics.checkNotNullParameter(componentId2, "componentId");
                        Intrinsics.checkNotNullParameter(uid2, "uid");
                        if (i2 <= 0 || (mapLIZIZ = pzJournalCacheDatabaseLIZ.LIZIZ(componentId2)) == null) {
                            listTake = CollectionsKt__CollectionsKt.emptyList();
                        } else if (pzJournalCacheDatabaseLIZ.LIZ) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry : mapLIZIZ.entrySet()) {
                                if (Intrinsics.areEqual(entry.getValue().LIZ.LIZLLL, uid2) && entry.getValue().LIZ.LJII >= j2) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.values(), new AComparatorS86S0000000_35(20)), i2);
                        } else {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry2 : mapLIZIZ.entrySet()) {
                                if (Intrinsics.areEqual(entry2.getValue().LIZ.LIZLLL, uid2)) {
                                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                                if (((C1789860wZJ) entry3.getValue()).LIZ.LJII >= j2) {
                                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                                }
                            }
                            listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(linkedHashMap3.values(), new AComparatorS86S0000000_35(21)), i2);
                        }
                    } else {
                        listTake = null;
                    }
                    C1789640wYx c1789640wYx2 = c1789640wYx;
                    PzDBCacheManager pzDBCacheManager3 = PzDBCacheManager.LIZ;
                    PzDBCacheManager.LJ(c1789640wYx2);
                    return listTake;
                }
            });
        } else {
            PzDBCacheManager pzDBCacheManager2 = PzDBCacheManager.LIZ;
            list = (List) PzDBCacheManager.LJFF(c1789640wYx, new Function0<List<? extends C1789860wZJ>>() { // from class: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$findJournalByConsumeStartTime$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<? extends C1789860wZJ> invoke() {
                    List<? extends C1789860wZJ> listTake;
                    Map<Long, C1789860wZJ> mapLIZIZ;
                    PzDBCacheManager pzDBCacheManager3 = PzDBCacheManager.LIZ;
                    PzJournalCacheDatabase pzJournalCacheDatabaseLIZ = PzDBCacheManager.LIZ().LIZ();
                    if (pzJournalCacheDatabaseLIZ != null) {
                        String componentId2 = componentId;
                        long j2 = j;
                        int i2 = i;
                        Intrinsics.checkNotNullParameter(componentId2, "componentId");
                        if (i2 <= 0 || (mapLIZIZ = pzJournalCacheDatabaseLIZ.LIZIZ(componentId2)) == null) {
                            listTake = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry : mapLIZIZ.entrySet()) {
                                if (entry.getValue().LIZ.LJII >= j2) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.values(), new AComparatorS86S0000000_35(19)), i2);
                        }
                    } else {
                        listTake = null;
                    }
                    C1789640wYx c1789640wYx2 = c1789640wYx;
                    PzDBCacheManager pzDBCacheManager4 = PzDBCacheManager.LIZ;
                    PzDBCacheManager.LJ(c1789640wYx2);
                    return listTake;
                }
            });
        }
        if (this.LIZJ.getValue() != null) {
            if (z) {
                throw null;
            }
            throw null;
        }
        return list;
    }

    public final List<C1789860wZJ> LIZLLL(final String str, final String str2, final String str3, final String str4, final long j, final C1789640wYx c1789640wYx) {
        boolean z;
        PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
        List<C1789860wZJ> list = (List) PzDBCacheManager.LJFF(c1789640wYx, new Function0<List<? extends C1789860wZJ>>() { // from class: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$findJournal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends C1789860wZJ> invoke() {
                List<? extends C1789860wZJ> listSortedWith;
                boolean z2;
                boolean z3;
                PzDBCacheManager pzDBCacheManager2 = PzDBCacheManager.LIZ;
                PzJournalCacheDatabase pzJournalCacheDatabaseLIZ = PzDBCacheManager.LIZ().LIZ();
                if (pzJournalCacheDatabaseLIZ != null) {
                    String str5 = str;
                    String str6 = str2;
                    String str7 = str3;
                    String str8 = str4;
                    long j2 = j;
                    Map<Long, C1789860wZJ> mapLIZIZ = pzJournalCacheDatabaseLIZ.LIZIZ(str7);
                    if (mapLIZIZ == null) {
                        listSortedWith = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        boolean z4 = false;
                        if (pzJournalCacheDatabaseLIZ.LIZ) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry : mapLIZIZ.entrySet()) {
                                if (entry.getValue().LIZ.LJFF >= j2 && (str5 == null || str5.length() == 0 || Intrinsics.areEqual(entry.getValue().LIZ.LJ, str5))) {
                                    if (str6 == null || str6.length() == 0 || Intrinsics.areEqual(entry.getValue().LIZ.LIZLLL, str6)) {
                                        if (str8 == null || str8.length() == 0 || Intrinsics.areEqual(entry.getValue().LIZ.LIZJ, str8)) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                            }
                            listSortedWith = CollectionsKt___CollectionsKt.sortedWith(linkedHashMap.values(), new AComparatorS86S0000000_35(12));
                        } else {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry<Long, C1789860wZJ> entry2 : mapLIZIZ.entrySet()) {
                                if (entry2.getValue().LIZ.LJFF >= j2) {
                                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            if (str5 != null && str5.length() != 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            Map mapLIZ = PzJournalCacheDatabase.LIZ(linkedHashMap2, new ALambdaS86S1000000_35(str5, 4), !z2);
                            if (str6 != null && str6.length() != 0) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            Map mapLIZ2 = PzJournalCacheDatabase.LIZ(mapLIZ, new ALambdaS86S1000000_35(str6, 5), !z3);
                            if (str8 == null || str8.length() == 0) {
                                z4 = true;
                            }
                            listSortedWith = CollectionsKt___CollectionsKt.sortedWith(PzJournalCacheDatabase.LIZ(mapLIZ2, new ALambdaS86S1000000_35(str8, 6), !z4).values(), new AComparatorS86S0000000_35(13));
                        }
                    }
                } else {
                    listSortedWith = null;
                }
                C1789640wYx c1789640wYx2 = c1789640wYx;
                PzDBCacheManager pzDBCacheManager3 = PzDBCacheManager.LIZ;
                PzDBCacheManager.LJ(c1789640wYx2);
                return listSortedWith;
            }
        });
        if (this.LIZJ.getValue() != null) {
            StringBuilder sb = new StringBuilder("SELECT * FROM pz_journals WHERE time_of_show >= ?");
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" AND domain = '");
                sb2.append(str);
                sb2.append('\'');
                sb.append(StringBuilderCache.release(sb2));
            }
            if (str2 != null && str2.length() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" AND uid = '");
                sb3.append(str2);
                sb3.append('\'');
                sb.append(StringBuilderCache.release(sb3));
            }
            if (str3 != null && str3.length() != 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND component_id = '");
                sb4.append(str3);
                sb4.append('\'');
                sb.append(StringBuilderCache.release(sb4));
            }
            if (str4 != null && str4.length() != 0) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND component_type = '");
                sb5.append(str4);
                sb5.append('\'');
                sb.append(StringBuilderCache.release(sb5));
            }
            sb.append(" ORDER BY time_of_show");
            new SimpleSQLiteQuery(sb.toString(), new Object[]{Long.valueOf(j)});
            throw null;
        }
        return list;
    }

    public final void LIZ(final long j, final String componentId, final String componentType, final long j2, final List<String> locTags, final List<String> serverTags, C1789640wYx c1789640wYx) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(locTags, "locTags");
        Intrinsics.checkNotNullParameter(serverTags, "serverTags");
        if (j < 0) {
            return;
        }
        PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
        final String domain = this.LIZ;
        final String uid = this.LIZIZ;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(uid, "uid");
        PzDBCacheManager.LJIIIIZZ(c1789640wYx, new Function1<PzJournalCacheDatabase, Unit>() { // from class: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$insert$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PzJournalCacheDatabase pzJournalCacheDatabase) {
                PzJournalCacheDatabase pzJournalCacheDatabase2 = pzJournalCacheDatabase;
                if (pzJournalCacheDatabase2 != null) {
                    long j3 = j;
                    String componentId2 = componentId;
                    String componentType2 = componentType;
                    long j4 = j2;
                    List<String> locTags2 = locTags;
                    List<String> serverTags2 = serverTags;
                    String domain2 = domain;
                    String uid2 = uid;
                    Intrinsics.checkNotNullParameter(componentId2, "componentId");
                    Intrinsics.checkNotNullParameter(componentType2, "componentType");
                    Intrinsics.checkNotNullParameter(locTags2, "locTags");
                    Intrinsics.checkNotNullParameter(serverTags2, "serverTags");
                    Intrinsics.checkNotNullParameter(domain2, "domain");
                    Intrinsics.checkNotNullParameter(uid2, "uid");
                    if (!pzJournalCacheDatabase2.LIZJ.containsKey(Long.valueOf(j3))) {
                        C1790010wZY c1790010wZY = new C1790010wZY(Long.valueOf(j3), componentId2, componentType2, uid2, domain2, j4, 192);
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Iterator<String> it = locTags2.iterator();
                        while (it.hasNext()) {
                            linkedHashSet.add(new C1789090wY4(j3, null, it.next()));
                        }
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        Iterator<String> it2 = serverTags2.iterator();
                        while (it2.hasNext()) {
                            linkedHashSet2.add(new C1789140wY9(j3, null, it2.next()));
                        }
                        pzJournalCacheDatabase2.LIZLLL(j3, new C1789860wZJ(c1790010wZY, linkedHashSet, linkedHashSet2));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
