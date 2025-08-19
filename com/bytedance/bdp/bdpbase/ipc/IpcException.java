package com.bytedance.bdp.bdpbase.ipc;

/* loaded from: classes4.dex */
public final class IpcException extends Exception {
    public IpcException(String str) {
        super(str);
    }

    public IpcException(Throwable th) {
        super(th);
    }

    public IpcException(String str, Throwable th) {
        super(str, th);
    }
}
