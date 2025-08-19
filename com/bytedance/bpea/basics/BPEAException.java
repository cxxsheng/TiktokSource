package com.bytedance.bpea.basics;

/* loaded from: classes21.dex */
public final class BPEAException extends Exception {
    public final int errorCode;
    public final String errorMsg;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public BPEAException(int i, String str) {
        super(str);
        this.errorCode = i;
        this.errorMsg = str;
    }
}
