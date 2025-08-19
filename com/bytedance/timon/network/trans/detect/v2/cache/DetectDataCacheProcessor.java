package com.bytedance.timon.network.trans.detect.v2.cache;

import X.C1242840iL1;
import X.C1242870iL4;
import X.C345950DaY;
import X.C959170axU;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.timonbase.TMEnv;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DetectDataCacheProcessor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(324));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(326));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(325));
    public static final ConcurrentHashMap<String, Map<String, Object>> LIZLLL = new ConcurrentHashMap<>();
    public static final Map<String, List<String>> LJ = MapsKt__MapsKt.mapOf(TuplesKt.to("storage", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"storage_B", "storage_KB", "storage_MB", "storage_free_B", "storage_free_KB", "storage_free_MB"})), TuplesKt.to("applist", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"applist", "first_install_time", "last_update_time"})));

    public static ConcurrentHashMap LIZIZ() {
        return (ConcurrentHashMap) LIZ.getValue();
    }

    public static boolean LIZLLL() {
        ConcurrentHashMap concurrentHashMapLIZIZ = LIZIZ();
        if (!concurrentHashMapLIZIZ.isEmpty()) {
            Iterator it = concurrentHashMapLIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                if (!((C1242870iL4) ((Map.Entry) it.next()).getValue()).LIZ.isEmpty()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static Map LIZJ(String str) {
        Iterable<C959170axU> iterableEmptyList;
        String strLIZJ;
        boolean z;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArraySet) LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            String str2 = C1242840iL1.LIZ.get(it.next());
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        arrayList.add("location_origin_items");
        HashMap map = new HashMap();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Map<String, Object> map2 = LIZLLL.get(str);
            if (map2 != null) {
                for (Map.Entry<String, Object> entry : map2.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (Intrinsics.areEqual(next, key)) {
                        HashSet hashSet = new HashSet();
                        if (!(value instanceof List)) {
                            value = null;
                        }
                        List list = (List) value;
                        if (list != null) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                Object obj = ((C959170axU) it3.next()).LIZ;
                                if (!(obj instanceof String)) {
                                    obj = null;
                                }
                                String str3 = (String) obj;
                                if (str3 != null) {
                                    strLIZJ = C345950DaY.LIZJ(str3);
                                } else {
                                    strLIZJ = null;
                                }
                                if (strLIZJ != null && strLIZJ.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!z) {
                                    hashSet.add(strLIZJ);
                                }
                            }
                        }
                        map.put(next, hashSet);
                    }
                }
            }
        }
        if (arrayList.contains("location_origin_items")) {
            HashSet hashSet2 = new HashSet();
            synchronized (LIZIZ()) {
                C1242870iL4 c1242870iL4 = (C1242870iL4) LIZIZ().get("location");
                if (c1242870iL4 == null || (iterableEmptyList = c1242870iL4.LIZ) == null) {
                    iterableEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            for (C959170axU c959170axU : iterableEmptyList) {
                if (c959170axU.LIZIZ.containsKey("longitude")) {
                    Object obj2 = c959170axU.LIZIZ.get("longitude");
                    if (!(obj2 instanceof String)) {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        hashSet2.add(obj2);
                    }
                }
                if (c959170axU.LIZIZ.containsKey("latitude")) {
                    Object obj3 = c959170axU.LIZIZ.get("latitude");
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    if (obj3 != null) {
                        hashSet2.add(obj3);
                    }
                }
            }
            map.put("location_origin_items", hashSet2);
        }
        return map;
    }

    public static void LJ(JsonArray jsonArray, int i) {
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement it2 = it.next();
            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
            String detectContent = it2.getAsString();
            ((CopyOnWriteArraySet) LIZIZ.getValue()).add(detectContent);
            Map<String, List<String>> map = LJ;
            if (map.containsKey(detectContent)) {
                List<String> list = map.get(detectContent);
                if (list != null) {
                    for (String str : list) {
                        ((CopyOnWriteArraySet) LIZJ.getValue()).add(str);
                        Intrinsics.checkExpressionValueIsNotNull(detectContent, "detectContent");
                        LJFF(i, detectContent, str);
                    }
                }
            } else {
                ((CopyOnWriteArraySet) LIZJ.getValue()).add(detectContent);
                Intrinsics.checkExpressionValueIsNotNull(detectContent, "detectContent");
                LJFF(i, detectContent, detectContent);
            }
        }
    }

    public static void LJFF(final int i, String str, String str2) {
        if (str.hashCode() == -793234881 && str.equals("applist")) {
            LIZIZ().putIfAbsent(str2, new C1242870iL4(i) { // from class: X.0iL3
                @Override // X.C1242870iL4
                public final boolean LIZ(C959170axU c959170axU) {
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("android", "Android", "ANDROID");
                    Object obj = c959170axU.LIZ;
                    String packageName = null;
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str3 = (String) obj;
                    Application application = TMEnv.LJ;
                    if (application != null) {
                        packageName = application.getPackageName();
                    }
                    if (!TextUtils.equals(str3, packageName) && !CollectionsKt___CollectionsKt.contains(arrayListArrayListOf, c959170axU.LIZ)) {
                        return true;
                    }
                    return false;
                }
            });
        } else {
            LIZIZ().putIfAbsent(str2, new C1242870iL4(i));
        }
    }

    public static void LIZ(String str, String str2, Map map) {
        C1242870iL4 c1242870iL4;
        synchronized (LIZIZ()) {
            if (LIZIZ().containsKey(str) && (c1242870iL4 = (C1242870iL4) LIZIZ().get(str)) != null) {
                C959170axU c959170axU = new C959170axU(str2, map);
                if (c1242870iL4.LIZ(c959170axU)) {
                    if (c1242870iL4.LIZ.contains(c959170axU)) {
                        c1242870iL4.LIZ.remove(c959170axU);
                    }
                    while (c1242870iL4.LIZ.size() >= c1242870iL4.LIZIZ) {
                        c1242870iL4.LIZ.remove(0);
                    }
                    c1242870iL4.LIZ.add(c959170axU);
                }
            }
        }
    }
}
