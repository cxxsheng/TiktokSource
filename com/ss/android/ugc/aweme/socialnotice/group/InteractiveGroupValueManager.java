package com.ss.android.ugc.aweme.socialnotice.group;

import X.C205116157v;
import X.C205139158s;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes37.dex */
public final class InteractiveGroupValueManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(630));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(631));

    public static InteractiveGroupValueStore LIZIZ() {
        return (InteractiveGroupValueStore) LIZIZ.getValue();
    }

    public static List LIZ() {
        Collection<Integer> collectionValues;
        List mutableList;
        LIZIZ().getClass();
        Map<String, Integer> map = InteractiveGroupValueStore.LIZLLL.get(Integer.valueOf(InteractiveGroupValueStore.LIZIZ.get()));
        if (map == null || (collectionValues = map.values()) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return mutableList;
    }

    public static Integer LIZJ(int i) {
        Object key;
        LIZIZ().getClass();
        Collection<Map<String, Integer>> collectionValues = InteractiveGroupValueStore.LIZLLL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((Map) it.next()).entrySet());
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (i == ((Number) entry.getValue()).intValue()) {
                    key = entry.getKey();
                    break;
                }
            } else {
                key = "";
                break;
            }
        }
        LIZIZ().getClass();
        Map<String, Integer> map = InteractiveGroupValueStore.LIZLLL.get(Integer.valueOf(InteractiveGroupValueStore.LIZIZ.get()));
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(List list, Function0 onUpdated) {
        Intrinsics.checkNotNullParameter(onUpdated, "onUpdated");
        LIZIZ().getClass();
        ConcurrentHashMap<Integer, Map<String, Integer>> concurrentHashMap = InteractiveGroupValueStore.LIZLLL;
        if (concurrentHashMap.isEmpty()) {
            LIZIZ().getClass();
            concurrentHashMap.put(0, InteractiveGroupValueStore.LIZJ.getValue());
        }
        if (list != null) {
            LIZIZ().getClass();
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                C205116157v c205116157v = (C205116157v) it.next();
                Map<String, Integer> map = InteractiveGroupValueStore.LIZLLL.get(Integer.valueOf(InteractiveGroupValueStore.LIZIZ.get()));
                if (map != null) {
                    int iLIZ = c205116157v.LIZ();
                    Integer num = map.get(String.valueOf(c205116157v.LIZIZ()));
                    if (num == null || iLIZ != num.intValue()) {
                    }
                }
                z = true;
            }
            if (z) {
                InteractiveGroupValueStore.LIZIZ.getAndIncrement();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                if (!C205139158s.LIZIZ.LIZIZ().LIZ()) {
                    Iterator it2 = arrayList.iterator();
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull("23");
                    if (intOrNull != null) {
                        int iIntValue = intOrNull.intValue();
                        while (it2.hasNext()) {
                            if (((C205116157v) it2.next()).LIZIZ() == iIntValue) {
                                it2.remove();
                            }
                        }
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    C205116157v c205116157v2 = (C205116157v) it3.next();
                    linkedHashMap.put(String.valueOf(c205116157v2.LIZIZ()), Integer.valueOf(c205116157v2.LIZ()));
                }
                InteractiveGroupValueStore.LIZLLL.put(Integer.valueOf(InteractiveGroupValueStore.LIZIZ.get()), linkedHashMap);
            }
            try {
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    C205116157v c205116157v3 = (C205116157v) it4.next();
                    ((Keva) LIZ.getValue()).storeInt(String.valueOf(c205116157v3.LIZIZ()), c205116157v3.LIZ());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.gr.int88", "uint9gr", "java/lang/Throwable", ProfileManager.VERSION);
                ((Keva) LIZ.getValue()).clear();
                LIZIZ().getClass();
                InteractiveGroupValueStore.LIZIZ.set(0);
                InteractiveGroupValueStore.LIZLLL.clear();
                CrashlyticsWrapper.log("INTERACTIVE_GROUP_KEVA store err", th.toString());
            }
            if (z) {
                onUpdated.invoke();
                EventBusWrapper.post(new Object() { // from class: X.158E
                });
            }
        }
    }
}
