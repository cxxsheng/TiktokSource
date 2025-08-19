package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatScanCode {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwX
            public final String a = "luckycatScanCode";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                Activity curActivity = getCurActivity();
                JSONObject jSONObjectXReadableMapToJSONObject = null;
                if (curActivity != null) {
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("LuckyCatScanQrcodeMethod() params.toString() = ");
                        sb.append(xReadableMap.toString());
                        StringBuilderCache.release(sb);
                        jSONObjectXReadableMapToJSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc74", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        th.getLocalizedMessage();
                    }
                    LuckyCatConfigManager.getInstance().starQrScan(curActivity, jSONObjectXReadableMapToJSONObject, new InterfaceC1159930gBI() { // from class: X.0fwW
                        @Override // X.InterfaceC1159930gBI
                        public final void onFailed(int i, String str) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("error_code", i);
                                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.js.xb.LuckyCatScanQrcodeMethod$handle$2", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                            }
                            c1151110fx4.LIZ(0, jSONObject, "failed");
                        }

                        @Override // X.InterfaceC1159930gBI
                        public final void onSuccess(boolean z, String str, String str2) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("jump_url", str);
                                jSONObject.put("data", str2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.js.xb.LuckyCatScanQrcodeMethod$handle$2", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                            }
                            c1151110fx4.LIZ(1, jSONObject, "success");
                        }
                    });
                    return;
                }
                c1151110fx4.LIZ(0, new JSONObject(), "context null");
            }
        };
    }
}
