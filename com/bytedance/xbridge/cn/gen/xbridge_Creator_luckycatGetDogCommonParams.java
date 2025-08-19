package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetDogCommonParams {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g7C
            public final String a = "luckycatGetDogCommonParams";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) throws JSONException {
                JSONObject jSONObject;
                LuckyDogLogger.i("LuckyDogXBridge", "luckycatGetDogCommonParams on call");
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    HashMap map = new HashMap();
                    LuckyDogSDK.putCommonParams(map);
                    HashMap map2 = new HashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        map2.put(entry.getKey(), entry.getValue());
                    }
                    if (!map2.containsKey("luckydog_settings_version")) {
                        C151U c151u = C151N.LIZ;
                        map2.put("luckydog_settings_version", Integer.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.STATIC)));
                    }
                    if (!map2.containsKey("luckydog_static_settings_version")) {
                        C151U c151u2 = C151N.LIZ;
                        map2.put("luckydog_static_settings_version", Integer.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.STATIC)));
                    }
                    if (!map2.containsKey("luckydog_dynamic_settings_version")) {
                        C151U c151u3 = C151N.LIZ;
                        map2.put("luckydog_dynamic_settings_version", Integer.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.DYNAMIC)));
                    }
                    if (!map2.containsKey("luckydog_polling_settings_version")) {
                        C151U c151u4 = C151N.LIZ;
                        map2.put("luckydog_polling_settings_version", Integer.valueOf(C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.POLL)));
                    }
                    if (map2.containsKey("static_settings_version")) {
                        map2.remove("static_settings_version");
                    }
                    if (map2.containsKey("dynamic_settings_version")) {
                        map2.remove("dynamic_settings_version");
                    }
                    if (map2.containsKey("polling_settings_version")) {
                        map2.remove("polling_settings_version");
                    }
                    jSONObject2.put("dog_params", GsonProtectorUtils.toJson(new Gson(), map2));
                    try {
                        jSONObject = new JSONObject(map2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.js.luc17", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    jSONObject2.put("dog_params_json", jSONObject);
                    try {
                        luckyDogXBridgeCallbackProxy.invoke(1, jSONObject2, "success");
                    } catch (JSONException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.js.luc17", "h", "org/json/JSONException", ProfileManager.VERSION);
                        LuckyDogLogger.e("LuckyDogXBridge", e.getLocalizedMessage());
                        luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), "fail");
                    }
                } catch (JSONException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.js.luc17", "h", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyDogXBridge", e.getLocalizedMessage());
                    luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), "fail");
                }
            }
        };
    }
}
