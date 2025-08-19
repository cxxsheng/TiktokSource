package com.ss.android.socialbase.appdownloader.depend;

import com.ss.android.socialbase.downloader.depend.BaseDownloadListenerAdaptor;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class BeforeAppInstallInterceptorAdaptor extends AbsBeforeAppInstallInterceptor {
    public BaseDownloadListenerAdaptor<IBeforeAppInstallInterceptor, AbsBeforeAppInstallInterceptor> mBaseAdapter;

    public static class SingletonInstance {
        public static final BeforeAppInstallInterceptorAdaptor INSTANCE = new BeforeAppInstallInterceptorAdaptor();
    }

    public static BeforeAppInstallInterceptorAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public BeforeAppInstallInterceptorAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public IBeforeAppInstallInterceptor addListener(IBeforeAppInstallInterceptor iBeforeAppInstallInterceptor) {
        if (!(iBeforeAppInstallInterceptor instanceof AbsBeforeAppInstallInterceptor) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IBeforeAppInstallInterceptor, AbsBeforeAppInstallInterceptor>) iBeforeAppInstallInterceptor)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IBeforeAppInstallInterceptor, AbsBeforeAppInstallInterceptor>) iBeforeAppInstallInterceptor);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor
    public void intercept(DownloadInfo downloadInfo, IAppInstallInterceptCallback iAppInstallInterceptCallback) {
        IBeforeAppInstallInterceptor iBeforeAppInstallInterceptor = (IBeforeAppInstallInterceptor) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iBeforeAppInstallInterceptor != null) {
            iBeforeAppInstallInterceptor.intercept(downloadInfo, iAppInstallInterceptCallback);
            return;
        }
        IBeforeAppInstallInterceptor defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.intercept(downloadInfo, iAppInstallInterceptCallback);
        }
    }
}
