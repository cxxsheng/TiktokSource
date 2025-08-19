package com.bytedance.ies.web.jsbridge2;

import X.C1519550pXK;

/* loaded from: classes26.dex */
public class XBridgeSupport {
    public JsBridge2 LIZ;
    public final C1519550pXK LIZIZ = new C1519550pXK();

    public void invoke(Js2JavaCall js2JavaCall) {
        this.LIZ.LIZ.LJIILJJIL(js2JavaCall);
    }

    public void setCallbackHook(CallbackHook callbackHook) {
        this.LIZIZ.LIZ = callbackHook;
    }

    public void setJsBridge2(JsBridge2 jsBridge2) {
        this.LIZ = jsBridge2;
        jsBridge2.LIZJ.addMethodInvocationListener(this.LIZIZ);
    }
}
