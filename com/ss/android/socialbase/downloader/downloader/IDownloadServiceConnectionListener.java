package com.ss.android.socialbase.downloader.downloader;

import android.os.IBinder;

/* loaded from: classes35.dex */
public interface IDownloadServiceConnectionListener {
    void onServiceConnection(IBinder iBinder);

    void onServiceDisConnection();
}
