package com.tt.miniapp.component.nativeview.camera.qrcode;

/* loaded from: classes30.dex */
public final class NotFoundException extends ReaderException {
    public static final NotFoundException INSTANCE;

    public static NotFoundException getNotFoundInstance() {
        return INSTANCE;
    }

    static {
        NotFoundException notFoundException = new NotFoundException();
        INSTANCE = notFoundException;
        notFoundException.setStackTrace(ReaderException.NO_TRACE);
    }
}
