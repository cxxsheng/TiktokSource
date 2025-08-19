package org.bouncycastle.pkcs;

import java.io.IOException;

/* loaded from: classes41.dex */
public class PKCSIOException extends IOException {
    public Throwable cause;

    public PKCSIOException(String str) {
        super(str);
    }

    public PKCSIOException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
