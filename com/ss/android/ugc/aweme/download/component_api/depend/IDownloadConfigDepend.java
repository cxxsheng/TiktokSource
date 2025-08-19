package com.ss.android.ugc.aweme.download.component_api.depend;

import X.C12JD;
import com.ss.android.socialbase.downloader.depend.IDownloadInterceptor;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IDownloadConfigDepend {
    String getDeviceId();

    IDownloadInterceptor getDownloadInterceptor();

    JSONObject getSettings();

    IDownloadHttpService getTTNetDownloadHttpService();

    C12JD getTTNetHandler();

    String getUserId();

    boolean needAutoRefreshUnSuccessTask();
}
