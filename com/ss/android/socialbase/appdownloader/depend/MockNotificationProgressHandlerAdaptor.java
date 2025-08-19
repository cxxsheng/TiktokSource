package com.ss.android.socialbase.appdownloader.depend;

import com.ss.android.socialbase.appdownloader.notification.IMockNotificationProgressHandler;
import com.ss.android.socialbase.downloader.depend.BaseDownloadListenerAdaptor;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;

/* loaded from: classes35.dex */
public class MockNotificationProgressHandlerAdaptor extends AbsMockNotificationProgressHandler {
    public BaseDownloadListenerAdaptor<IMockNotificationProgressHandler, AbsMockNotificationProgressHandler> mBaseAdapter;

    public static class SingletonInstance {
        public static final MockNotificationProgressHandlerAdaptor INSTANCE = new MockNotificationProgressHandlerAdaptor();
    }

    public static MockNotificationProgressHandlerAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public MockNotificationProgressHandlerAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public IMockNotificationProgressHandler addListener(IMockNotificationProgressHandler iMockNotificationProgressHandler) {
        if (!(iMockNotificationProgressHandler instanceof AbsMockNotificationProgressHandler) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IMockNotificationProgressHandler, AbsMockNotificationProgressHandler>) iMockNotificationProgressHandler)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IMockNotificationProgressHandler, AbsMockNotificationProgressHandler>) iMockNotificationProgressHandler);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.notification.IMockNotificationProgressHandler
    public long onNotificationUpdate(int i, long j, long j2) {
        IMockNotificationProgressHandler iMockNotificationProgressHandler = (IMockNotificationProgressHandler) this.mBaseAdapter.getBizListener(Downloader.getInstance(DownloadComponentManager.getAppContext()).getDownloadInfo(i));
        if (iMockNotificationProgressHandler != null) {
            return iMockNotificationProgressHandler.onNotificationUpdate(i, j, j2);
        }
        IMockNotificationProgressHandler defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            return defaultListener.onNotificationUpdate(i, j, j2);
        }
        return 0L;
    }
}
