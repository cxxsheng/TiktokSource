package com.bytedance.timon.bpea.impl.exception;

/* loaded from: classes21.dex */
public final class BPEACustomException extends Exception {
    public final String msg;

    public final String getMsg() {
        return this.msg;
    }

    public BPEACustomException(String str) {
        super(str);
        this.msg = str;
    }
}
