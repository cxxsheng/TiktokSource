package com.ss.android.ugc.aweme.sticker.channel.download;

import android.os.Bundle;

/* loaded from: classes5.dex */
public interface DownloadCallback {
    void onFailed(Throwable th, Bundle bundle);

    void onProgress(int i);

    void onSuccess(String str, Bundle bundle);
}
