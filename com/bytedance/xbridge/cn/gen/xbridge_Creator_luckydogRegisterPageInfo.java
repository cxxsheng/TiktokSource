package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.base.container.backtopage.PageRouteContext;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckydogRegisterPageInfo {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0gEd
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckydogRegisterPageInfo";
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                try {
                    String string = xReadableMap.getString("page_id");
                    String string2 = xReadableMap.getString("page_type");
                    String string3 = xReadableMap.getString("back_to_schema");
                    PageRouteContext.LJ.getClass();
                    PageRouteContext.LIZLLL(string, string2, string3);
                    luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.con.xb.luc88", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), th.toString());
                }
            }
        };
    }
}
