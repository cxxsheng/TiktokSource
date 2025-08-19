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
public class xbridge_Creator_luckycatDeleteCalendarEvent {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.18L5
            public final String a = "luckycatDeleteCalendarEvent";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                InterfaceC21308518Ki calendarManager = LuckyCatConfigManager.getInstance().getCalendarManager();
                C1160410gC4.LIZJ("LuckyCatBridge3", "3.0: luckycatDeleteCalendarEvent");
                String strOptString = XCollectionsKt.optString(xReadableMap, "remind_title", "");
                boolean zOptBoolean = XCollectionsKt.optBoolean(xReadableMap, "is_full_match", false);
                Activity curActivity = getCurActivity();
                if (curActivity != null) {
                    if (calendarManager != null) {
                        C1160410gC4.LIZJ("LuckyCatBridge3", "using host ability");
                        RunnableC436420GxB.LIZ(new C18L4(strOptString, c1151110fx4, zOptBoolean, calendarManager, curActivity));
                        return;
                    } else {
                        C1160410gC4.LIZJ("LuckyCatBridge3", "using sdk ability");
                        C818880Vxb.LIZ.LJIILIIL(curActivity, strOptString, new InterfaceC817480VvL() { // from class: X.18LB
                            @Override // X.InterfaceC817480VvL
                            public final void LIZ(C18LK c18lk) {
                                if (c18lk != null && c18lk.LIZ()) {
                                    c1151110fx4.LIZ(1, C18LJ.LIZ(c18lk), "success");
                                } else {
                                    c1151110fx4.LIZ(0, C18LJ.LIZ(c18lk), "failed");
                                }
                            }
                        }, zOptBoolean);
                        return;
                    }
                }
                c1151110fx4.LIZ(0, new JSONObject(), "failed");
            }
        };
    }
}
