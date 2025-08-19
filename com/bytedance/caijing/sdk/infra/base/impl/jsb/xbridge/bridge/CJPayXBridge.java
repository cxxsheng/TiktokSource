package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.annotation.CJPayXBridgeMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class CJPayXBridge {
    public static void LIZ(Context context, String str, JSONObject jSONObject, final IJSBCallback iJSBCallback) throws SecurityException {
        try {
            CJPayXBridge cJPayXBridge = new CJPayXBridge();
            for (Method method : CJPayXBridge.class.getDeclaredMethods()) {
                CJPayXBridgeMethod cJPayXBridgeMethod = (CJPayXBridgeMethod) method.getAnnotation(CJPayXBridgeMethod.class);
                if (cJPayXBridgeMethod != null && str.equals(cJPayXBridgeMethod.value())) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cJPayXBridge, new Object[]{context, jSONObject, new IXPayBaseMethod.ICJPayXBridgeCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.CJPayXBridge.1
                        @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod.ICJPayXBridgeCallback
                        public final void fail(Map<String, Object> map) {
                            IJSBCallback iJSBCallback2 = iJSBCallback;
                            if (iJSBCallback2 != null) {
                                iJSBCallback2.onFailed("", new JSONObject(map));
                            }
                        }

                        @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod.ICJPayXBridgeCallback
                        public final void success(Map<String, Object> map) {
                            IJSBCallback iJSBCallback2 = iJSBCallback;
                            if (iJSBCallback2 != null) {
                                iJSBCallback2.onSuccess(new JSONObject(map));
                            }
                        }
                    }});
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.xb.br.cjp6", "inv1cjpayxbr", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
