package com.ss.android.ugc.aweme.backflow.mira.opt;

/* loaded from: classes3.dex */
public class NoStackClassNotFoundException extends ClassNotFoundException {
    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this;
    }

    public NoStackClassNotFoundException() {
    }

    public NoStackClassNotFoundException(String str) {
        super(str);
    }

    public NoStackClassNotFoundException(String str, Throwable th) {
        super(str, th);
    }
}
