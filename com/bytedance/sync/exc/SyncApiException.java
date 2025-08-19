package com.bytedance.sync.exc;

import X.InterfaceC20330914a8;

/* loaded from: classes37.dex */
public class SyncApiException extends Exception implements InterfaceC20330914a8 {
    public int errorCode;

    @Override // X.InterfaceC20330914a8
    public int getErrorCode() {
        return this.errorCode;
    }

    @Override // X.InterfaceC20330914a8
    public String getErrorMsg() {
        return getMessage();
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public SyncApiException(int i, String str) {
        super(str);
        this.errorCode = i;
    }
}
