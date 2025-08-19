package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.lynx.CloseType;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatContainerIDManager;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyFloatBarViewManager;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatClose {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fyZ
            public final String a = "luckycatClose";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                String schema;
                String containerID;
                String schema2 = null;
                try {
                    String str = "";
                    if (LIZLLL()) {
                        Context context = (Context) provideContext(Context.class);
                        if (context instanceof Activity) {
                            Activity activity = (Activity) context;
                            InterfaceC1152050fya interfaceC1152050fyaLIZIZ = LIZIZ();
                            if (interfaceC1152050fyaLIZIZ != null) {
                                schema2 = interfaceC1152050fyaLIZIZ.getSchema();
                            }
                            LuckyFloatBarViewManager.LJIL(activity, schema2);
                        } else {
                            InterfaceC1152050fya interfaceC1152050fyaLIZIZ2 = LIZIZ();
                            if (interfaceC1152050fyaLIZIZ2 != null) {
                                schema = interfaceC1152050fyaLIZIZ2.getSchema();
                            } else {
                                schema = null;
                            }
                            LuckyFloatBarViewManager.LJIL(null, schema);
                        }
                        InterfaceC1152050fya interfaceC1152050fyaLIZIZ3 = LIZIZ();
                        if (interfaceC1152050fyaLIZIZ3 != null && (containerID = interfaceC1152050fyaLIZIZ3.getContainerID()) != null) {
                            str = containerID;
                        }
                        BulletSdk.INSTANCE.close(str, C1155410g40.b.getBid());
                        c1151110fx4.LIZ(1, new JSONObject(), "lynx page close");
                        return;
                    }
                    String strOptString = XCollectionsKt.optString(xReadableMap, "container_id", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        InterfaceC1152050fya interfaceC1152050fyaLIZ = LuckyCatContainerIDManager.LIZ(strOptString);
                        if (interfaceC1152050fyaLIZ != null) {
                            interfaceC1152050fyaLIZ.close(CloseType.CLOSE_BY_CLOSE_JSB);
                        }
                        c1151110fx4.LIZ(1, new JSONObject(), "");
                        return;
                    }
                    InterfaceC1152050fya interfaceC1152050fyaLIZIZ4 = LIZIZ();
                    if (interfaceC1152050fyaLIZIZ4 != null) {
                        interfaceC1152050fyaLIZIZ4.close(CloseType.CLOSE_BY_CLOSE_JSB);
                        c1151110fx4.LIZ(1, new JSONObject(), "lynx page close");
                        return;
                    }
                    Activity curActivity = getCurActivity();
                    if (curActivity == null) {
                        c1151110fx4.LIZ(0, new JSONObject(), "");
                        return;
                    }
                    boolean zIsDestroyed = curActivity.isDestroyed();
                    if (!curActivity.isFinishing() && !zIsDestroyed) {
                        curActivity.finish();
                    }
                    c1151110fx4.LIZ(1, new JSONObject(), "lynx page close");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc36", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    c1151110fx4.LIZ(0, new JSONObject(), th.toString());
                }
            }
        };
    }
}
