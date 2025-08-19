package com.bytedance.xbridge.cn.gen;

import android.R;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatTaskTimer {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0gEw
            public final String a = "luckycatTaskTimer";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) throws JSONException {
                FrameLayout frameLayout;
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                LuckyDogLogger.i("LuckyXBridge", "LuckyCatTaskTimerMethod on call");
                JSONObject jSONObject = new JSONObject();
                String strOptString = XCollectionsKt.optString(xReadableMap, "task_id", "");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject.put("error_code", -1);
                    jSONObject.put("error_msg", "taskId is empty");
                    luckyDogXBridgeCallbackProxy.invoke(0, jSONObject, "failed");
                }
                String strOptString2 = XCollectionsKt.optString(xReadableMap, "action", "");
                switch (strOptString2.hashCode()) {
                    case -1761413287:
                        if (strOptString2.equals("create_pendant")) {
                            Activity curActivity = getCurActivity();
                            if (curActivity != null && (window = curActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
                            } else {
                                frameLayout = null;
                            }
                            LuckyDogSDK.showTimerTaskPendant(strOptString, frameLayout, null, -1);
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
                            break;
                        }
                        jSONObject.put("error_code", -1);
                        jSONObject.put("error_msg", "action is invalid");
                        luckyDogXBridgeCallbackProxy.invoke(0, jSONObject, "failed");
                        break;
                    case -1522868952:
                        if (strOptString2.equals("start_timer")) {
                            int i = xReadableMap.getInt("timer_interval");
                            if (i > 0) {
                                LuckyDogSDK.startTaskTimer(strOptString, i);
                            } else {
                                LuckyDogSDK.startTaskTimer(strOptString);
                            }
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
                            break;
                        }
                        jSONObject.put("error_code", -1);
                        jSONObject.put("error_msg", "action is invalid");
                        luckyDogXBridgeCallbackProxy.invoke(0, jSONObject, "failed");
                        break;
                    case -1005786936:
                        if (strOptString2.equals("stop_timer")) {
                            LuckyDogSDK.stopTaskTimer(strOptString);
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
                            break;
                        }
                        jSONObject.put("error_code", -1);
                        jSONObject.put("error_msg", "action is invalid");
                        luckyDogXBridgeCallbackProxy.invoke(0, jSONObject, "failed");
                        break;
                    case 1347896753:
                        if (strOptString2.equals("finish_task")) {
                            LuckyDogSDK.stopTaskTimer(strOptString);
                            LuckyDogSDK.stopTaskById(strOptString);
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
                            break;
                        }
                        jSONObject.put("error_code", -1);
                        jSONObject.put("error_msg", "action is invalid");
                        luckyDogXBridgeCallbackProxy.invoke(0, jSONObject, "failed");
                        break;
                    default:
                        jSONObject.put("error_code", -1);
                        jSONObject.put("error_msg", "action is invalid");
                        luckyDogXBridgeCallbackProxy.invoke(0, jSONObject, "failed");
                        break;
                }
            }
        };
    }
}
