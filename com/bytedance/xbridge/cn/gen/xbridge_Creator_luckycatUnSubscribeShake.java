package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatUnSubscribeShake {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0f
            public final String a = "luckycatUnSubscribeShake";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                LuckyDogLogger.i("LuckyXBridge", "luckycatUnsubscribeShake on call");
                String strOptString = XCollectionsKt.optString(xReadableMap, "business_id", "");
                C1153300g0b.onShakeBridgeEvent(strOptString, "luckycatUnSubscribeShake", "lynx");
                C1153370g0i.LIZ.LIZJ(strOptString);
                luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
            }
        };
    }
}
