package com.ttnet.org.chromium.net;

/* loaded from: classes41.dex */
public abstract class NetworkException extends CronetException {
    public abstract int getCronetInternalErrorCode();

    public abstract int getErrorCode();

    public abstract boolean immediatelyRetryable();

    public NetworkException(String str, Throwable th) {
        super(str, th);
    }
}
