package com.vivo.push.util;

/* loaded from: classes3.dex */
public class VivoPushException extends Exception {
    public int mReasonCode;

    public int getCode() {
        return this.mReasonCode;
    }

    public VivoPushException(String str) {
        this(10000, str);
    }

    public VivoPushException(int i, String str) {
        super(str);
        this.mReasonCode = i;
    }
}
