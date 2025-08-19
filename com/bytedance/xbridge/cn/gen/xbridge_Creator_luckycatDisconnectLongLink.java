package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.link.LongLinkManager;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatDisconnectLongLink {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0v
            public final String a = "luckycatDisconnectLongLink";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                LuckyDogLogger.i(this.a, "LuckycatStopScanTask on call");
                JSONObject jSONObject = new JSONObject();
                try {
                    if (LongLinkManager.getInstance().tryStopConnect(getCurActivity())) {
                        jSONObject.put("is_success", 1);
                        jSONObject.put("err_msg", "success");
                    } else {
                        jSONObject.put("is_success", 0);
                        jSONObject.put("err_msg", "fail 栈顶activity为空，或者roomId为小于0");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.lin.xb.luc47", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.i("long_link_LinkXBridge", th.getLocalizedMessage());
                }
                luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "");
            }
        };
    }
}
