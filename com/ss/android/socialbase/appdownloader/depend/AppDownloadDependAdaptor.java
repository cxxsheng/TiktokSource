package com.ss.android.socialbase.appdownloader.depend;

import android.content.Context;
import com.ss.android.socialbase.downloader.depend.BaseDownloadListenerAdaptor;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class AppDownloadDependAdaptor extends AbsAppDownloadDepend {
    public BaseDownloadListenerAdaptor<IAppDownloadDepend, AbsAppDownloadDepend> mBaseAdapter;

    public static class SingletonInstance {
        public static final AppDownloadDependAdaptor INSTANCE = new AppDownloadDependAdaptor();
    }

    public static AppDownloadDependAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public AppDownloadDependAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend, com.ss.android.socialbase.appdownloader.depend.IAppDownloadDepend
    public boolean getAllowNetwork(Context context) {
        return getAllowNetwork(0, context);
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend, com.ss.android.socialbase.appdownloader.depend.IAppDownloadDepend
    public IDownloadAlertDialogBuilder getThemedAlertDlgBuilder(Context context) {
        return getThemedAlertDlgBuilder(0, context);
    }

    public IAppDownloadDepend addListener(IAppDownloadDepend iAppDownloadDepend) {
        if (!(iAppDownloadDepend instanceof AbsAppDownloadDepend) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadDepend, AbsAppDownloadDepend>) iAppDownloadDepend)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadDepend, AbsAppDownloadDepend>) iAppDownloadDepend);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend
    public boolean isForbiddenInstallForInvalidatePackageName(DownloadInfo downloadInfo) {
        AbsAppDownloadDepend absAppDownloadDepend = (AbsAppDownloadDepend) this.mBaseAdapter.getBizListener(downloadInfo);
        if (absAppDownloadDepend != null) {
            return absAppDownloadDepend.isForbiddenInstallForInvalidatePackageName(downloadInfo);
        }
        this.mBaseAdapter.getDefaultListener();
        return false;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend
    public boolean getAllowNetwork(int i, Context context) {
        DownloadInfo downloadInfo;
        if (i != 0) {
            downloadInfo = Downloader.getInstance(DownloadComponentManager.getAppContext()).getDownloadInfo(i);
        } else {
            downloadInfo = null;
        }
        IAppDownloadDepend iAppDownloadDepend = (IAppDownloadDepend) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iAppDownloadDepend != null) {
            return iAppDownloadDepend.getAllowNetwork(context);
        }
        IAppDownloadDepend defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            return defaultListener.getAllowNetwork(context);
        }
        return true;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadDepend
    public IDownloadAlertDialogBuilder getThemedAlertDlgBuilder(int i, Context context) {
        DownloadInfo downloadInfo;
        if (i != 0) {
            downloadInfo = Downloader.getInstance(DownloadComponentManager.getAppContext()).getDownloadInfo(i);
        } else {
            downloadInfo = null;
        }
        IAppDownloadDepend iAppDownloadDepend = (IAppDownloadDepend) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iAppDownloadDepend != null) {
            return iAppDownloadDepend.getThemedAlertDlgBuilder(context);
        }
        IAppDownloadDepend defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener == null) {
            return null;
        }
        return defaultListener.getThemedAlertDlgBuilder(context);
    }
}
