package com.tt.miniapphost.ad.flow.util;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class EventHelper {
    public static final EventHelper INSTANCE = new EventHelper();

    public final void callbackSuccess(WebEventCallback webEventCallback, int i, int i2, int i3) {
        if (webEventCallback == null) {
            return;
        }
        JsonBuilder jsonBuilder = new JsonBuilder(webEventCallback.buildErrorMsg("ok"));
        JsonBuilder jsonBuilder2 = new JsonBuilder();
        jsonBuilder2.put("viewId", Integer.valueOf(i));
        jsonBuilder2.put("width", Integer.valueOf(NativeDimenUtil.convertPxToRx(i2)));
        jsonBuilder2.put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(i3)));
        jsonBuilder.put("data", jsonBuilder2.build());
        webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }

    public final void callbackFailure(WebEventCallback webEventCallback, int i, int i2, String str, int i3, String errType) {
        String string;
        JSONObject jSONObjectBuildErrorMsg;
        Intrinsics.checkNotNullParameter(errType, "errType");
        BdpLogger.e("FlowAdComponent", BgAudioManagerClient.API_CALLBACK_ERRMSG, str, "errCode", Integer.valueOf(i), "errNo", Integer.valueOf(i2));
        if (webEventCallback == null) {
            return;
        }
        try {
            jSONObjectBuildErrorMsg = webEventCallback.buildErrorMsg("fail");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.flo.uti.EventHelper", "cal1fai1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("FlowAdComponent", e.getMessage());
        }
        if (jSONObjectBuildErrorMsg != null && jSONObjectBuildErrorMsg.has(BgAudioManagerClient.API_CALLBACK_ERRMSG)) {
            string = jSONObjectBuildErrorMsg.get(BgAudioManagerClient.API_CALLBACK_ERRMSG).toString();
        } else {
            string = "";
        }
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("errCode", Integer.valueOf(i));
        jsonBuilder.put("errNo", Integer.valueOf(i2));
        if (str != null) {
            string = string + ' ' + str;
        }
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, string);
        jsonBuilder.put("errorCode", Integer.valueOf(i3));
        jsonBuilder.put("errorType", errType);
        webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }
}
