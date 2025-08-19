package com.ss.android.download.api.config;

import com.ss.android.download.api.model.AppLinkCallbackModel;
import com.ss.android.download.api.model.DownloadEventModel;

/* loaded from: classes35.dex */
public interface DownloadBusinessInterceptor {

    public static final class DefaultImpls {
        public static boolean checkInterceptAdEvent(DownloadBusinessInterceptor downloadBusinessInterceptor, DownloadEventModel downloadEventModel) {
            return false;
        }
    }

    void beforeSendAdEvent(DownloadEventModel downloadEventModel);

    boolean checkInterceptAdEvent(DownloadEventModel downloadEventModel);

    void onBeforeAppLink(AppLinkCallbackModel appLinkCallbackModel);

    void onInitFinish();

    void onSendAdEvent(DownloadEventModel downloadEventModel);
}
