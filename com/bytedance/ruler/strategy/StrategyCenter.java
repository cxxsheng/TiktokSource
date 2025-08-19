package com.bytedance.ruler.strategy;

import X.C02AP;
import X.C718102kS;
import X.C719402kf;
import X.C721202kx;
import X.C722102l6;
import X.C722502lA;
import X.C722602lB;
import X.C723302lI;
import X.C723602lL;
import X.C725102la;
import X.InterfaceC724402lT;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.strategy.provider.StrategyProviderCenter;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StrategyCenter {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL() {
        EventCenter.LIZJ("com.bytedance.ruler.strategy.provider.StrategyProviderCenter.update", (StrategyCenter$updateStrategy$1) new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.StrategyCenter$updateStrategy$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                long j;
                C722602lB c722602lB = C721202kx.LIZIZ;
                if (c722602lB != null && c722602lB.LJIJ) {
                    TreeSet<InterfaceC724402lT> treeSet = StrategyProviderCenter.LIZ;
                    C722602lB c722602lB2 = C721202kx.LIZIZ;
                    if (c722602lB2 != null) {
                        j = c722602lB2.LJIJI;
                    } else {
                        j = 15000;
                    }
                    StrategyProviderCenter.LIZIZ(j);
                } else {
                    StrategyProviderCenter.LIZ();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(InterfaceC724402lT interfaceC724402lT) {
        TreeSet<InterfaceC724402lT> treeSet = StrategyProviderCenter.LIZ;
        synchronized (treeSet) {
            treeSet.add(interfaceC724402lT);
        }
    }

    public static C722102l6 LJFF(Map map) {
        String str;
        Object obj = map.get("source");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        return LJ(str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:3:0x0013, B:5:0x001b, B:7:0x0033, B:8:0x0049, B:10:0x004e, B:12:0x0057, B:14:0x005d, B:16:0x0061, B:18:0x0067, B:20:0x006b, B:21:0x0080, B:23:0x0090, B:25:0x00a7, B:26:0x00aa, B:27:0x00b2, B:29:0x00b8, B:30:0x00ce, B:32:0x00d2, B:33:0x00e7, B:35:0x00ef, B:36:0x0115), top: B:44:0x0013 }] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.ThreadLocal, java.lang.ThreadLocal<java.lang.Boolean>] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.02k5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C722102l6 LJ(java.lang.String r17, java.util.Map r18) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ruler.strategy.StrategyCenter.LJ(java.lang.String, java.util.Map):X.02l6");
    }

    public static C722102l6 LIZIZ(String str, List list, Map map, Map map2) {
        List<RuleModel> listLIZIZ;
        List<RuleModel> listLIZIZ2;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        List<RuleModel> list2 = StrategyStore.LIZ;
        C723302lI c723302lILIZLLL = StrategyStore.LIZLLL(str);
        if (c723302lILIZLLL != null) {
            if (list != null && CollectionsKt___CollectionsKt.firstOrNull(list) != null) {
                if (C721202kx.LIZLLL(str).LIZJ && C721202kx.LJIILL && c723302lILIZLLL.LJIIL) {
                    C02AP c02ap = new C02AP();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C725102la c725102laLIZJ = c723302lILIZLLL.LJIIJ.LIZJ((String) it.next());
                        Intrinsics.checkExpressionValueIsNotNull(c725102laLIZJ, "diGraphBuilder.getRuleDiGraph(strategy)");
                        linkedHashSet.addAll(c725102laLIZJ.LIZJ(map, c02ap, c723302lILIZLLL.LJFF, map2));
                    }
                    C722102l6 c722102l6 = new C722102l6(0, null, null, null, null, null, null, CollectionsKt___CollectionsKt.toList(linkedHashSet), 766);
                    c722102l6.LJFF = list;
                    c722102l6.LJII = c02ap.LIZ;
                    C721202kx.LIZLLL(str);
                    c722102l6.LIZIZ = true;
                    return c722102l6;
                }
                long jNanoTime = System.nanoTime();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                long jNanoTime2 = 0;
                if (C721202kx.LJIJI) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        List<RuleModel> list3 = StrategyStore.LIZ;
                        C723602lL c723602lLLIZIZ = StrategyStore.LIZIZ(str, str2);
                        long jNanoTime3 = System.nanoTime();
                        C723302lI c723302lILIZLLL2 = StrategyStore.LIZLLL(str);
                        HashMap map3 = null;
                        if (c723302lILIZLLL2 != null && c723302lILIZLLL2.LJIIIZ != null) {
                            map3 = new HashMap();
                            ArrayList arrayList = new ArrayList();
                            map3.put(str2, arrayList);
                            JsonObject jsonObject = c723302lILIZLLL2.LJIIIZ;
                            if (jsonObject == null) {
                                Intrinsics.throwNpe();
                            }
                            JsonObject asJsonObject = jsonObject.getAsJsonObject(str2);
                            if (asJsonObject != null && (setEntrySet = asJsonObject.entrySet()) != null) {
                                Iterator<T> it3 = setEntrySet.iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "_ruleEntry.value");
                                    if (!C723302lI.LIZ("include", map, ((JsonElement) value).getAsJsonObject())) {
                                        arrayList.add(key);
                                    }
                                    Object value2 = entry.getValue();
                                    Intrinsics.checkExpressionValueIsNotNull(value2, "_ruleEntry.value");
                                    if (C723302lI.LIZ("exclude", map, ((JsonElement) value2).getAsJsonObject())) {
                                        arrayList.add(key);
                                    }
                                }
                            }
                        }
                        jNanoTime2 += System.nanoTime() - jNanoTime3;
                        if (c723602lLLIZIZ != null && (listLIZIZ2 = c723602lLLIZIZ.LIZIZ()) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : listLIZIZ2) {
                                C719402kf c719402kf = (C719402kf) obj;
                                if (map3 != null && map3.get(str2) != null) {
                                    Object obj2 = map3.get(str2);
                                    if (obj2 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(obj2, "blacklistMap[_strategyName]!!");
                                    if (!CollectionsKt___CollectionsKt.contains((Iterable) obj2, c719402kf.getKey())) {
                                    }
                                }
                                arrayList2.add(obj);
                            }
                            linkedHashSet2.addAll(arrayList2);
                        }
                    }
                } else {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        String str3 = (String) it4.next();
                        List<RuleModel> list4 = StrategyStore.LIZ;
                        C723602lL c723602lLLIZIZ2 = StrategyStore.LIZIZ(str, str3);
                        if (c723602lLLIZIZ2 != null && (listLIZIZ = c723602lLLIZIZ2.LIZIZ()) != null) {
                            linkedHashSet2.addAll(listLIZIZ);
                        }
                    }
                }
                long jNanoTime4 = System.nanoTime();
                if (linkedHashSet2.isEmpty()) {
                    return new C722102l6(312, "Rules not found", list, null, null, null, null, null, 1012);
                }
                C722102l6 c722102l6LIZ = C718102kS.LIZ(linkedHashSet2, c723302lILIZLLL.LJFF, map, map2);
                long jNanoTime5 = System.nanoTime();
                c722102l6LIZ.LJFF = list;
                C722502lA c722502lA = c722102l6LIZ.LJI;
                c722502lA.LJ = jNanoTime4 - jNanoTime;
                c722502lA.LJFF = jNanoTime5 - jNanoTime;
                c722502lA.LJI = jNanoTime2;
                C721202kx.LIZLLL(str);
                c722102l6LIZ.LIZIZ = false;
                return c722102l6LIZ;
            }
            return new C722102l6(309, "ruleSetArray is empty", null, null, null, null, null, null, 1020);
        }
        return new C722102l6(308, "strategyScene is empty", null, null, null, null, null, null, 1020);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[Catch: all -> 0x008f, TryCatch #0 {all -> 0x008f, blocks: (B:13:0x0033, B:15:0x0048, B:17:0x0050, B:19:0x0054, B:21:0x0058, B:23:0x005c, B:25:0x0064, B:27:0x006a, B:29:0x0070, B:32:0x0085), top: B:91:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01df  */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C722302l8 LIZ(java.lang.String r16, boolean r17, java.util.Map r18, java.util.Map r19) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ruler.strategy.StrategyCenter.LIZ(java.lang.String, boolean, java.util.Map, java.util.Map):X.02l8");
    }
}
