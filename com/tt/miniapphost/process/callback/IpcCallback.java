package com.tt.miniapphost.process.callback;

import android.os.Bundle;
import com.tt.miniapphost.IDCreator;

/* loaded from: classes4.dex */
public abstract class IpcCallback {
    public String mCallProcessIdentify;
    public final int mCallbackId = IDCreator.create();

    public abstract void onIpcCallback(Bundle bundle);

    public void onIpcConnectError() {
    }

    public String getCallProcessIdentify() {
        return this.mCallProcessIdentify;
    }

    public int getCallbackId() {
        return this.mCallbackId;
    }

    public IpcCallback() {
    }

    public void finishListenIpcCallback() {
        IpcCallbackManagerProxy.getInstance().unregisterIpcCallback(this.mCallbackId);
    }

    public void setCallProcessIdentify(String str) {
        this.mCallProcessIdentify = str;
    }

    public IpcCallback(String str) {
        this.mCallProcessIdentify = str;
    }
}
