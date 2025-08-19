package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.lynx.CloseType;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatContainerIDManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatOpen {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fyY
            public final String a = "luckycatOpen";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                boolean z;
                String containerID;
                String str = "";
                String strOptString = XCollectionsKt.optString(xReadableMap, "schema", "");
                boolean zOptBoolean = XCollectionsKt.optBoolean(xReadableMap, "replace", false);
                XCollectionsKt.optBoolean(xReadableMap, "useSysBrowser", false);
                if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    z = false;
                } else {
                    z = true;
                }
                String containerID2 = null;
                if (z) {
                    c1151110fx4.LIZ(0, new JSONObject(), "schema is null or blank");
                    return;
                }
                if (zOptBoolean) {
                    if (LIZLLL()) {
                        try {
                            InterfaceC1152050fya interfaceC1152050fyaLIZIZ = LIZIZ();
                            if (interfaceC1152050fyaLIZIZ != null && (containerID = interfaceC1152050fyaLIZIZ.getContainerID()) != null) {
                                str = containerID;
                            }
                            BulletSdk.INSTANCE.close(str, C1155410g40.b.getBid());
                            c1151110fx4.LIZ(1, new JSONObject(), "lynx page close");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc87", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            c1151110fx4.LIZ(0, new JSONObject(), th.toString());
                        }
                    } else {
                        InterfaceC1152050fya interfaceC1152050fyaLIZIZ2 = LIZIZ();
                        if (interfaceC1152050fyaLIZIZ2 != null) {
                            containerID2 = interfaceC1152050fyaLIZIZ2.getContainerID();
                        }
                        InterfaceC1152050fya interfaceC1152050fyaLIZ = LuckyCatContainerIDManager.LIZ(containerID2);
                        if (interfaceC1152050fyaLIZ != null) {
                            interfaceC1152050fyaLIZ.close(CloseType.CLOSE_BY_OPEN_NEW_PAGE);
                        }
                    }
                }
                Context context = (Context) provideContext(Context.class);
                if (context != null) {
                    if (LuckyCatConfigManager.getInstance().openSchema(context, strOptString, "jsb")) {
                        c1151110fx4.LIZ(1, new JSONObject(), "success");
                        return;
                    } else {
                        c1151110fx4.LIZ(0, new JSONObject(), "failed");
                        return;
                    }
                }
                c1151110fx4.LIZ(0, new JSONObject(), "context is null");
            }
        };
    }
}
