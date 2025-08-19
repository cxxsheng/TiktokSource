package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.device.DeviceDialogManager;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetUnionInfo {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0gEq
            public final String a = "luckycatGetUnionInfo";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) throws JSONException {
                LuckyDogLogger.i("LuckyDogXBridge", "LuckycatGetUnionInfo on call");
                String strOptString = XCollectionsKt.optString(xReadableMap, "activity_id", "");
                try {
                    JSONObject jSONObject = new JSONObject();
                    DeviceDialogManager.FromAppUnionInfo fromAppUnionInfo = DeviceDialogManager.getInstance().getFromAppUnionInfo(strOptString);
                    if (fromAppUnionInfo != null) {
                        jSONObject.put("from_app_id", fromAppUnionInfo.fromAppId);
                        jSONObject.put("from_act_hash", fromAppUnionInfo.fromActHash);
                        jSONObject.put("current_app_id", fromAppUnionInfo.curAppId);
                        jSONObject.put("current_act_hash", fromAppUnionInfo.curActHash);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("LuckycatGetUnionInfo() 返回冲突信息 fromAid = ");
                        sb.append(fromAppUnionInfo.fromAppId);
                        LuckyDogLogger.i("LuckyDogXBridge", StringBuilderCache.release(sb));
                    } else {
                        LuckyDogLogger.i("LuckyDogXBridge", "LuckycatGetUnionInfo() 没有冲突信息");
                    }
                    luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "success");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.con.xb.luc95", "h", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyDogXBridge", e.getLocalizedMessage());
                    luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), "fail");
                }
            }
        };
    }
}
