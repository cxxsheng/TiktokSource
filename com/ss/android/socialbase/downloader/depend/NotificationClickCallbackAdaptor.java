package com.ss.android.socialbase.downloader.depend;

import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class NotificationClickCallbackAdaptor extends AbsNotificationClickCallback {
    public BaseDownloadListenerAdaptor<INotificationClickCallback, AbsNotificationClickCallback> mBaseAdapter;

    public static class SingletonInstance {
        public static final NotificationClickCallbackAdaptor INSTANCE = new NotificationClickCallbackAdaptor();
    }

    public static NotificationClickCallbackAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public NotificationClickCallbackAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public INotificationClickCallback addListener(INotificationClickCallback iNotificationClickCallback) {
        if (!(iNotificationClickCallback instanceof AbsNotificationClickCallback) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<INotificationClickCallback, AbsNotificationClickCallback>) iNotificationClickCallback)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<INotificationClickCallback, AbsNotificationClickCallback>) iNotificationClickCallback);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
    public boolean onClickWhenInstalled(DownloadInfo downloadInfo) {
        INotificationClickCallback iNotificationClickCallback = (INotificationClickCallback) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iNotificationClickCallback != null) {
            return iNotificationClickCallback.onClickWhenInstalled(downloadInfo);
        }
        INotificationClickCallback defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            return defaultListener.onClickWhenInstalled(downloadInfo);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
    public boolean onClickWhenSuccess(DownloadInfo downloadInfo) {
        INotificationClickCallback iNotificationClickCallback = (INotificationClickCallback) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iNotificationClickCallback != null) {
            return iNotificationClickCallback.onClickWhenSuccess(downloadInfo);
        }
        INotificationClickCallback defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            return defaultListener.onClickWhenSuccess(downloadInfo);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
    public boolean onClickWhenUnSuccess(DownloadInfo downloadInfo) {
        INotificationClickCallback iNotificationClickCallback = (INotificationClickCallback) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iNotificationClickCallback != null) {
            return iNotificationClickCallback.onClickWhenUnSuccess(downloadInfo);
        }
        INotificationClickCallback defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            return defaultListener.onClickWhenUnSuccess(downloadInfo);
        }
        return false;
    }
}
