package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatOpenAppMarket {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fyC
            public final String a = "luckycatOpenAppMarket";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                Collection arrayList;
                final JSONArray jSONArray;
                final String strOptString = XCollectionsKt.optString(xReadableMap, "pkg_name", "");
                XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(xReadableMap, "market_pkg_list", null);
                if (xReadableArrayOptArray == null || (arrayList = XCollectionsKt.toObjectList(xReadableArrayOptArray)) == null) {
                    arrayList = new ArrayList();
                }
                try {
                    jSONArray = new JSONArray(arrayList);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc32", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    jSONArray = new JSONArray();
                }
                final Activity curActivity = getCurActivity();
                if (curActivity != null) {
                    if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                        if (luckyCatConfigManager.isAutoDownloadAppInMarket() && ((C0HTS.LIZ() || C0HTS.LIZIZ()) && C1151830fyE.LIZLLL())) {
                            C1151860fyH.LIZ.LIZ(curActivity, strOptString, new InterfaceC1151870fyI() { // from class: X.0fyF
                                @Override // X.InterfaceC1151870fyI
                                public final void onResult(boolean z) {
                                    if (z) {
                                        c1151110fx4.LIZ(1, new JSONObject(), "success");
                                    } else {
                                        C1151830fyE.LIZIZ(curActivity, c1151110fx4, strOptString, jSONArray, "fe_fallback");
                                    }
                                }
                            });
                            return;
                        } else {
                            C1151830fyE.LIZIZ(curActivity, c1151110fx4, strOptString, jSONArray, "fe");
                            return;
                        }
                    }
                    c1151110fx4.LIZ(0, new JSONObject(), "pkg name is null");
                    return;
                }
                c1151110fx4.LIZ(0, new JSONObject(), "activity is null");
            }
        };
    }
}
