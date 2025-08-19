package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatStopScanTask {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0r
            public final String a = "luckycatStopScanTask";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                LuckyDogLogger.i("LuckyXBridge", "LuckycatStopScanTask on call");
                C1153300g0b.onShakeBridgeEvent("", "luckycatStopScanTask", "lynx");
                ILuckyDogShakeConfig iLuckyDogShakeConfig = C1146870fqE.LIZ.LIZIZ;
                if (iLuckyDogShakeConfig != null) {
                    iLuckyDogShakeConfig.stopScanTask();
                }
                luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
            }
        };
    }
}
