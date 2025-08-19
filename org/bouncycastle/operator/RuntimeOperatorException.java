package org.bouncycastle.operator;

/* loaded from: classes41.dex */
public class RuntimeOperatorException extends RuntimeException {
    public Throwable cause;

    public RuntimeOperatorException(String str) {
        super(str);
    }

    public RuntimeOperatorException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
