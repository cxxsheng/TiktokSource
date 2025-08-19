package com.bytedance.diff.core.exception;

/* loaded from: classes35.dex */
public class PatchException extends RuntimeException {
    public int getErrorCode() {
        return 0;
    }

    public PatchException(String str) {
        super(str);
    }

    public PatchException(String str, Throwable th) {
        super(str, th);
    }
}
