package org.bouncycastle.cert.dane;

/* loaded from: classes41.dex */
public class DANEException extends Exception {
    public Throwable cause;

    public DANEException(String str) {
        super(str);
    }

    public DANEException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
