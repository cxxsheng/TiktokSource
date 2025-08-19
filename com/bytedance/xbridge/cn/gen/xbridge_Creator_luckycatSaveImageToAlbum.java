package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatSaveImageToAlbum {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwL
            public final String a = "luckycatSaveImageToAlbum";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                final JSONObject jSONObject = new JSONObject();
                try {
                    String strOptString = XCollectionsKt.optString(xReadableMap, "base64Code", "");
                    boolean zOptBoolean = XCollectionsKt.optBoolean(xReadableMap, "is_cached", false);
                    if (TextUtils.isEmpty(strOptString)) {
                        jSONObject.put("error_code", -1);
                        jSONObject.put("error_msg", "base64Code is empty");
                        c1151110fx4.LIZ(0, jSONObject, "failed");
                        return;
                    }
                    C1150740fwT.LIZIZ(getCurActivity(), strOptString, zOptBoolean, new InterfaceC1150720fwR() { // from class: X.0fwQ
                        @Override // X.InterfaceC1150720fwR
                        public final void onResult(boolean z) throws JSONException {
                            try {
                                if (z) {
                                    jSONObject.put("error_code", 1);
                                    jSONObject.put("error_msg", "success");
                                    c1151110fx4.LIZ(1, jSONObject, "success");
                                } else {
                                    jSONObject.put("error_code", -1);
                                    jSONObject.put("error_msg", "save image failed");
                                    c1151110fx4.LIZ(0, jSONObject, "failed");
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.LuckyCatSaveImageToAlbumMethod$handle$1", "ores", "org/json/JSONException", ProfileManager.VERSION);
                                c1151110fx4.LIZ(0, jSONObject, "failed");
                            }
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc57", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    c1151110fx4.LIZ(0, jSONObject, "failed");
                }
            }
        };
    }
}
