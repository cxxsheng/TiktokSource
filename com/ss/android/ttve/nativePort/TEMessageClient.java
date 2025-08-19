package com.ss.android.ttve.nativePort;

import X.InterfaceC1755810vgO;

/* loaded from: classes30.dex */
public class TEMessageClient {
    public InterfaceC1755810vgO mOnErrorListener;
    public InterfaceC1755810vgO mOnInfoListener;

    public InterfaceC1755810vgO getErrorListener() {
        return this.mOnErrorListener;
    }

    public InterfaceC1755810vgO getInfoListener() {
        return this.mOnInfoListener;
    }

    public void setErrorListener(InterfaceC1755810vgO interfaceC1755810vgO) {
        this.mOnErrorListener = interfaceC1755810vgO;
    }

    public void setInfoListener(InterfaceC1755810vgO interfaceC1755810vgO) {
        this.mOnInfoListener = interfaceC1755810vgO;
    }

    public void nativeCallback_onInfoListener(int i, int i2, float f) {
        InterfaceC1755810vgO interfaceC1755810vgO = this.mOnInfoListener;
        if (interfaceC1755810vgO != null) {
            interfaceC1755810vgO.onCallback(i, i2, f, null);
        }
    }

    public void nativeCallback_onErrorListener(int i, int i2, float f, String str) {
        InterfaceC1755810vgO interfaceC1755810vgO = this.mOnErrorListener;
        if (interfaceC1755810vgO != null) {
            interfaceC1755810vgO.onCallback(i, i2, f, str);
        }
    }
}
