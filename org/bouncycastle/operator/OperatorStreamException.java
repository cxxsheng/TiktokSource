package org.bouncycastle.operator;

import java.io.IOException;

/* loaded from: classes41.dex */
public class OperatorStreamException extends IOException {
    public Throwable cause;

    public OperatorStreamException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
