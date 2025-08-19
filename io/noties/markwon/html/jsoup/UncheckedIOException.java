package io.noties.markwon.html.jsoup;

import java.io.IOException;

/* loaded from: classes30.dex */
public class UncheckedIOException extends RuntimeException {
    public IOException ioException() {
        return (IOException) getCause();
    }

    public UncheckedIOException(IOException iOException) {
        super(iOException);
    }
}
