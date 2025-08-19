package com.ss.android.ugc.aweme.socialnotice.group;

import X.C205133158m;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class InteractiveGroupValueStore {
    public static final InteractiveGroupValueStore LIZ = new InteractiveGroupValueStore();
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);
    public static final Lazy LIZJ;
    public static final ConcurrentHashMap<Integer, Map<String, Integer>> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(632));
        LIZJ = lazy;
        ConcurrentHashMap<Integer, Map<String, Integer>> concurrentHashMap = new ConcurrentHashMap<>();
        LIZLLL = concurrentHashMap;
        concurrentHashMap.put(0, lazy.getValue());
    }

    public static int LIZ(String type) {
        Integer num;
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, Integer> map = LIZLLL.get(Integer.valueOf(LIZIZ.get()));
        if (map != null && (num = map.get(type)) != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) ((LinkedHashMap) LIZJ.getValue()).get(type);
        if (num2 != null) {
            return num2.intValue();
        }
        Lazy lazy = InteractiveGroupValueFetcher.LIZ;
        if (C205133158m.LIZ()) {
            if (InteractiveGroupValueFetcher.LIZIZ("18") != -1) {
                return InteractiveGroupValueFetcher.LIZIZ("18");
            }
            return 546;
        }
        return InteractiveGroupValueFetcher.LIZ();
    }

    public static boolean LIZIZ(int i) {
        int iLIZ;
        Collection<Map<String, Integer>> collectionValues = LIZLLL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        loop0: while (true) {
            if (it.hasNext()) {
                for (Map.Entry entry : ((Map) it.next()).entrySet()) {
                    if (((Number) entry.getValue()).intValue() == i) {
                        iLIZ = LIZ((String) entry.getKey());
                        break loop0;
                    }
                }
            } else {
                iLIZ = i;
                break;
            }
        }
        if (i != iLIZ) {
            return true;
        }
        return false;
    }
}
