package org.bouncycastle.cert;

/* loaded from: classes41.dex */
public class CertException extends Exception {
    public Throwable cause;

    public CertException(String str) {
        super(str);
    }

    public CertException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
