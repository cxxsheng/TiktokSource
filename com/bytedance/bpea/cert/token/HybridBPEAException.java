package com.bytedance.bpea.cert.token;

/* loaded from: classes21.dex */
public final class HybridBPEAException extends Exception {
    public final int errorCode;
    public final String errorMsg;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public HybridBPEAException(int i, String str) {
        super(str);
        this.errorCode = i;
        this.errorMsg = str;
    }
}
