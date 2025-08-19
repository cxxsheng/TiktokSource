package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatStartVibrate {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0gEf
            public final String a = "luckycatStartVibrate";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                LuckyDogLogger.i("LuckyDogXBridge", "luckycatStartVibrate on call");
                if (C1162070gEk.LIZ.LIZ(xReadableMap.getInt("duration") * 1)) {
                    luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
                } else {
                    luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), "fail");
                }
            }
        };
    }
}
