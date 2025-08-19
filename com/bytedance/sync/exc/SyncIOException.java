package com.bytedance.sync.exc;

import X.InterfaceC20330914a8;
import java.io.IOException;

/* loaded from: classes37.dex */
public class SyncIOException extends IOException implements InterfaceC20330914a8 {
    public int errorCode;

    @Override // X.InterfaceC20330914a8
    public int getErrorCode() {
        return this.errorCode;
    }

    @Override // X.InterfaceC20330914a8
    public String getErrorMsg() {
        return getMessage();
    }

    public SyncIOException(int i, String str, Throwable th) {
        super(str, th);
        this.errorCode = i;
    }
}
