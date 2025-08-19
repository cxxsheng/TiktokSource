package com.ss.android.socialbase.downloader.depend;

import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class DownloadInterceptorAdaptor extends AbsDownloadInterceptor {
    public BaseDownloadListenerAdaptor<IDownloadInterceptor, AbsDownloadInterceptor> mBaseAdapter;

    public static class SingletonInstance {
        public static final DownloadInterceptorAdaptor INSTANCE = new DownloadInterceptorAdaptor();
    }

    public static DownloadInterceptorAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public DownloadInterceptorAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadInterceptor, com.ss.android.socialbase.downloader.depend.IDownloadInterceptor
    public boolean intercepte() {
        IDownloadInterceptor defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            return defaultListener.intercepte();
        }
        return false;
    }

    public IDownloadInterceptor addListener(IDownloadInterceptor iDownloadInterceptor) {
        if (!(iDownloadInterceptor instanceof AbsDownloadInterceptor) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IDownloadInterceptor, AbsDownloadInterceptor>) iDownloadInterceptor)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IDownloadInterceptor, AbsDownloadInterceptor>) iDownloadInterceptor);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadInterceptor
    public boolean intercept(DownloadInfo downloadInfo) {
        AbsDownloadInterceptor absDownloadInterceptor = (AbsDownloadInterceptor) this.mBaseAdapter.getBizListener(downloadInfo);
        if (absDownloadInterceptor != null) {
            return absDownloadInterceptor.intercept(downloadInfo);
        }
        IDownloadInterceptor defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null && (defaultListener instanceof AbsDownloadInterceptor)) {
            return ((AbsDownloadInterceptor) defaultListener).intercept(downloadInfo);
        }
        return false;
    }
}
