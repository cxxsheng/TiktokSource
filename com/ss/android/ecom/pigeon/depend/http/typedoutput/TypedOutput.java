package com.ss.android.ecom.pigeon.depend.http.typedoutput;

import java.io.OutputStream;

/* loaded from: classes35.dex */
public interface TypedOutput {
    String fileName();

    long length();

    String mimeType();

    void writeTo(OutputStream outputStream);
}
