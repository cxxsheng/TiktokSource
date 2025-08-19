package org.bouncycastle.crypto.io;

import java.io.IOException;

/* loaded from: classes41.dex */
public class CipherIOException extends IOException {
    public static final long serialVersionUID = 1;
    public final Throwable cause;

    public CipherIOException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
