package com.ss.android.socialbase.downloader.depend;

import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class OpenInstallerListenerAdaptor extends AbsOpenInstallerListener {
    public BaseDownloadListenerAdaptor<IOpenInstallerListener, AbsOpenInstallerListener> mBaseAdapter;

    public static class SingletonInstance {
        public static final OpenInstallerListenerAdaptor INSTANCE = new OpenInstallerListenerAdaptor();
    }

    public static OpenInstallerListenerAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public OpenInstallerListenerAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public IOpenInstallerListener addListener(IOpenInstallerListener iOpenInstallerListener) {
        if (!(iOpenInstallerListener instanceof AbsOpenInstallerListener) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IOpenInstallerListener, AbsOpenInstallerListener>) iOpenInstallerListener)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IOpenInstallerListener, AbsOpenInstallerListener>) iOpenInstallerListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IOpenInstallerListener
    public void onOpenInstaller(DownloadInfo downloadInfo, String str) {
        IOpenInstallerListener iOpenInstallerListener = (IOpenInstallerListener) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iOpenInstallerListener != null) {
            iOpenInstallerListener.onOpenInstaller(downloadInfo, str);
            return;
        }
        IOpenInstallerListener defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.onOpenInstaller(downloadInfo, str);
        }
    }
}
