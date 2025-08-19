package org.bouncycastle.pkix.jcajce;

/* loaded from: classes41.dex */
public class AnnotatedException extends Exception {
    public Throwable _underlyingException;

    public AnnotatedException(String str) {
        this(str, null);
    }

    public AnnotatedException(String str, Throwable th) {
        super(str);
        this._underlyingException = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this._underlyingException;
    }
}
