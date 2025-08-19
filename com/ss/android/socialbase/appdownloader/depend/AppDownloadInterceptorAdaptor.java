package com.ss.android.socialbase.appdownloader.depend;

import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.downloader.depend.BaseDownloadListenerAdaptor;

/* loaded from: classes35.dex */
public class AppDownloadInterceptorAdaptor extends AbsAppDownloadInterceptor {
    public BaseDownloadListenerAdaptor<IAppDownloadInterceptor, AbsAppDownloadInterceptor> mBaseAdapter;

    public static class SingletonInstance {
        public static final AppDownloadInterceptorAdaptor INSTANCE = new AppDownloadInterceptorAdaptor();
    }

    public static AppDownloadInterceptorAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public AppDownloadInterceptorAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public IAppDownloadInterceptor addListener(IAppDownloadInterceptor iAppDownloadInterceptor) {
        if (!(iAppDownloadInterceptor instanceof AbsAppDownloadInterceptor) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadInterceptor, AbsAppDownloadInterceptor>) iAppDownloadInterceptor)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadInterceptor, AbsAppDownloadInterceptor>) iAppDownloadInterceptor);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor
    public boolean intercept(AppTaskBuilder appTaskBuilder) {
        IAppDownloadInterceptor iAppDownloadInterceptor = (IAppDownloadInterceptor) this.mBaseAdapter.getBizListener(appTaskBuilder.getMonitorScene());
        if (iAppDownloadInterceptor != null) {
            return iAppDownloadInterceptor.intercept(appTaskBuilder);
        }
        IAppDownloadInterceptor defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            return defaultListener.intercept(appTaskBuilder);
        }
        return false;
    }
}
