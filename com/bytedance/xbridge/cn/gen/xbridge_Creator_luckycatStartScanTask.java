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
public class xbridge_Creator_luckycatStartScanTask {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0p
            public final String a = "luckycatStartScanTask";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                LuckyDogLogger.i("LuckyXBridge", "LuckycatStartScanTask on call");
                C1153300g0b.onShakeBridgeEvent("", "luckycatStartScanTask", "lynx");
                ILuckyDogShakeConfig iLuckyDogShakeConfig = C1146870fqE.LIZ.LIZIZ;
                if (iLuckyDogShakeConfig != null) {
                    iLuckyDogShakeConfig.startScanTask();
                }
                luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
            }
        };
    }
}
