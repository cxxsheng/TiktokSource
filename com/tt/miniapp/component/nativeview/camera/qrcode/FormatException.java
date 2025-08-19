package com.tt.miniapp.component.nativeview.camera.qrcode;

/* loaded from: classes30.dex */
public final class FormatException extends ReaderException {
    public static final FormatException INSTANCE;

    public FormatException() {
    }

    static {
        FormatException formatException = new FormatException();
        INSTANCE = formatException;
        formatException.setStackTrace(ReaderException.NO_TRACE);
    }

    public static FormatException getFormatInstance() {
        if (ReaderException.isStackTrace) {
            return new FormatException();
        }
        return INSTANCE;
    }

    public FormatException(Throwable th) {
        super(th);
    }

    public static FormatException getFormatInstance(Throwable th) {
        if (ReaderException.isStackTrace) {
            return new FormatException(th);
        }
        return INSTANCE;
    }
}
