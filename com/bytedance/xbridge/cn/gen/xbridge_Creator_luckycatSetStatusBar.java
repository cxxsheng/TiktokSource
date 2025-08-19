package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatSetStatusBar {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxu
            public final String a = "luckycatSetStatusBar";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                try {
                    Activity curActivity = getCurActivity();
                    String strOptString = XCollectionsKt.optString(xReadableMap, "text_color", "");
                    String strOptString2 = XCollectionsKt.optString(xReadableMap, "bg_color", "");
                    if (curActivity != null) {
                        if (curActivity.isFinishing()) {
                            c1151110fx4.LIZ(0, new JSONObject(), "context null");
                        }
                        if (curActivity.isDestroyed()) {
                            c1151110fx4.LIZ(0, new JSONObject(), "is destroyed");
                            return;
                        }
                        int iHashCode = strOptString.hashCode();
                        if (iHashCode != 93818879) {
                            if (iHashCode == 113101865 && strOptString.equals("white")) {
                                C19843412dh.LIZIZ(curActivity.getWindow(), false);
                            }
                        } else if (strOptString.equals("black")) {
                            C19843412dh.LIZIZ(curActivity.getWindow(), true);
                        }
                        if (!TextUtils.isEmpty(strOptString2)) {
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString2);
                            if (C19843412dh.LJFF) {
                                curActivity.getWindow().setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                        }
                        c1151110fx4.LIZ(1, new JSONObject(), "success");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc29", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    c1151110fx4.LIZ(0, new JSONObject(), th.toString());
                }
            }
        };
    }
}
