package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.device.DeviceDialogManager;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatDeleteUnionInfo {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0gEa
            public final String a = "luckycatDeleteUnionInfo";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                LuckyDogLogger.i("LuckyDogXBridge", "LuckycatDeleteUnionInfo on call");
                String strOptString = XCollectionsKt.optString(xReadableMap, "activity_id", "");
                try {
                    JSONObject jSONObject = new JSONObject();
                    DeviceDialogManager.getInstance().deleteFromAppUnionInfo(strOptString);
                    luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "success");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.con.xb.luc93", "h", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyDogXBridge", e.getLocalizedMessage());
                    luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), "fail");
                }
            }
        };
    }
}
