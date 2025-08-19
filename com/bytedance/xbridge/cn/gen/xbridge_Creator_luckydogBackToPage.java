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
public class xbridge_Creator_luckydogBackToPage {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0gEe
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckydogBackToPage";
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                try {
                    C1162230gF0 c1162230gF0 = new C1162230gF0(xReadableMap.getString("page_id"), xReadableMap.getInt("enter_from_mode"), xReadableMap.getString("enter_from"));
                    PageRouteContext.LJ.getClass();
                    PageRouteContext.LIZ(c1162230gF0);
                    luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.con.xb.luc96", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), th.toString());
                }
            }
        };
    }
}
