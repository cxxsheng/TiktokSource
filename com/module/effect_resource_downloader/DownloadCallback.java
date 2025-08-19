package com.module.effect_resource_downloader;

import X.InterfaceC2318191Fhu;

/* loaded from: classes47.dex */
public class DownloadCallback {
    public InterfaceC2318191Fhu mCallback;
    public long onFail;
    public long onProgress;
    public long onSuccess;

    private native void onFailNative(long j, int i, String str);

    private native void onProgressNative(long j, float f);

    private native void onSuccessNative(long j, String str);

    public DownloadCallback(InterfaceC2318191Fhu interfaceC2318191Fhu) {
        this.mCallback = interfaceC2318191Fhu;
    }

    public void onProgress(float f) {
        InterfaceC2318191Fhu interfaceC2318191Fhu = this.mCallback;
        if (interfaceC2318191Fhu != null) {
            interfaceC2318191Fhu.onProgress(f);
        }
        onProgressNative(this.onProgress, f);
    }

    public void onSuccess(String str) {
        InterfaceC2318191Fhu interfaceC2318191Fhu = this.mCallback;
        if (interfaceC2318191Fhu != null) {
            interfaceC2318191Fhu.onSuccess(str);
        }
        onSuccessNative(this.onSuccess, str);
    }

    public void onFail(int i, String str) {
        InterfaceC2318191Fhu interfaceC2318191Fhu = this.mCallback;
        if (interfaceC2318191Fhu != null) {
            interfaceC2318191Fhu.onFail(i, str);
        }
        onFailNative(this.onFail, i, str);
    }

    public DownloadCallback(long j, long j2, long j3) {
        this.onProgress = j;
        this.onSuccess = j2;
        this.onFail = j3;
    }
}
