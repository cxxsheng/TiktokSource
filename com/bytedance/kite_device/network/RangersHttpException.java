package com.bytedance.kite_device.network;

/* loaded from: classes2.dex */
public class RangersHttpException extends Exception {
    public int mResponseCode;

    public int getResponseCode() {
        return this.mResponseCode;
    }

    public RangersHttpException(int i, String str) {
        super(str);
        this.mResponseCode = i;
    }

    public RangersHttpException(int i, Throwable th) {
        super(th);
        this.mResponseCode = i;
    }
}
