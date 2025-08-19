package com.bytedance.hotfix.runtime.exception;

/* loaded from: classes30.dex */
public class PatchInstallException extends PatchException {
    public int errorType;

    public int getErrorType() {
        return this.errorType;
    }

    public PatchInstallException(String str) {
        this(str, 0);
    }

    public PatchInstallException(String str, Throwable th) {
        this(str, th, 0);
    }

    public PatchInstallException(String str, int i) {
        super(str);
        this.errorType = i;
    }

    public PatchInstallException(String str, Throwable th, int i) {
        super(str, th);
        this.errorType = i;
    }
}
