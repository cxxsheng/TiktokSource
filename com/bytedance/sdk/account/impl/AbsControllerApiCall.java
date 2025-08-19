package com.bytedance.sdk.account.impl;

import X.C0VRO;
import X.C801290VOq;
import X.InterfaceC801990VRi;

/* loaded from: classes13.dex */
public abstract class AbsControllerApiCall {
    public InterfaceC801990VRi a;

    public void cancelApi() {
        InterfaceC801990VRi interfaceC801990VRi = this.a;
        if (interfaceC801990VRi != null) {
            C0VRO c0vro = (C0VRO) interfaceC801990VRi;
            c0vro.LJ = null;
            C801290VOq c801290VOq = c0vro.LJIIL;
            if (c801290VOq != null) {
                c801290VOq.b.compareAndSet(false, true);
            }
        }
    }

    public void attachController(InterfaceC801990VRi interfaceC801990VRi) {
        this.a = interfaceC801990VRi;
    }
}
