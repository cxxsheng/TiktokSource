package com.ss.android.download.api.config;

import java.io.InputStream;

/* loaded from: classes35.dex */
public interface IDownloadFileCallback {
    void onDownloadFileError(Throwable th);

    void onDownloadFileResponse(InputStream inputStream);
}
