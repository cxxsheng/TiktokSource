package org.bouncycastle.cert.crmf;

/* loaded from: classes32.dex */
public class CRMFRuntimeException extends RuntimeException {
    public Throwable cause;

    public CRMFRuntimeException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
