package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge_Creator_scanQrcode {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0L1o
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "scanQrcode";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    QrCodeImpl.LJIIJJI().openQRCodeScanActivity(AppMonitor.INSTANCE.getCurrentActivity(), true, 3);
                    C639802Uv.LIZ(callback, 1, "success", new JSONObject());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.xb.sca40", "h", "java/lang/Exception", ProfileManager.VERSION);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("err_msg", e.getMessage());
                    C639802Uv.LIZ(callback, 0, "fail", jSONObject);
                }
            }
        };
    }
}
