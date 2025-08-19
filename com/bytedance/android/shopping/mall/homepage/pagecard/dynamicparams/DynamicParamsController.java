package com.bytedance.android.shopping.mall.homepage.pagecard.dynamicparams;

import O.O;
import X.C589360MxH;
import X.C589700Mxp;
import X.C591350N1e;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class DynamicParamsController {
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, Map<String, Object>>> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Map<String, Object>> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> LIZJ = new ConcurrentHashMap<>();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(314));

    public final void LIZIZ(Map<String, ? extends Object> jsbData) {
        Map<? extends String, ? extends Object> map;
        Map map2;
        Intrinsics.checkNotNullParameter(jsbData, "jsbData");
        Lazy lazy = ECMallLogUtil.LIZ;
        C589360MxH c589360MxH = C589360MxH.LIZIZ;
        ECMallLogUtil.LIZLLL(c589360MxH, O.C("pagecard syncLocalDynamicParams jsbData: ", ToolsKt.LJJIIZ(jsbData)));
        int iLJIIIIZZ = C589700Mxp.LJIIIIZZ(jsbData, "paramsType", -1);
        if (iLJIIIIZZ < 0) {
            ECMallLogUtil.LIZIZ(c589360MxH, "pagecard syncLocalDynamicParams params_type miss");
            return;
        }
        try {
            Object obj = jsbData.get("params");
            if ((obj instanceof Map) && (map = (Map) obj) != null) {
                try {
                    if (iLJIIIIZZ == DynamicParamsType.API_PARAMS_WITH_TAB.getValue()) {
                        this.LIZ.clear();
                        for (Map.Entry<? extends String, ? extends Object> entry : map.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if ((value instanceof Map) && (map2 = (Map) value) != null) {
                                this.LIZ.put(key, new ConcurrentHashMap<>());
                                ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = this.LIZ.get(key);
                                if (concurrentHashMap != null) {
                                    LIZJ(map2, concurrentHashMap);
                                } else {
                                    "Required value was null.".toString();
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                            } else {
                                return;
                            }
                        }
                        return;
                    }
                    if (iLJIIIIZZ == DynamicParamsType.API_PARAMS.getValue()) {
                        this.LIZIZ.clear();
                        LIZJ(map, this.LIZIZ);
                        return;
                    } else {
                        if (iLJIIIIZZ == DynamicParamsType.COMMON_PARAMS.getValue()) {
                            this.LIZJ.clear();
                            this.LIZJ.putAll(map);
                            return;
                        }
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.pag1.dyn7.dyn13", "sylocdyp", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "pagecard syncLocalDynamicParams handle error");
                    return;
                }
            }
            ECMallLogUtil.LIZIZ(c589360MxH, "pagecard syncLocalDynamicParams params miss");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.ma.ho.pag1.dyn7.dyn13", "sylocdyp", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2, "pagecard syncLocalDynamicParams with error params");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZJ(Map<String, ? extends Object> map, ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap) {
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if ((value instanceof Map) && value != null) {
                concurrentHashMap.put(key, value);
            }
        }
    }

    public final Map<String, Object> LIZ(String tabId, String apiKey, Map<String, ? extends Object> paramsContext) {
        Map map;
        Map map2;
        JSONObject jSONObject;
        String str;
        Object objLIZIZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(paramsContext, "paramsContext");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZJ);
        Map<String, Object> map3 = this.LIZIZ.get(apiKey);
        if (map3 != null) {
            linkedHashMap.putAll(map3);
        }
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = this.LIZ.get(tabId);
        if (concurrentHashMap != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, Map<String, Object>> entry : concurrentHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), apiKey)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            Map map4 = (Map) linkedHashMap2.get(apiKey);
            if (map4 != null) {
                linkedHashMap.putAll(map4);
            }
        }
        Map map5 = null;
        try {
            Object obj = paramsContext.get("log_extra");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            objLIZIZ = C591350N1e.LIZIZ(str, Map.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.pag1.dyn7.dyn13", "gnatlocp", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (objLIZIZ instanceof Map) {
            map = (Map) objLIZIZ;
        } else {
            map = null;
        }
        Object obj2 = linkedHashMap.get("log_extra");
        if (obj2 instanceof Map) {
            map2 = (Map) obj2;
        } else {
            map2 = null;
        }
        if (map != null) {
            linkedHashMap.put("log_extra", map);
        }
        if (map2 != null) {
            Object obj3 = linkedHashMap.get("log_extra");
            if (TypeIntrinsics.isMutableMap(obj3)) {
                map5 = (Map) obj3;
            }
            if (map5 != null) {
                Object obj4 = map2.get("tab_name");
                if (obj4 != null) {
                    map5.put("tab_name", obj4);
                }
                Object obj5 = map2.get("tab_order");
                if (obj5 != null) {
                    map5.put("tab_order", obj5);
                }
            }
        }
        Object obj6 = linkedHashMap.get("log_extra");
        if (obj6 != null && (jSONObject = ECHybridGsonUtilKt.toJSONObject(obj6)) != null) {
            linkedHashMap.put("log_extra", jSONObject);
        }
        Object obj7 = paramsContext.get("page_name");
        if (obj7 != null && CollectionsKt___CollectionsKt.contains((List) this.LIZLLL.getValue(), obj7)) {
            linkedHashMap.remove("filters");
        }
        return linkedHashMap;
    }
}
