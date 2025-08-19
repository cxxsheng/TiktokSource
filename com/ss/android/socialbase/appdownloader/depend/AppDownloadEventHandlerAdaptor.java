package com.ss.android.socialbase.appdownloader.depend;

import android.content.Context;
import com.ss.android.socialbase.downloader.depend.BaseDownloadListenerAdaptor;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class AppDownloadEventHandlerAdaptor extends AbsAppDownloadEventHandler {
    public BaseDownloadListenerAdaptor<IAppDownloadEventHandler, AbsAppDownloadEventHandler> mBaseAdapter;

    public static class SingletonInstance {
        public static final AppDownloadEventHandlerAdaptor INSTANCE = new AppDownloadEventHandlerAdaptor();
    }

    public static AppDownloadEventHandlerAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public boolean isForbidInvalidatePackageInstall() {
        return isForbidInvalidatePackageInstall(null);
    }

    public AppDownloadEventHandlerAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public IAppDownloadEventHandler addListener(IAppDownloadEventHandler iAppDownloadEventHandler) {
        if (!(iAppDownloadEventHandler instanceof AbsAppDownloadEventHandler) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadEventHandler, AbsAppDownloadEventHandler>) iAppDownloadEventHandler)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadEventHandler, AbsAppDownloadEventHandler>) iAppDownloadEventHandler);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public void handleDownloadCancel(DownloadInfo downloadInfo) {
        IAppDownloadEventHandler iAppDownloadEventHandler = (IAppDownloadEventHandler) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iAppDownloadEventHandler != null) {
            iAppDownloadEventHandler.handleDownloadCancel(downloadInfo);
            return;
        }
        IAppDownloadEventHandler defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.handleDownloadCancel(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler
    public boolean isForbidInvalidatePackageInstall(DownloadInfo downloadInfo) {
        IAppDownloadEventHandler iAppDownloadEventHandler = (IAppDownloadEventHandler) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iAppDownloadEventHandler != null) {
            return iAppDownloadEventHandler.isForbidInvalidatePackageInstall();
        }
        IAppDownloadEventHandler defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            return defaultListener.isForbidInvalidatePackageInstall();
        }
        return false;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public void handleAppInstalled(Context context, String str) {
        handleAppInstalled(null, context, str);
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public boolean installIntercept(int i, boolean z) {
        IAppDownloadEventHandler iAppDownloadEventHandler = (IAppDownloadEventHandler) this.mBaseAdapter.getBizListener(Downloader.getInstance(DownloadComponentManager.getAppContext()).getDownloadInfo(i));
        if (iAppDownloadEventHandler != null) {
            return iAppDownloadEventHandler.installIntercept(i, z);
        }
        IAppDownloadEventHandler defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            return defaultListener.installIntercept(i, z);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler
    public void handleAppInstalled(DownloadInfo downloadInfo, Context context, String str) {
        IAppDownloadEventHandler iAppDownloadEventHandler = (IAppDownloadEventHandler) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iAppDownloadEventHandler != null) {
            iAppDownloadEventHandler.handleAppInstalled(context, str);
            return;
        }
        IAppDownloadEventHandler defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.handleAppInstalled(context, str);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public void handleAppInstallError(int i, int i2, String str, String str2, String str3) {
        IAppDownloadEventHandler iAppDownloadEventHandler = (IAppDownloadEventHandler) this.mBaseAdapter.getBizListener(Downloader.getInstance(DownloadComponentManager.getAppContext()).getDownloadInfo(i));
        if (iAppDownloadEventHandler != null) {
            iAppDownloadEventHandler.handleAppInstallError(i, i2, str, str2, str3);
            return;
        }
        IAppDownloadEventHandler defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.handleAppInstallError(i, i2, str, str2, str3);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public void handleDownloadEvent(int i, int i2, String str, int i3, long j) {
        IAppDownloadEventHandler iAppDownloadEventHandler = (IAppDownloadEventHandler) this.mBaseAdapter.getBizListener(Downloader.getInstance(DownloadComponentManager.getAppContext()).getDownloadInfo(i));
        if (iAppDownloadEventHandler != null) {
            iAppDownloadEventHandler.handleDownloadEvent(i, i2, str, i3, j);
            return;
        }
        IAppDownloadEventHandler defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.handleDownloadEvent(i, i2, str, i3, j);
        }
    }
}
