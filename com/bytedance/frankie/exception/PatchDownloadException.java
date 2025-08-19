package com.bytedance.frankie.exception;

/* loaded from: classes47.dex */
public class PatchDownloadException extends RuntimeException {
    public int errorType;

    public int getErrorType() {
        return this.errorType;
    }

    public PatchDownloadException(String str) {
        this(str, 0);
    }

    public PatchDownloadException(String str, Exception exc) {
        this(str, exc, 0);
    }

    public PatchDownloadException(String str, int i) {
        super(str);
        this.errorType = i;
    }

    public PatchDownloadException(String str, Exception exc, int i) {
        super(str, exc);
        this.errorType = i;
    }
}
