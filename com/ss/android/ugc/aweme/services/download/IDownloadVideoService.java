package com.ss.android.ugc.aweme.services.download;

import android.app.ProgressDialog;
import android.content.Context;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.util.Map;

/* loaded from: classes5.dex */
public interface IDownloadVideoService {
    void cancelDownload(String str);

    void downloadLoadingResources();

    LegoTask getJSEventSubscriberTask();

    String getLocalPath(String str);

    boolean isFileReady(String str);

    void processJSEvent(String str, Map<String, ? extends Object> map);

    boolean registerFileReadyListener(String str, DownloadVideoListener downloadVideoListener);

    ProgressDialog showLoading(Context context, OnCancelListener onCancelListener);

    long showLoadingTimeOut();

    void startDownload(String str, String str2, DownloadVideoListener downloadVideoListener, DownloadMonitorData downloadMonitorData, DownloadCustomConfig downloadCustomConfig);

    boolean unRegisterFileReadyListener(String str, DownloadVideoListener downloadVideoListener);

    public static final class DefaultImpls {
        public static /* synthetic */ void startDownload$default(IDownloadVideoService iDownloadVideoService, String str, String str2, DownloadVideoListener downloadVideoListener, DownloadMonitorData downloadMonitorData, DownloadCustomConfig downloadCustomConfig, int i, Object obj) {
            if (obj == null) {
                if ((i & 16) != 0) {
                    downloadCustomConfig = null;
                }
                iDownloadVideoService.startDownload(str, str2, downloadVideoListener, downloadMonitorData, downloadCustomConfig);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startDownload");
        }
    }
}
