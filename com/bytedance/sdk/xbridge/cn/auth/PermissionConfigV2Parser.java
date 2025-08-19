package com.bytedance.sdk.xbridge.cn.auth;

import X.C0UT2;
import X.C1518970pWO;
import X.C1522240pbf;
import X.C1522250pbg;
import X.C1522300pbl;
import X.C1522310pbm;
import X.C320100CZx;
import X.C411860Fyf;
import X.C785370Uke;
import X.InterfaceC1522260pbh;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthConfigType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PermissionConfigV2Parser {
    public static final ConcurrentHashMap<String, C785370Uke> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C411860Fyf> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LJ = new ConcurrentHashMap<>();
    public static InterfaceC1522260pbh LJFF;
    public static String LJI;

    public static C0UT2 LIZJ() {
        C0UT2 c0ut2;
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LJ;
        if (concurrentHashMap.get("") != null) {
            Boolean bool = concurrentHashMap.get("");
            Intrinsics.checkNotNull(bool);
            if (!bool.booleanValue()) {
                ConcurrentHashMap<String, C411860Fyf> concurrentHashMap2 = LIZIZ;
                C411860Fyf c411860Fyf = concurrentHashMap2.get("");
                JSONObject jSONObject = null;
                if (c411860Fyf != null && c411860Fyf.LIZJ != null) {
                    synchronized (concurrentHashMap) {
                        C785370Uke c785370Uke = LIZ.get("");
                        if (c785370Uke != null) {
                            C411860Fyf c411860Fyf2 = concurrentHashMap2.get("");
                            if (c411860Fyf2 != null) {
                                jSONObject = c411860Fyf2.LIZJ;
                            }
                            C0UT2 c0ut2LJIIJ = LJIIJ(jSONObject);
                            Intrinsics.checkNotNullParameter(c0ut2LJIIJ, "<set-?>");
                            c785370Uke.LIZJ = c0ut2LJIIJ;
                        }
                        concurrentHashMap.put("", Boolean.TRUE);
                    }
                }
            }
        }
        C785370Uke c785370Uke2 = LIZ.get("");
        if (c785370Uke2 == null || (c0ut2 = c785370Uke2.LIZJ) == null) {
            return new C0UT2(0, false, false);
        }
        return c0ut2;
    }

    public static Map LJFF() {
        Map<String, C1522300pbl> map;
        Map<String, JSONObject> map2;
        Map<String, JSONObject> map3;
        Map<String, C1522300pbl> map4;
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZLLL;
        if (concurrentHashMap.get("") != null) {
            Boolean bool = concurrentHashMap.get("");
            Intrinsics.checkNotNull(bool);
            if (!bool.booleanValue()) {
                ConcurrentHashMap<String, C411860Fyf> concurrentHashMap2 = LIZIZ;
                C411860Fyf c411860Fyf = concurrentHashMap2.get("");
                if (c411860Fyf != null) {
                    map2 = c411860Fyf.LIZIZ;
                } else {
                    map2 = null;
                }
                if (map2 != null) {
                    synchronized (concurrentHashMap) {
                        C411860Fyf c411860Fyf2 = concurrentHashMap2.get("");
                        if (c411860Fyf2 != null && (map3 = c411860Fyf2.LIZIZ) != null) {
                            for (Map.Entry<String, JSONObject> entry : map3.entrySet()) {
                                C785370Uke c785370Uke = LIZ.get("");
                                if (c785370Uke != null && (map4 = c785370Uke.LIZIZ) != null && map4.get(entry.getKey()) == null) {
                                    if (!TypeIntrinsics.isMutableMap(map4)) {
                                        map4 = null;
                                    }
                                    if (map4 != null) {
                                        map4.put(entry.getKey(), LJIIIIZZ(entry.getValue()));
                                    }
                                }
                            }
                        }
                        LIZLLL.put("", Boolean.TRUE);
                    }
                }
            }
        }
        C785370Uke c785370Uke2 = LIZ.get("");
        if (c785370Uke2 == null || (map = c785370Uke2.LIZIZ) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public static int LIZLLL(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        ConcurrentHashMap<String, C785370Uke> concurrentHashMap = LIZ;
        C785370Uke c785370Uke = concurrentHashMap.get(namespace);
        if (c785370Uke == null && (c785370Uke = concurrentHashMap.get("")) == null) {
            return -1;
        }
        return c785370Uke.LIZLLL;
    }

    public static C0UT2 LJIIJ(JSONObject jSONObject) {
        int iOptInt;
        boolean z;
        boolean z2 = false;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("sign_verify_mode");
        } else {
            iOptInt = 0;
        }
        if (jSONObject != null && jSONObject.optInt("enable_jsb_auth") == 1) {
            z = true;
        } else {
            z = false;
            if (jSONObject != null) {
            }
            return new C0UT2(iOptInt, z, z2);
        }
        if (jSONObject.optInt("enable_jsb_call_limit") == 1) {
            z2 = true;
        }
        return new C0UT2(iOptInt, z, z2);
    }

    public static List LJIIIZ(JSONArray jSONArray) {
        List listEmptyList;
        List listEmptyList2;
        Long lValueOf;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                String strOptString = jSONObjectOptJSONObject.optString("pattern");
                Intrinsics.checkNotNullExpressionValue(strOptString, "configObj.optString(\"pattern\")");
                C1518970pWO c1518970pWO = AuthBridgeAccess.Companion;
                String strOptString2 = jSONObjectOptJSONObject.optString("group");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "configObj.optString(\"group\")");
                c1518970pWO.getClass();
                AuthBridgeAccess authBridgeAccessLIZ = C1518970pWO.LIZ(strOptString2);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("included_methods");
                if (jSONArrayOptJSONArray != null) {
                    listEmptyList = LJI(jSONArrayOptJSONArray, AFLambdaS364S0000000_11.get$arr$(58));
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("excluded_methods");
                if (jSONArrayOptJSONArray2 != null) {
                    listEmptyList2 = LJI(jSONArrayOptJSONArray2, AFLambdaS364S0000000_11.get$arr$(59));
                } else {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                if (jSONObjectOptJSONObject.has("appid")) {
                    lValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong("appid"));
                } else {
                    lValueOf = null;
                }
                arrayList.add(new C1522310pbm(strOptString, authBridgeAccessLIZ, listEmptyList, listEmptyList2, lValueOf));
            }
        }
        return arrayList;
    }

    public static C1522300pbl LJIIIIZZ(JSONObject jSONObject) {
        AuthConfigType authConfigType;
        List listEmptyList;
        String strOptString;
        List listEmptyList2;
        List listEmptyList3;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("method_call_limits");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "methodCallLimitRaw.keys()");
        while (true) {
            List listLJI = null;
            if (!itKeys.hasNext()) {
                break;
            }
            String method = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(method, "method");
            Integer numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optJSONObject(method).optInt("runtime_call_count"));
            String strOptString2 = jSONObjectOptJSONObject.optJSONObject(method).optString("runtime_call_frequency");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(method);
            if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("url")) != null) {
                listLJI = LJI(jSONArrayOptJSONArray, AFLambdaS364S0000000_11.get$arr$(60));
            }
            linkedHashMap.put(method, new C320100CZx(numValueOf, strOptString2, listLJI));
        }
        C1522250pbg c1522250pbg = AuthConfigType.Companion;
        String strOptString3 = jSONObject.optString("type");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "configDetail.optString(\"type\")");
        c1522250pbg.getClass();
        if (Intrinsics.areEqual(strOptString3, "h5")) {
            authConfigType = AuthConfigType.WEB;
        } else if (Intrinsics.areEqual(strOptString3, "lynx")) {
            authConfigType = AuthConfigType.LYNX;
        } else {
            authConfigType = AuthConfigType.UNKNOWN;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("safe_urls");
        if (jSONArrayOptJSONArray2 != null) {
            listEmptyList = LJI(jSONArrayOptJSONArray2, AFLambdaS364S0000000_11.get$arr$(55));
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("public_key");
        if (jSONObjectOptJSONObject3 == null || (strOptString = jSONObjectOptJSONObject3.optString("RSA")) == null) {
            strOptString = "";
        }
        C1522240pbf c1522240pbf = new C1522240pbf(strOptString);
        C1518970pWO c1518970pWO = AuthBridgeAccess.Companion;
        String strOptString4 = jSONObject.optString("group");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "configDetail.optString(\"group\")");
        c1518970pWO.getClass();
        AuthBridgeAccess authBridgeAccessLIZ = C1518970pWO.LIZ(strOptString4);
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("included_methods");
        if (jSONArrayOptJSONArray3 != null) {
            listEmptyList2 = LJI(jSONArrayOptJSONArray3, AFLambdaS364S0000000_11.get$arr$(56));
        } else {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("excluded_methods");
        if (jSONArrayOptJSONArray4 != null) {
            listEmptyList3 = LJI(jSONArrayOptJSONArray4, AFLambdaS364S0000000_11.get$arr$(57));
        } else {
            listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C1522300pbl(authConfigType, listEmptyList, c1522240pbf, authBridgeAccessLIZ, listEmptyList2, listEmptyList3, linkedHashMap, jSONObject.optInt("v", 1));
    }

    public static List LJI(JSONArray jSONArray, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            Intrinsics.checkNotNullExpressionValue(objOpt, "opt(i)");
            arrayList.add(function1.invoke(objOpt));
        }
        return arrayList;
    }

    public static C1522300pbl LIZ(String str, String namespace) {
        Map<String, C1522300pbl> map;
        ConcurrentHashMap<String, C785370Uke> concurrentHashMap;
        C785370Uke c785370Uke;
        C411860Fyf c411860Fyf;
        Map<String, JSONObject> map2;
        JSONObject jSONObject;
        C785370Uke c785370Uke2;
        Map<String, C1522300pbl> map3;
        Map<String, C1522300pbl> map4;
        Map<String, C1522300pbl> map5;
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        if (str != null && (((c785370Uke = (concurrentHashMap = LIZ).get(namespace)) == null || (map5 = c785370Uke.LIZIZ) == null || map5.get(str) == null) && (c411860Fyf = LIZIZ.get(namespace)) != null && (map2 = c411860Fyf.LIZIZ) != null && (jSONObject = map2.get(str)) != null)) {
            synchronized (concurrentHashMap) {
                C785370Uke c785370Uke3 = concurrentHashMap.get(namespace);
                if ((c785370Uke3 == null || (map4 = c785370Uke3.LIZIZ) == null || map4.get(str) == null) && (c785370Uke2 = concurrentHashMap.get(namespace)) != null && (map3 = c785370Uke2.LIZIZ) != null && TypeIntrinsics.isMutableMap(map3)) {
                    map3.put(str, LJIIIIZZ(jSONObject));
                }
            }
        }
        C785370Uke c785370Uke4 = LIZ.get(namespace);
        if (c785370Uke4 == null || (map = c785370Uke4.LIZIZ) == null) {
            return null;
        }
        return map.get(str);
    }

    public static List LIZIZ(String host, String namespace) {
        List<C1522310pbm> list;
        Map<String, List<C1522310pbm>> map;
        List<C1522310pbm> list2;
        C411860Fyf c411860Fyf;
        Map<String, JSONArray> map2;
        JSONArray jSONArray;
        List<C1522310pbm> list3;
        C785370Uke c785370Uke;
        Map<String, List<C1522310pbm>> map3;
        Map<String, List<C1522310pbm>> map4;
        Map<String, List<C1522310pbm>> map5;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        ConcurrentHashMap<String, C785370Uke> concurrentHashMap = LIZ;
        C785370Uke c785370Uke2 = concurrentHashMap.get(namespace);
        Map<String, List<C1522310pbm>> map6 = null;
        if (c785370Uke2 != null && (map5 = c785370Uke2.LIZ) != null) {
            list = map5.get(host);
        } else {
            list = null;
        }
        if (list == null && (c411860Fyf = LIZIZ.get(namespace)) != null && (map2 = c411860Fyf.LIZ) != null && (jSONArray = map2.get(host)) != null) {
            synchronized (concurrentHashMap) {
                C785370Uke c785370Uke3 = concurrentHashMap.get(namespace);
                if (c785370Uke3 != null && (map4 = c785370Uke3.LIZ) != null) {
                    list3 = map4.get(host);
                } else {
                    list3 = null;
                }
                if (list3 == null && (c785370Uke = concurrentHashMap.get(namespace)) != null && (map3 = c785370Uke.LIZ) != null) {
                    if (TypeIntrinsics.isMutableMap(map3)) {
                        map6 = map3;
                    }
                    if (map6 != null) {
                        map6.put(host, LJIIIZ(jSONArray));
                    }
                }
            }
        }
        C785370Uke c785370Uke4 = concurrentHashMap.get(namespace);
        if (c785370Uke4 == null || (map = c785370Uke4.LIZ) == null || (list2 = map.get(host)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list2;
    }

    public static void LJII(String str, String str2, boolean z, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        String strReplace$default;
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        Iterator<String> itKeys3;
        Iterator<String> itKeys4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config == null :");
        boolean z2 = false;
        sb.append(false);
        sb.append(", accessKey == null:");
        sb.append(false);
        StringBuilderCache.release(sb);
        if (str != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            Object obj = null;
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("packages")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(str)) != null) {
                LJI = str2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parse config from loader ");
                sb2.append(str2);
                sb2.append(", accessKey: ");
                sb2.append(str);
                sb2.append(", config size: ");
                sb2.append(jSONArrayOptJSONArray.length());
                String msg = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg, "msg");
                InterfaceC1522260pbh interfaceC1522260pbh = LJFF;
                if (interfaceC1522260pbh != null) {
                    interfaceC1522260pbh.log("PermissionConfigV2Parser", msg);
                }
                int length = jSONArrayOptJSONArray.length();
                int i = 0;
                while (i < length) {
                    JSONObject itemConfig = jSONArrayOptJSONArray.optJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(itemConfig, "itemConfig");
                    String strOptString = itemConfig.optString("channel");
                    if (strOptString != null) {
                        if (Intrinsics.areEqual(strOptString, "_jsb_auth")) {
                            strReplace$default = "";
                        } else if (!StringsKt__StringsJVMKt.startsWith$default(strOptString, "_jsb_auth.", z2, 2, obj) || (strReplace$default = StringsKt__StringsJVMKt.replace$default(strOptString, "_jsb_auth.", "", z2, 4, obj)) == null) {
                        }
                        int iOptInt = itemConfig.optInt("package_version", -1);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("parse namespace: ");
                        sb3.append(strReplace$default);
                        sb3.append(", package version: ");
                        sb3.append(iOptInt);
                        String msg2 = StringBuilderCache.release(sb3);
                        Intrinsics.checkNotNullParameter(msg2, "msg");
                        InterfaceC1522260pbh interfaceC1522260pbh2 = LJFF;
                        if (interfaceC1522260pbh2 != null) {
                            interfaceC1522260pbh2.log("PermissionConfigV2Parser", msg2);
                        }
                        if (!z) {
                            C0UT2 c0ut2LJIIJ = LJIIJ(itemConfig.optJSONObject("lynx_global_settings"));
                            ConcurrentHashMap<String, C785370Uke> concurrentHashMap = LIZ;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            JSONObject jSONObjectOptJSONObject3 = itemConfig.optJSONObject(MiPushMessage.KEY_CONTENT);
                            if (jSONObjectOptJSONObject3 != null && (itKeys4 = jSONObjectOptJSONObject3.keys()) != null) {
                                while (itKeys4.hasNext()) {
                                    String host = itKeys4.next();
                                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray(host);
                                    if (jSONArrayOptJSONArray2 != null) {
                                        List listLJIIIZ = LJIIIZ(jSONArrayOptJSONArray2);
                                        Intrinsics.checkNotNullExpressionValue(host, "host");
                                        linkedHashMap.put(host, listLJIIIZ);
                                    }
                                }
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            JSONObject jSONObjectOptJSONObject4 = itemConfig.optJSONObject("content_v2");
                            if (jSONObjectOptJSONObject4 != null && (itKeys3 = jSONObjectOptJSONObject4.keys()) != null) {
                                while (itKeys3.hasNext()) {
                                    String appId = itKeys3.next();
                                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject(appId);
                                    if (jSONObjectOptJSONObject5 != null) {
                                        Intrinsics.checkNotNullExpressionValue(appId, "appId");
                                        linkedHashMap2.put(appId, LJIIIIZZ(jSONObjectOptJSONObject5));
                                    }
                                }
                            }
                            C785370Uke c785370Uke = new C785370Uke(linkedHashMap, linkedHashMap2, c0ut2LJIIJ);
                            c785370Uke.LIZLLL = iOptInt;
                            concurrentHashMap.put(strReplace$default, c785370Uke);
                            ConcurrentHashMap<String, Boolean> concurrentHashMap2 = LIZJ;
                            Boolean bool = Boolean.TRUE;
                            concurrentHashMap2.put(strReplace$default, bool);
                            LIZLLL.put(strReplace$default, bool);
                            LJ.put(strReplace$default, bool);
                        } else {
                            ConcurrentHashMap<String, C785370Uke> concurrentHashMap3 = LIZ;
                            C785370Uke c785370Uke2 = new C785370Uke(new LinkedHashMap(), new LinkedHashMap(), new C0UT2(0, false, false));
                            c785370Uke2.LIZLLL = iOptInt;
                            concurrentHashMap3.put(strReplace$default, c785370Uke2);
                            ConcurrentHashMap<String, C411860Fyf> concurrentHashMap4 = LIZIZ;
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            JSONObject jSONObjectOptJSONObject6 = itemConfig.optJSONObject(MiPushMessage.KEY_CONTENT);
                            if (jSONObjectOptJSONObject6 != null && (itKeys2 = jSONObjectOptJSONObject6.keys()) != null) {
                                while (itKeys2.hasNext()) {
                                    String host2 = itKeys2.next();
                                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject6.optJSONArray(host2);
                                    if (jSONArrayOptJSONArray3 != null) {
                                        Intrinsics.checkNotNullExpressionValue(host2, "host");
                                        linkedHashMap3.put(host2, jSONArrayOptJSONArray3);
                                    }
                                }
                            }
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            JSONObject jSONObjectOptJSONObject7 = itemConfig.optJSONObject("content_v2");
                            if (jSONObjectOptJSONObject7 != null && (itKeys = jSONObjectOptJSONObject7.keys()) != null) {
                                while (itKeys.hasNext()) {
                                    String appId2 = itKeys.next();
                                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject7.optJSONObject(appId2);
                                    if (jSONObjectOptJSONObject8 != null) {
                                        Intrinsics.checkNotNullExpressionValue(appId2, "appId");
                                        linkedHashMap4.put(appId2, jSONObjectOptJSONObject8);
                                    }
                                }
                            }
                            concurrentHashMap4.put(strReplace$default, new C411860Fyf(linkedHashMap3, itemConfig.optJSONObject("lynx_global_settings"), linkedHashMap4));
                            ConcurrentHashMap<String, Boolean> concurrentHashMap5 = LIZJ;
                            Boolean bool2 = Boolean.FALSE;
                            concurrentHashMap5.put(strReplace$default, bool2);
                            LIZLLL.put(strReplace$default, bool2);
                            LJ.put(strReplace$default, bool2);
                        }
                    }
                    i++;
                    z2 = false;
                    obj = null;
                }
            }
        }
    }
}
