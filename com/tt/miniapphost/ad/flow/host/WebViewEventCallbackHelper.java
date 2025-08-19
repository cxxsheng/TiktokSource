package com.tt.miniapphost.ad.flow.host;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class WebViewEventCallbackHelper {
    public final int componentId;

    public final int getComponentId() {
        return this.componentId;
    }

    public WebViewEventCallbackHelper(int i) {
        this.componentId = i;
    }

    public final void success(WebEventCallback webEventCallback) throws JSONException {
        if (webEventCallback == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewId", this.componentId);
            JSONObject jSONObjectBuildErrorMsg = webEventCallback.buildErrorMsg("ok");
            jSONObjectBuildErrorMsg.put("data", jSONObject);
            webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuildErrorMsg));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.flo.hos.web38", "su", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("FlowAdComponent", e);
        }
    }

    public final void fail(WebEventCallback webEventCallback, int i, int i2, String errType, String errMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errType, "errType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (webEventCallback == null) {
            return;
        }
        try {
            JSONObject jSONObjectBuildErrorMsg = webEventCallback.buildErrorMsg(errMsg);
            String strOptString = jSONObjectBuildErrorMsg.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "");
            if (!StringsKt__StringsKt.isBlank(errMsg)) {
                strOptString = strOptString + ' ' + errMsg;
            }
            jSONObjectBuildErrorMsg.put("errCode", i);
            jSONObjectBuildErrorMsg.put("errNo", i2);
            jSONObjectBuildErrorMsg.put("errorType", errType);
            jSONObjectBuildErrorMsg.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, strOptString);
            webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuildErrorMsg));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.flo.hos.web38", "fa", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("FlowAdComponent", e);
        }
    }
}
