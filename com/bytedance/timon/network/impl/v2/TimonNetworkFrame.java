package com.bytedance.timon.network.impl.v2;

import X.C1095740eVl;
import X.C1242530iKW;
import X.C1242550iKY;
import X.C1243460iM1;
import X.InterfaceC1242780iKv;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.v2.kit.AbsBusinessFrame;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TimonNetworkFrame extends AbsBusinessFrame<InterfaceC1242780iKv<?>> {
    public static boolean LJIIIIZZ;
    public static final TimonNetworkFrame LJIIIZ = new TimonNetworkFrame();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(318));

    @Override // com.bytedance.timonbase.v2.kit.AbsBusinessFrame
    public final void LIZJ() {
    }

    @Override // com.bytedance.timonbase.v2.kit.AbsBusinessFrame
    public final HookType LJ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.AbsBusinessFrame
    public final boolean LJI() {
        boolean z = TMEnv.LIZ;
        return TMEnv.LIZ;
    }

    public final int LJIIJ() {
        JsonElement jsonElement;
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("timon_network_service_v2");
        if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("apm_sample")) != null) {
            return jsonElement.getAsInt();
        }
        return 10000;
    }

    @Override // com.bytedance.timonbase.v2.kit.AbsBusinessFrame
    public final Map<String, String> LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c1242550iKY.LIZ.getPath()));
    }

    @Override // com.bytedance.timonbase.v2.kit.AbsBusinessFrame
    public final Map<String, String> LIZLLL(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) throws JSONException {
        String strJoinToString$default;
        String strJoinToString$default2;
        String strJoinToString$default3;
        Object obj;
        Map mapLJIIIIZZ;
        Map mapLJIIIIZZ2;
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", interfaceC1242780iKv.getUrl());
        jSONObject.put("source", interfaceC1242780iKv.source());
        jSONObject.put("happens_time", interfaceC1242780iKv.LJI());
        jSONObject.put("req_method", interfaceC1242780iKv.LIZ());
        jSONObject.put("status_code", interfaceC1242780iKv.getStatusCode());
        jSONObject.put("resp_message", interfaceC1242780iKv.LIZLLL());
        jSONObject.put("log_id", interfaceC1242780iKv.getExtra("x-logid"));
        List<String> list = interfaceC1242780iKv.getRequestHeaders().get("origin");
        Object obj2 = null;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(20), 31, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObject.put("origin", strJoinToString$default);
        List<String> list2 = interfaceC1242780iKv.getRequestHeaders().get("accept");
        if (list2 != null) {
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(21), 31, null);
        } else {
            strJoinToString$default2 = null;
        }
        jSONObject.put("accept", strJoinToString$default2);
        List<String> list3 = interfaceC1242780iKv.getRequestHeaders().get("refer");
        if (list3 != null) {
            strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(list3, null, null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(22), 31, null);
        } else {
            strJoinToString$default3 = null;
        }
        jSONObject.put("refer", strJoinToString$default3);
        Map<String, List<String>> requestHeaders = interfaceC1242780iKv.getRequestHeaders();
        LJIIIZ.getClass();
        Set setLJIIIZ = LJIIIZ(c1242550iKY, "add_request_headers");
        if ((setLJIIIZ instanceof Collection) && setLJIIIZ != null && (mapLJIIIIZZ2 = LJIIIIZZ(setLJIIIZ, requestHeaders)) != null) {
            jSONObject.put("req_headers", GsonProtectorUtils.toJson((Gson) LJII.getValue(), mapLJIIIIZZ2));
        }
        Map<String, List<String>> requestHeaders2 = interfaceC1242780iKv.getRequestHeaders();
        Set setLJIIIZ2 = LJIIIZ(c1242550iKY, "add_response_headers");
        if ((setLJIIIZ2 instanceof Collection) && setLJIIIZ2 != null && (mapLJIIIIZZ = LJIIIIZZ(setLJIIIZ2, requestHeaders2)) != null) {
            jSONObject.put("resp_header", GsonProtectorUtils.toJson((Gson) LJII.getValue(), mapLJIIIIZZ));
        }
        Collection collectionValues = ((ConcurrentHashMap) c1242550iKY.LJ).values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map<String, Object> map = ((ITimonSystem.ExecuteResult) it.next()).LIZJ;
                if (map != null) {
                    obj = map.get("add_diagnose_log");
                } else {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    Object extra = interfaceC1242780iKv.getExtra("ttnet_log");
                    if (extra instanceof String) {
                        obj2 = extra;
                    }
                    String str = (String) obj2;
                    if (str != null && str.length() > 0) {
                        JSONObject jSONObject2 = new JSONObject(str);
                        JSONObject jSONObject3 = new JSONObject();
                        Object objOpt = jSONObject2.opt("redirect_info");
                        if (objOpt != null) {
                            jSONObject3.put("redirect_info", objOpt);
                        }
                        Object objOpt2 = jSONObject2.opt("url_dispatch");
                        if (objOpt2 != null) {
                            jSONObject3.put("url_dispatch", objOpt2);
                        }
                        Object objOpt3 = jSONObject2.opt("tnc_etag");
                        if (objOpt3 != null) {
                            jSONObject3.put("tnc_etag", objOpt3);
                        }
                        jSONObject.put("diagnose_log", jSONObject3);
                    }
                }
            }
        }
        return MapsKt__MapsJVMKt.mapOf(new Pair("basic", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
    }

    public static Map LJIIIIZZ(Collection collection, Map map) {
        boolean z;
        String strJoinToString$default;
        if (collection.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            if (arrayList.contains(key)) {
                if (list != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(19), 31, null);
                } else {
                    strJoinToString$default = null;
                }
                linkedHashMap.put(key, strJoinToString$default);
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    public static Set LJIIIZ(C1242550iKY c1242550iKY, String str) {
        Object obj;
        Collection collectionValues = ((ConcurrentHashMap) c1242550iKY.LJ).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            Map<String, Object> map = ((ITimonSystem.ExecuteResult) it.next()).LIZJ;
            Object obj2 = null;
            if (map != null) {
                obj = map.get(str);
            } else {
                obj = null;
            }
            if (obj instanceof List) {
                obj2 = obj;
            }
            List listEmptyList = (List) obj2;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, listEmptyList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (next instanceof String) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList2);
    }

    @Override // com.bytedance.timonbase.v2.kit.AbsBusinessFrame
    public final void LJFF(Stage stage, C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        if (!LJIIIIZZ) {
            return;
        }
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        if (C1095740eVl.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(interfaceC1242780iKv.getHost());
            sb.append(StringsKt__StringsKt.trimEnd(interfaceC1242780iKv.getPath(), '/'));
            Integer num = (Integer) ((LinkedHashMap) C1095740eVl.LIZIZ).get(StringBuilderCache.release(sb));
            if (num == null || C1242530iKW.LIZ(num.intValue())) {
                super.LJFF(stage, c1242550iKY);
            }
        }
    }
}
