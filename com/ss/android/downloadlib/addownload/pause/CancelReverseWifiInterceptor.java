package com.ss.android.downloadlib.addownload.pause;

import android.content.Context;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.ReverseWifiHelper;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class CancelReverseWifiInterceptor implements IPauseInterceptor {
    @Override // com.ss.android.downloadlib.addownload.pause.IPauseInterceptor
    public boolean interceptor(NativeDownloadModel nativeDownloadModel, int i, IPauseCallback iPauseCallback, boolean z, Context context, DownloadInfo downloadInfo) {
        if (nativeDownloadModel == null) {
            return false;
        }
        return ReverseWifiHelper.tryReverseWifi(nativeDownloadModel, downloadInfo, i, iPauseCallback, true, z, context);
    }
}
