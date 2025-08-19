package com.facebook.imagepipeline.net;

/* loaded from: classes32.dex */
public class ExpiredUrlException extends IllegalStateException {
    public ExpiredUrlException() {
    }

    public ExpiredUrlException(Throwable th) {
        super(th);
    }

    public ExpiredUrlException(String str) {
        super(str);
    }

    public ExpiredUrlException(String str, Throwable th) {
        super(str, th);
    }
}
