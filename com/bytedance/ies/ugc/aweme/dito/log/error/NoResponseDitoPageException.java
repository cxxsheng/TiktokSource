package com.bytedance.ies.ugc.aweme.dito.log.error;

/* loaded from: classes32.dex */
public final class NoResponseDitoPageException extends Exception {
    public final Throwable cause;
    public final String message;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public NoResponseDitoPageException() {
        this(null, null);
    }

    public NoResponseDitoPageException(String str, Throwable th) {
        super(str, th);
        this.message = str;
        this.cause = th;
    }
}
