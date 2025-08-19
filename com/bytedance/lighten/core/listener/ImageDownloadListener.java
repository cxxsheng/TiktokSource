package com.bytedance.lighten.core.listener;

import java.io.File;

/* loaded from: classes32.dex */
public interface ImageDownloadListener {
    void onCanceled();

    void onCompleted(File file);

    void onFailed(Throwable th);

    void onProgress(float f);
}
