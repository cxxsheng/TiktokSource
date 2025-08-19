package com.bytedance.lynx.webview.cloudservice;

import X.C21701719pk;
import X.C21708319qo;
import X.InterfaceC21699519pO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class TTSccCloudService {

    /* loaded from: classes35.dex */
    public enum RequestError {
        UNKNOWN_ERROR(-1),
        SERVER_ERROR(-2),
        NETWORK_ERROR(-3);

        public final int code;

        public int getCode() {
            return this.code;
        }

        RequestError(int i) {
            this.code = i;
        }
    }

    public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
        String updateVersionCode;
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("sdk_scc_version", 24);
            jSONObject.put("kernel_scc_version", TTWebContext.getInstance().LJIIJ());
            InterfaceC21699519pO interfaceC21699519pOLJ = TTWebContext.LJ();
            if (interfaceC21699519pOLJ == null) {
                updateVersionCode = null;
            } else {
                updateVersionCode = ((C21708319qo) interfaceC21699519pOLJ).LIZ().getUpdateVersionCode();
            }
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION_CODE, updateVersionCode);
            jSONObject.put("source_context", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.cloudservice.TTSccCloudService", "appendInfo2Body", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(boolean z, int i, String str, long j, long j2, String str2) {
        C21701719pk c21701719pk;
        if (TTWebSdk.isWebSdkInit() && (c21701719pk = TTWebContext.getInstance().LIZIZ.LJIIJJI) != null) {
            c21701719pk.onUrlCheckDone(z, i, str, j, j2, str2);
        }
    }
}
