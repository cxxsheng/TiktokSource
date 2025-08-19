package com.ss.android.ugc.aweme.pizza_impl.db.cache;

import X.C1789860wZJ;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaDBJournalCacheConfigAB;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS86S1000000_35;

/* loaded from: classes30.dex */
public final class PzJournalCacheDatabase {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final ConcurrentHashMap<Long, C1789860wZJ> LIZJ;
    public final Lazy LIZLLL;

    public PzJournalCacheDatabase() {
        this(null);
    }

    public final Map<Long, C1789860wZJ> LIZIZ(String str) {
        boolean z = false;
        if (this.LIZIZ && str != null && str.length() != 0) {
            return (Map) ((ConcurrentHashMap) this.LIZLLL.getValue()).get(str);
        }
        ConcurrentHashMap<Long, C1789860wZJ> concurrentHashMap = this.LIZJ;
        if (str == null || str.length() == 0) {
            z = true;
        }
        return LIZ(concurrentHashMap, new ALambdaS86S1000000_35(str, 3), !z);
    }

    public final void LIZJ(Long l) {
        ConcurrentHashMap concurrentHashMap;
        if (l != null) {
            l.longValue();
            C1789860wZJ c1789860wZJRemove = this.LIZJ.remove(l);
            if (this.LIZIZ && c1789860wZJRemove != null && (concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) this.LIZLLL.getValue()).get(c1789860wZJRemove.LIZ.LIZIZ)) != null) {
                concurrentHashMap.remove(l);
            }
        }
    }

    public PzJournalCacheDatabase(List<C1789860wZJ> list) {
        this.LIZ = PizzaDBJournalCacheConfigAB.LIZ().LIZIZ();
        this.LIZIZ = PizzaDBJournalCacheConfigAB.LIZ().LJFF();
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS317S0000000_19.get$arr$(811));
        if (list != null) {
            for (C1789860wZJ c1789860wZJ : list) {
                Long l = c1789860wZJ.LIZ.LIZ;
                if (l != null) {
                    LIZLLL(l.longValue(), c1789860wZJ);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062 A[PHI: r1
      0x0062: PHI (r1v4 java.util.concurrent.ConcurrentHashMap) = (r1v3 java.util.concurrent.ConcurrentHashMap), (r1v5 java.util.concurrent.ConcurrentHashMap) binds: [B:10:0x004b, B:12:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(long r6, X.C1789860wZJ r8) {
        /*
            r5 = this;
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, X.0wZJ> r0 = r5.LIZJ
            r0.put(r1, r8)
            boolean r0 = r5.LIZIZ
            if (r0 == 0) goto L3c
            java.lang.Long r3 = java.lang.Long.valueOf(r6)
            X.0wZY r0 = r8.LIZ
            java.lang.String r4 = r0.LIZIZ
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            if (r1 < r0) goto L3d
            kotlin.Lazy r0 = r5.LIZLLL
            java.lang.Object r2 = r0.getValue()
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            r0 = 410(0x19a, float:5.75E-43)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r1 = kotlin.jvm.internal.AFLambdaS377S0000000_19.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r1 = (kotlin.jvm.internal.AFLambdaS377S0000000_19) r1
            X.0wZv r0 = new X.0wZv
            r0.<init>(r1)
            java.lang.Object r0 = r2.computeIfAbsent(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
        L39:
            r0.put(r3, r8)
        L3c:
            return
        L3d:
            kotlin.Lazy r0 = r5.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r1 = r0.get(r4)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            if (r1 != 0) goto L62
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            kotlin.Lazy r0 = r5.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.putIfAbsent(r4, r1)
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            if (r0 != 0) goto L39
        L62:
            r0 = r1
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pizza_impl.db.cache.PzJournalCacheDatabase.LIZLLL(long, X.0wZJ):void");
    }

    public static Map LIZ(Map map, Function1 function1, boolean z) {
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((Boolean) function1.invoke(entry)).booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
        return map;
    }
}
