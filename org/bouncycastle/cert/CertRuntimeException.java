package org.bouncycastle.cert;

/* loaded from: classes32.dex */
public class CertRuntimeException extends RuntimeException {
    public Throwable cause;

    public CertRuntimeException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
