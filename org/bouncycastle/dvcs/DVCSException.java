package org.bouncycastle.dvcs;

/* loaded from: classes41.dex */
public class DVCSException extends Exception {
    public static final long serialVersionUID = 389345256020131488L;
    public Throwable cause;

    public DVCSException(String str) {
        super(str);
    }

    public DVCSException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
