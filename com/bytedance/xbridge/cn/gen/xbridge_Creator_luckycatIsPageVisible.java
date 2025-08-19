package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatIsPageVisible {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fx2
            public final String a = "luckycatIsPageVisible";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                boolean zIsShowing;
                InterfaceC1155450g44 luckyCatView;
                Boolean boolValueOf;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    InterfaceC1152050fya interfaceC1152050fyaLIZIZ = LIZIZ();
                    if (interfaceC1152050fyaLIZIZ != null && (boolValueOf = Boolean.valueOf(interfaceC1152050fyaLIZIZ.isPageVisible())) != null) {
                        linkedHashMap.put("visible", boolValueOf);
                        C1160410gC4.LIZJ("LuckyCatPageStatus", "visible = " + boolValueOf);
                        c1151110fx4.invoke(C1151070fx0.LIZJ("success", linkedHashMap));
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc43", "h", "java/lang/Throwable", ProfileManager.VERSION);
                }
                InterfaceC1152050fya interfaceC1152050fyaLIZIZ2 = LIZIZ();
                if (interfaceC1152050fyaLIZIZ2 != null && (luckyCatView = interfaceC1152050fyaLIZIZ2.getLuckyCatView()) != null) {
                    zIsShowing = luckyCatView.isShowing();
                } else {
                    zIsShowing = false;
                }
                linkedHashMap.put("visible", Boolean.valueOf(zIsShowing));
                C1160410gC4.LIZJ("LuckyCatPageStatus", "isShowing = " + zIsShowing);
                c1151110fx4.invoke(C1151070fx0.LIZJ("success", linkedHashMap));
            }
        };
    }
}
