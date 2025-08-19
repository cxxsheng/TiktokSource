package com.bytedance.mira.signature;

/* loaded from: classes3.dex */
public class VerifyException extends Exception {
    public final int error;

    public VerifyException(int i, String str) {
        super(str);
        this.error = i;
    }

    public VerifyException(int i, String str, Throwable th) {
        super(str, th);
        this.error = i;
    }
}
