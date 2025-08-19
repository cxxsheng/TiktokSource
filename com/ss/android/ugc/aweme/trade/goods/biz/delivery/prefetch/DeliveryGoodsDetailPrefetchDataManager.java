package com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch;

import X.C02NN;
import X.C1002310c54;
import X.C1279410jI0;
import X.C16GN;
import X.C16MT;
import X.C1903340zWL;
import X.C1908580zen;
import X.C20806816Nj;
import X.C20807516Nq;
import X.C2321981Fo1;
import X.C409330Fua;
import X.C959340axl;
import X.C962610b32;
import Y.ACallableS0S5000000_42;
import Y.AConsumerS128S0100000_41;
import Y.AContinuationS0S3000100_42;
import Y.AFunctionS474S0100000_42;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.ss.android.ugc.aweme.trade.goods.net.GoodsDetailRequestApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes38.dex */
public final class DeliveryGoodsDetailPrefetchDataManager {
    public static int LIZJ;
    public static final DeliveryGoodsDetailPrefetchDataManager LIZ = new DeliveryGoodsDetailPrefetchDataManager();
    public static final CopyOnWriteArrayList<C20806816Nj> LIZIZ = new CopyOnWriteArrayList<>();
    public static final Object LIZLLL = new Object();
    public static final Keva LJ = Keva.getRepo("delivery_goods_detail_data_preload_repo");

    public static void LIZIZ() {
        CrashlyticsWrapper.log(4, "GoodsDetailPrefetch", "clearCachePageStructure");
        Keva keva = LJ;
        keva.storeString("delivery_goods_detail_page_structure_cache", "");
        keva.storeLong("delivery_goods_detail_page_structure_cache_time", 0L);
    }

    public final DitoPage LIZJ() {
        Object objCreateFailure;
        String string = LJ.getString("delivery_goods_detail_page_structure_cache", null);
        if (StringUtilsKt.isNonNullOrEmpty(string)) {
            try {
                objCreateFailure = (DitoPage) GsonUtil.fromJson(string, DitoPage.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.biz.del1.pre3.del2", "gcapagstr15", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager = LIZ;
                String message = thM1869exceptionOrNullimpl.getMessage();
                deliveryGoodsDetailPrefetchDataManager.getClass();
                LJFF("page_struct_parse_error", message, false);
                LIZIZ();
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            DitoPage ditoPage = (DitoPage) objCreateFailure;
            long j = LJ.getLong("delivery_goods_detail_page_structure_cache_time", 0L);
            C962610b32.LIZ.getClass();
            C959340axl c959340axl = C962610b32.LIZIZ;
            if (c959340axl.LIZ() && ditoPage != null && System.currentTimeMillis() - j > c959340axl.LIZJ()) {
                if (!C20807516Nq.LIZ.LIZIZ()) {
                    getClass();
                    LJFF("page_struct_expire", null, false);
                }
                LIZIZ();
                return null;
            }
            return ditoPage;
        }
        if (!C20807516Nq.LIZ.LIZIZ()) {
            getClass();
            LJFF("page_struct_empty", null, false);
        }
        return null;
    }

    public static void LJIIIZ(DitoPage pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        CrashlyticsWrapper.log(4, "GoodsDetailPrefetch", "storeCachePageStructure");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String json = null;
        try {
            json = GsonUtil.toJson(pageData);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.biz.del1.pre3.del2", "sto1capagstr15sy", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (json != null && json.length() != 0) {
            Keva keva = LJ;
            keva.storeString("delivery_goods_detail_page_structure_cache", json);
            keva.storeLong("delivery_goods_detail_page_structure_cache_time", System.currentTimeMillis());
            CrashlyticsWrapper.log(4, "GoodsDetailPrefetch", "storeCachePageStructure: cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public static void LJ(String str, boolean z) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("result", str2);
        linkedHashMap.put("err_msg", str);
        C1002310c54.LIZJ("delivery_goods_detail_data_prefetch_extra_request_monitor", linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.util.Map r13, java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LIZ(java.util.Map, java.util.Map):boolean");
    }

    public static void LJIIJ(String str, C20806816Nj c20806816Nj) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        synchronized (LIZLLL) {
            if (LIZJ == 2) {
                LIZ.getClass();
                LJFF("page_struct_empty_after_request", null, false);
                return;
            }
            LIZIZ.add(c20806816Nj);
            if (str != null && str.length() != 0) {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://poi/goodsdetail", false, 2, null)) {
                    return;
                }
                try {
                    objCreateFailure = Uri.parse(str);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.biz.del1.pre3.del2", "trregoodetopt", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Uri uri = (Uri) objCreateFailure;
                if (uri == null) {
                    return;
                }
                int i = LIZJ;
                if (i != 1 && i != 2) {
                    LIZJ = 1;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C1903340zWL.LIZIZ.set(string);
                    try {
                        objCreateFailure2 = uri.getQueryParameter("activity_id");
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tra16.goo.biz.del1.pre3.del2", "trregoodetopt", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    String str2 = (String) objCreateFailure2;
                    if (str2 != null && str2.length() != 0) {
                        try {
                            objCreateFailure3 = uri.getQueryParameter("enterprise_tab_extra");
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.tra16.goo.biz.del1.pre3.del2", "trregoodetopt", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure3)) {
                            objCreateFailure3 = null;
                        }
                        Pair pairLJI = C16GN.LJI((String) objCreateFailure3);
                        C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
                        C409330Fua c409330FuaLIZIZ = PrefetchManager.LIZIZ(null, new ALambdaS159S1200000_31(str2, (String) pairLJI, (Pair<String, Integer>) uri, (Uri) 18));
                        C1908580zen c1908580zen = GoodsDetailRequestApi.LIZ;
                        Map mapLIZIZ = C16MT.LIZIZ(null);
                        c1908580zen.getClass();
                        C1908580zen.LIZIZ(string, mapLIZIZ, false).getGoodsDetailInfo((Map) c409330FuaLIZIZ.LIZIZ).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).map(new AFunctionS474S0100000_42(AFLambdaS395S0000000_37.get$arr$(132), 35)).map(new AFunctionS474S0100000_42(AFLambdaS395S0000000_37.get$arr$(133), 35)).doOnError(new AConsumerS128S0100000_41((Function1) AFLambdaS401S0000000_42.get$arr$(113), 62)).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS401S0000000_42.get$arr$(114), 62));
                        return;
                    }
                    LIZJ = 0;
                }
            }
        }
    }

    public static void LJFF(String str, String str2, boolean z) {
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("result", str3);
        linkedHashMap.put("err_type", str);
        linkedHashMap.put("err_msg", str2);
        C1002310c54.LIZJ("delivery_goods_detail_data_prefetch_monitor", linkedHashMap);
    }

    public static Map LJII(Map map, Map map2, Map map3) {
        if (map != null && map2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                List list = (List) map2.get(entry.getKey());
                if (list != null && (!list.isEmpty())) {
                    Object key = entry.getKey();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : (Iterable) entry.getValue()) {
                        if (list.contains(obj) && map3 != null && map3.containsKey(obj)) {
                            arrayList.add(obj);
                        }
                    }
                    linkedHashMap.put(key, arrayList);
                }
            }
            return linkedHashMap;
        }
        return null;
    }

    public static Map LJIIIIZZ(String str, Map map, Map map2) {
        Collection arrayList;
        Collection collectionValues;
        if (map == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (map2 == null || (arrayList = map2.keySet()) == null) {
            arrayList = new ArrayList();
        }
        arrayList2.addAll(arrayList);
        if (map2 != null && (collectionValues = map2.values()) != null) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) it.next()).iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next());
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (arrayList2.contains(entry.getKey())) {
                if (Intrinsics.areEqual(entry.getKey(), "navigationBar")) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    DitoNode ditoNode = (DitoNode) value;
                    ditoNode.setData(null);
                    ditoNode.setRawData(null);
                    linkedHashMap.put(key, value);
                } else {
                    Object key2 = entry.getKey();
                    Object value2 = entry.getValue();
                    DitoNode ditoNode2 = (DitoNode) value2;
                    if (Intrinsics.areEqual(((DitoNode) entry.getValue()).getSubType(), "lynx")) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("prefetch_data", str);
                        linkedHashMap2.put("is_prefetch_data", ProfileManager.VERSION);
                        JsonObject asJsonObject = GsonUtil.toJsonElement(linkedHashMap2).getAsJsonObject();
                        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                        ditoNode2.setData(new C1279410jI0(asJsonObject));
                        ditoNode2.setRawData(null);
                    } else {
                        Object key3 = entry.getKey();
                        Object value3 = entry.getValue();
                        DitoNode ditoNode3 = (DitoNode) value3;
                        ditoNode3.setData(null);
                        ditoNode3.setRawData(null);
                        linkedHashMap.put(key3, value3);
                    }
                    linkedHashMap.put(key2, value2);
                }
            }
        }
        return linkedHashMap;
    }

    public static void LIZLLL(DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager, String str, String str2, String str3, String str4, long j, int i) {
        long j2 = j;
        if ((i & 16) != 0) {
            j2 = 0;
        }
        deliveryGoodsDetailPrefetchDataManager.getClass();
        Task.callInBackground(new ACallableS0S5000000_42(null, str, str2, str3, str4, 1)).continueWith(new AContinuationS0S3000100_42(j2, str2, str, str3, 1));
    }
}
