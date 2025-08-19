package com.ss.android.ttve.nativePort;

import X.InterfaceC1755670vgA;

/* loaded from: classes30.dex */
public class TEReverseCallback {
    public InterfaceC1755670vgA listener;

    public void onProgressChanged(double d) {
        InterfaceC1755670vgA interfaceC1755670vgA = this.listener;
        if (interfaceC1755670vgA != null) {
            interfaceC1755670vgA.LIZ(d);
        }
    }

    public void setListener(Object obj) {
        this.listener = (InterfaceC1755670vgA) obj;
    }
}
