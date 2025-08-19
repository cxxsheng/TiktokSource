package com.ss.android.agilelogger.formatter;

/* loaded from: classes41.dex */
public class FormatException extends RuntimeException {
    public static final long serialVersionUID = -5365630128856068164L;

    public FormatException() {
    }

    public FormatException(Throwable th) {
        super(th);
    }

    public FormatException(String str) {
        super(str);
    }

    public FormatException(String str, Throwable th) {
        super(str, th);
    }
}
