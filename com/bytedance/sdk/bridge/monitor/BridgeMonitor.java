package com.bytedance.sdk.bridge.monitor;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.BridgeManager;
import com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor;
import com.bytedance.sdk.bridge.model.BridgeMonitorInfo;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.services.apm.api.IApmAgent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BridgeMonitor {
    public static final BridgeMonitor INSTANCE = new BridgeMonitor();

    public final void monitorLog(String str, JSONObject jSONObject) {
        IApmAgent iApmAgent = (IApmAgent) ServiceManager.getService(IApmAgent.class);
        if (iApmAgent != null) {
            iApmAgent.monitorLog(str, jSONObject);
        }
    }

    public final JSONObject dealWithFetchMethod(String str, JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2;
        JSONObject jSONObject2 = null;
        if (Intrinsics.areEqual(StringsKt__StringsKt.substringAfterLast$default(str, ".", (String) null, 2, (Object) null), "fetch")) {
            jSONObject2 = new JSONObject();
            jSONObject2.put("bridge_name", str);
            String str2 = "";
            if (jSONObject == null || (strOptString = jSONObject.optString("method")) == null) {
                strOptString = "";
            }
            jSONObject2.put("fetch_method", strOptString);
            if (jSONObject != null && (strOptString2 = jSONObject.optString("url")) != null) {
                str2 = strOptString2;
            }
            jSONObject2.put("fetch_url", str2);
        }
        return jSONObject2;
    }

    public final void monitorJsSuccessEvent(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        IApmAgent iApmAgent = (IApmAgent) ServiceManager.getService(IApmAgent.class);
        if (iApmAgent != null) {
            iApmAgent.monitorEvent("component_bridge_sdk_monitor_success", jSONObject, jSONObject2, jSONObject3);
        }
    }

    public final void monitorEvent(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        IApmAgent iApmAgent = (IApmAgent) ServiceManager.getService(IApmAgent.class);
        if (iApmAgent != null) {
            iApmAgent.monitorEvent("component_bridge_sdk_monitor", jSONObject, jSONObject2, jSONObject3);
        }
    }

    public final void monitorEvent(int i, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        monitorEvent(i, str, jSONObject, jSONObject2, null);
    }

    public final void monitorEvent(int i, String str, JSONObject jSONObject, JSONObject jSONObject2, IBridgeContext iBridgeContext) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(str, i);
        IApmAgent iApmAgent = (IApmAgent) ServiceManager.getService(IApmAgent.class);
        if (iApmAgent != null) {
            iApmAgent.monitorEvent("component_bridge_sdk_monitor", jSONObject3, jSONObject, jSONObject2);
        }
        BridgeManager bridgeManager = BridgeManager.INSTANCE;
        if (bridgeManager.getBridgeConfig().getBridgeMonitorInterceptor() == null) {
            return;
        }
        try {
            BridgeMonitorInfo bridgeMonitorInfo = new BridgeMonitorInfo();
            if (jSONObject2.has("error_msg")) {
                bridgeMonitorInfo.errorMessage = jSONObject2.optString("error_msg");
            }
            if (jSONObject2.has("error_url")) {
                bridgeMonitorInfo.errorUrl = jSONObject2.optString("error_url");
            }
            if (jSONObject2.has("event_type")) {
                bridgeMonitorInfo.eventType = jSONObject2.optString("event_type");
            }
            if (jSONObject2.has("bridge_name")) {
                bridgeMonitorInfo.bridgeName = jSONObject2.optString("bridge_name");
            }
            if (jSONObject2.has("error_activity")) {
                bridgeMonitorInfo.errorActivity = jSONObject2.optString("error_activity");
            }
            if (jSONObject2.has("error_code")) {
                bridgeMonitorInfo.errorCode = jSONObject2.optInt("error_code");
            }
            if (jSONObject2.has("is_sync")) {
                bridgeMonitorInfo.isSync = jSONObject2.optInt("is_sync");
            }
            if (jSONObject2.has("extra_params")) {
                jSONObject2.optJSONObject("extra_params");
            }
            bridgeMonitorInfo.iBridgeContext = iBridgeContext;
            BridgeMonitorInterceptor bridgeMonitorInterceptor = bridgeManager.getBridgeConfig().getBridgeMonitorInterceptor();
            if (bridgeMonitorInterceptor != null) {
                bridgeMonitorInterceptor.bridgeMonitorInfo(bridgeMonitorInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.br.mon.BridgeMonitor", "moe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
