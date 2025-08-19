package com.squareup.okhttp.internal.http;

import java.io.IOException;

/* loaded from: classes37.dex */
public final class RequestException extends Exception {
    @Override // java.lang.Throwable
    public IOException getCause() {
        return (IOException) super.getCause();
    }

    public RequestException(IOException iOException) {
        super(iOException);
    }
}
