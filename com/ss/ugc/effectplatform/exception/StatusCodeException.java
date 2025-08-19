package com.ss.ugc.effectplatform.exception;

/* loaded from: classes2.dex */
public final class StatusCodeException extends Exception {
    public int statusCode;

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public StatusCodeException(int i, String str) {
        super(str);
        this.statusCode = i;
    }
}
