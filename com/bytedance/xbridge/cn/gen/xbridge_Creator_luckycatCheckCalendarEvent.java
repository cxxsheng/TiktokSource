package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatCheckCalendarEvent {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.18L6
            public final String a = "luckycatCheckCalendarEvent";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "3.0: luckycatCheckCalendarEvent");
                String strOptString = XCollectionsKt.optString(xReadableMap, "remind_title", "");
                Activity curActivity = getCurActivity();
                if (curActivity != null) {
                    InterfaceC21308518Ki calendarManager = LuckyCatConfigManager.getInstance().getCalendarManager();
                    if (calendarManager != null) {
                        RunnableC436420GxB.LIZ(new C18LC(strOptString, c1151110fx4, calendarManager));
                        return;
                    } else {
                        C1160410gC4.LIZJ("LuckyCatBridge3", "using sdk ability");
                        C818880Vxb.LIZ.LJIIL(curActivity, strOptString, new InterfaceC817480VvL() { // from class: X.18LA
                            @Override // X.InterfaceC817480VvL
                            public final void LIZ(C18LK c18lk) {
                                if (c18lk != null && c18lk.LIZ()) {
                                    c1151110fx4.LIZ(1, C18LJ.LIZ(c18lk), "success");
                                } else {
                                    c1151110fx4.LIZ(0, C18LJ.LIZ(c18lk), "failed");
                                }
                            }
                        });
                        return;
                    }
                }
                c1151110fx4.LIZ(0, new JSONObject(), "failed");
            }
        };
    }
}
