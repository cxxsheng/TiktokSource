package com.bytedance.xbridge.cn.gen;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IBindDouyinCallback;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatTransToDouyinAuth {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0k
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatTransToDouyinAuth";
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, final LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                LuckyDogAppLog.onAppLogEvent("luckydog_start_bind_douyin", null);
                LuckyDogApiConfigManager.INSTANCE.bindDouyin(new IBindDouyinCallback() { // from class: X.0g0j
                    @Override // com.bytedance.ug.sdk.luckydog.api.callback.IBindDouyinCallback
                    public final void onSuccess() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("status", 1);
                            jSONObject.put("error_msg", "");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("status", 1);
                            LuckyDogAppLog.onAppLogEvent("luckydog_bind_douyin_result", jSONObject2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.con.xb.LuckyDogXBridgeDouyinAuthMethod$handle$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "");
                    }

                    @Override // com.bytedance.ug.sdk.luckydog.api.callback.IBindDouyinCallback
                    public final void onFailed(int i, String str) throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("status", 0);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("errorCode:");
                            sb.append(i);
                            sb.append(", errMsg:");
                            sb.append(str);
                            jSONObject.put("error_msg", StringBuilderCache.release(sb));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("status", 0);
                            jSONObject2.put("error_code", i);
                            LuckyDogAppLog.onAppLogEvent("luckydog_bind_douyin_result", jSONObject2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.con.xb.LuckyDogXBridgeDouyinAuthMethod$handle$1", "ofai", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        luckyDogXBridgeCallbackProxy.invoke(0, jSONObject, "");
                    }
                });
            }
        };
    }
}
