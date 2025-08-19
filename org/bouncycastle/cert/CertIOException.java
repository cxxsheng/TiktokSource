package org.bouncycastle.cert;

import java.io.IOException;

/* loaded from: classes41.dex */
public class CertIOException extends IOException {
    public Throwable cause;

    public CertIOException(String str) {
        super(str);
    }

    public CertIOException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
