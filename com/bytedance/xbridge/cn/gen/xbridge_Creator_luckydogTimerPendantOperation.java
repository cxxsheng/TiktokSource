package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckydogTimerPendantOperation {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0c
            public final String a = "luckydogTimerPendantOperation";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            public static void LIZ(String str, JSONObject jSONObject) {
                if (jSONObject != null) {
                    C1222370ho0 c1222370ho0 = new C1222370ho0(null, jSONObject, 4);
                    InterfaceC1153320g0d interfaceC1153320g0d = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
                    if (interfaceC1153320g0d != null) {
                        interfaceC1153320g0d.LIZIZ(str, c1222370ho0);
                        return;
                    }
                    return;
                }
                InterfaceC1153320g0d interfaceC1153320g0d2 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
                if (interfaceC1153320g0d2 == null) {
                    return;
                }
                interfaceC1153320g0d2.LIZLLL(str);
            }

            public static void LIZIZ(JSONObject jSONObject, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, String str) throws JSONException {
                jSONObject.put("error_code", -1);
                jSONObject.put("error_msg", str);
                luckyDogXBridgeCallbackProxy.invoke(0, jSONObject, "failed");
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) throws JSONException {
                LuckyDogLogger.i("luckydogTimerPendantOperation", "LuckyDogTimerPendantOperation on call");
                JSONObject jSONObject = new JSONObject();
                String strOptString = XCollectionsKt.optString(xReadableMap, "operation_type", "");
                if (strOptString.length() == 0) {
                    LIZIZ(jSONObject, luckyDogXBridgeCallbackProxy, "operation_type is empty");
                }
                String strOptString2 = XCollectionsKt.optString(xReadableMap, Scene.SCENE_SERVICE, "");
                if (strOptString2.length() == 0) {
                    LIZIZ(jSONObject, luckyDogXBridgeCallbackProxy, "scene is empty");
                    return;
                }
                switch (strOptString.hashCode()) {
                    case -2121757281:
                        if (strOptString.equals("hide_pendant")) {
                            InterfaceC1153320g0d interfaceC1153320g0d = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
                            if (interfaceC1153320g0d != null) {
                                interfaceC1153320g0d.LJ(strOptString2);
                            }
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "success");
                            break;
                        }
                        LIZIZ(jSONObject, luckyDogXBridgeCallbackProxy, "operation_type is invalid");
                        break;
                    case -1573145462:
                        if (strOptString.equals("start_time")) {
                            InterfaceC1153560g11 interfaceC1153560g11 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
                            if (interfaceC1153560g11 != null) {
                                interfaceC1153560g11.LIZIZ(strOptString2);
                            }
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "success");
                            break;
                        }
                        LIZIZ(jSONObject, luckyDogXBridgeCallbackProxy, "operation_type is invalid");
                        break;
                    case 759013466:
                        if (strOptString.equals("show_pendant")) {
                            String strOptString3 = XCollectionsKt.optString(xReadableMap, MiPushMessage.KEY_EXTRA, "");
                            if (strOptString3.length() == 0) {
                                LIZ(strOptString2, null);
                            } else {
                                try {
                                    LIZ(strOptString2, new JSONObject(strOptString3));
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.xb.luc77", "h", "org/json/JSONException", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("extra = ");
                                    sb.append(strOptString3);
                                    sb.append(", is invalid");
                                    LIZIZ(jSONObject, luckyDogXBridgeCallbackProxy, StringBuilderCache.release(sb));
                                    return;
                                }
                            }
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "success");
                            break;
                        }
                        LIZIZ(jSONObject, luckyDogXBridgeCallbackProxy, "operation_type is invalid");
                        break;
                    case 1630123242:
                        if (strOptString.equals("stop_time")) {
                            InterfaceC1153560g11 interfaceC1153560g112 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
                            if (interfaceC1153560g112 != null) {
                                interfaceC1153560g112.LIZJ(strOptString2);
                            }
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "success");
                            break;
                        }
                        LIZIZ(jSONObject, luckyDogXBridgeCallbackProxy, "operation_type is invalid");
                        break;
                    default:
                        LIZIZ(jSONObject, luckyDogXBridgeCallbackProxy, "operation_type is invalid");
                        break;
                }
            }
        };
    }
}
