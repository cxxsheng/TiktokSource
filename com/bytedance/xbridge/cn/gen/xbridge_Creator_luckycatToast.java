package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatToast {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwD
            public final String a = "luckycatToast";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                final String strOptString = XCollectionsKt.optString(xReadableMap, "text", "");
                XCollectionsKt.optString(xReadableMap, "type", "success");
                final Activity curActivity = getCurActivity();
                if (curActivity != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "LuckyCatToastMethod_handle");
                    transmitHandler.post(new Runnable() { // from class: X.0fwE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LuckyCatConfigManager.getInstance().showToast(curActivity.getApplicationContext(), strOptString);
                            c1151110fx4.LIZ(1, new JSONObject(), "success");
                        }
                    });
                    return;
                }
                c1151110fx4.LIZ(0, new JSONObject(), "context is null");
            }
        };
    }
}
