package org.bouncycastle.pkcs;

/* loaded from: classes41.dex */
public class PKCSException extends Exception {
    public Throwable cause;

    public PKCSException(String str) {
        super(str);
    }

    public PKCSException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
