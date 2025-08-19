package com.ss.android.downloadlib.addownload.pause;

import android.content.Context;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public interface IPauseInterceptor {
    boolean interceptor(NativeDownloadModel nativeDownloadModel, int i, IPauseCallback iPauseCallback, boolean z, Context context, DownloadInfo downloadInfo);
}
