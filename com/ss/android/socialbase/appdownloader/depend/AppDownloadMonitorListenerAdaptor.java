package com.ss.android.socialbase.appdownloader.depend;

import com.ss.android.socialbase.downloader.depend.BaseDownloadListenerAdaptor;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class AppDownloadMonitorListenerAdaptor extends AbsAppDownloadMonitorListener {
    public BaseDownloadListenerAdaptor<IAppDownloadMonitorListener, AbsAppDownloadMonitorListener> mBaseAdapter;

    public static class SingletonInstance {
        public static final AppDownloadMonitorListenerAdaptor INSTANCE = new AppDownloadMonitorListenerAdaptor();
    }

    public static AppDownloadMonitorListenerAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public AppDownloadMonitorListenerAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public IAppDownloadMonitorListener addListener(IAppDownloadMonitorListener iAppDownloadMonitorListener) {
        if (!(iAppDownloadMonitorListener instanceof AbsAppDownloadMonitorListener) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadMonitorListener, AbsAppDownloadMonitorListener>) iAppDownloadMonitorListener)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IAppDownloadMonitorListener, AbsAppDownloadMonitorListener>) iAppDownloadMonitorListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener
    public void onAppDownloadMonitorSend(DownloadInfo downloadInfo, BaseException baseException, int i) {
        IAppDownloadMonitorListener iAppDownloadMonitorListener = (IAppDownloadMonitorListener) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iAppDownloadMonitorListener != null) {
            iAppDownloadMonitorListener.onAppDownloadMonitorSend(downloadInfo, baseException, i);
            return;
        }
        IAppDownloadMonitorListener defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.onAppDownloadMonitorSend(downloadInfo, baseException, i);
        }
    }
}
