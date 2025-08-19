package com.ss.android.ugc.aweme.services.external.ui;

/* loaded from: classes5.dex */
public interface VEFileDownloadListener {
    void onConnected(String str);

    void onError(String str, int i, int i2, String str2);

    void onFinished(String str);

    void onOpenResult(String str, boolean z);

    void onProgress(String str, float f);
}
