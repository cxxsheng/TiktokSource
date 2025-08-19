package com.google.common.util.concurrent;

/* loaded from: classes14.dex */
public class UncheckedExecutionException extends RuntimeException {
    public static final long serialVersionUID = 0;

    public UncheckedExecutionException() {
    }

    public UncheckedExecutionException(String str) {
        super(str);
    }

    public UncheckedExecutionException(Throwable th) {
        super(th);
    }

    public UncheckedExecutionException(String str, Throwable th) {
        super(str, th);
    }
}
