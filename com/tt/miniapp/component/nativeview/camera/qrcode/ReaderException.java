package com.tt.miniapp.component.nativeview.camera.qrcode;

/* loaded from: classes30.dex */
public abstract class ReaderException extends Exception {
    public static final StackTraceElement[] NO_TRACE;
    public static final boolean isStackTrace;

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }

    public ReaderException() {
    }

    static {
        boolean z;
        if (System.getProperty("surefire.test.class.path") != null) {
            z = true;
        } else {
            z = false;
        }
        isStackTrace = z;
        NO_TRACE = new StackTraceElement[0];
    }

    public ReaderException(Throwable th) {
        super(th);
    }
}
