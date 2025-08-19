package org.bouncycastle.util;

/* loaded from: classes41.dex */
public class StoreException extends RuntimeException {
    public Throwable _e;

    public StoreException(String str, Throwable th) {
        super(str);
        this._e = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this._e;
    }
}
