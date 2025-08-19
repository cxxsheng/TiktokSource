package com.bytedance.timon.network.http.detect;

import X.C1242630iKg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timon.network.api.INetworkComplianceApiService;
import com.bytedance.timon.network.api.NetworkComplianceBusinessService;
import com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl;
import com.bytedance.timon.ruler.adapter.RulerBusinessServiceImpl;
import com.bytedance.timonbase.report.TMDataCollector;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class NetworkComplianceHttpDetectServiceImpl implements INetworkComplianceApiService {
    public static volatile NetworkComplianceHttpDetectServiceImpl LIZ;

    public static NetworkComplianceHttpDetectServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (NetworkComplianceHttpDetectServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NetworkComplianceHttpDetectServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZ() {
        return "timon_http_detection";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZIZ() {
        return "enable";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void LIZJ(JsonObject jsonObject) {
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void init() {
        NetworkComplianceBusinessService networkComplianceBusinessServiceLIZ = NetworkComplianceBusinessServiceImpl.LIZ();
        JsonObject jsonObjectLJJIIJ = networkComplianceBusinessServiceLIZ.LJJIIJ("timon_http_detection");
        if (jsonObjectLJJIIJ != null && C1242630iKg.LIZ(jsonObjectLJJIIJ)) {
            networkComplianceBusinessServiceLIZ.LJJIJIL(new INetworkComplianceApi() { // from class: X.0iKf
                @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                public final String name() {
                    return "http_response_detector";
                }

                @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                public final INetworkComplianceApi.Type LIZ() {
                    return INetworkComplianceApi.Type.RESPONSE_GUARD;
                }

                @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                public final INetworkComplianceApi.Priority priority() {
                    return INetworkComplianceApi.Priority.MIDDLE;
                }

                @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                public final C1243010iLI LIZIZ(C1242280iK7 c1242280iK7) throws JSONException {
                    Map<String, List<String>> mapInvoke;
                    String str;
                    String asString;
                    JsonElement jsonElement;
                    if (!C1242630iKg.LIZIZ() || Intrinsics.areEqual("https", c1242280iK7.LIZIZ)) {
                        return null;
                    }
                    boolean z = false;
                    Iterator<C722402l9> it = RulerBusinessServiceImpl.LIZ().LJIIJ("http_detection_rules", MapsKt__MapsKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c1242280iK7.LIZLLL), TuplesKt.to("host", c1242280iK7.LIZJ))).LJIIIZ.iterator();
                    while (it.hasNext()) {
                        JsonElement jsonElement2 = it.next().LJ;
                        if (!(jsonElement2 instanceof JsonObject)) {
                            jsonElement2 = null;
                        }
                        JsonObject jsonObject = (JsonObject) jsonElement2;
                        if (jsonObject != null && (jsonElement = jsonObject.get("action")) != null) {
                            asString = jsonElement.getAsString();
                        } else {
                            asString = null;
                        }
                        if (Intrinsics.areEqual("filter", asString)) {
                            z = true;
                        }
                    }
                    if (z) {
                        return null;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("host", c1242280iK7.LIZJ);
                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c1242280iK7.LIZLLL);
                        jSONObject.put("source", c1242280iK7.LIZ);
                        Function0<Map<String, List<String>>> function0 = c1242280iK7.LJI;
                        if (function0 != null && (mapInvoke = function0.invoke()) != null) {
                            for (Map.Entry<String, List<String>> entry : mapInvoke.entrySet()) {
                                if (Intrinsics.areEqual(entry.getKey(), "x-tt-logid")) {
                                    List<String> value = entry.getValue();
                                    if (value != null) {
                                        str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) value);
                                    } else {
                                        str = null;
                                    }
                                    jSONObject.put("logid", str);
                                }
                            }
                        }
                        TMDataCollector.INSTANCE.reportAppLog("timon_http_transmission_problem", jSONObject, false, null);
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.tim.n.ht.detect.det19.HttpRequestDetector", "r", "java/lang/Exception", ProfileManager.VERSION);
                        TMDataCollector.INSTANCE.reportException("HttpRequestDetector", e, "report failed", MapsKt__MapsKt.emptyMap(), false);
                        return null;
                    }
                }
            });
        }
    }
}
