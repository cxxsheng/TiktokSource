package com.bytedance.ies.web.jsbridge2;

import X.InterfaceC1429400nBv;

/* loaded from: classes25.dex */
public abstract class BaseStatelessMethod<P, R> extends BaseMethod<P, R> {
    public InterfaceC1429400nBv proxy;

    public abstract R invoke(P p, CallContext callContext);

    @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
    public /* bridge */ /* synthetic */ PermissionGroup getPermission() {
        return super.getPermission();
    }

    public void terminate() throws JsBridgeException {
        InterfaceC1429400nBv interfaceC1429400nBv = this.proxy;
        if (interfaceC1429400nBv != null) {
            interfaceC1429400nBv.LIZ();
            return;
        }
        throw new JsBridgeException(0);
    }

    public void setProxy(InterfaceC1429400nBv interfaceC1429400nBv) {
        this.proxy = interfaceC1429400nBv;
    }

    public void terminate(String str) throws JsBridgeException {
        InterfaceC1429400nBv interfaceC1429400nBv = this.proxy;
        if (interfaceC1429400nBv != null) {
            interfaceC1429400nBv.LIZ();
            return;
        }
        throw new JsBridgeException(0, str);
    }
}
