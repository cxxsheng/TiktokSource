package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyCatBaseXBridgeKt;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetBatchSettingsInfo {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g18
            public final String a = "luckycatGetBatchSettingsInfo";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                LuckyDogLogger.i("LuckyDogXBridge", "LuckycatGetBatchSettingsInfo on call");
                String strOptString = XCollectionsKt.optString(xReadableMap, "activity_id", "");
                ArrayList arrayListLIZ = C471690IUy.LIZ(LuckyCatBaseXBridgeKt.getJSONArrayByKey(xReadableMap, "keys"));
                if (arrayListLIZ != null && !arrayListLIZ.isEmpty()) {
                    luckyDogXBridgeCallbackProxy.invoke(1, C471690IUy.LIZIZ(strOptString, arrayListLIZ), "success");
                } else {
                    luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), "msg_is_null");
                }
            }
        };
    }
}
