package com.bytedance.timon.bpea.impl.exception;

/* loaded from: classes21.dex */
public final class HybridBPEACustomException extends Exception {
    public final String msg;

    public final String getMsg() {
        return this.msg;
    }

    public HybridBPEACustomException(String str) {
        super(str);
        this.msg = str;
    }
}
