package com.ss.android.socialbase.downloader.depend;

import com.ss.android.socialbase.downloader.downloader.IReserveWifiStatusListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class ReserveWifiStatusListenerAdaptor extends AbsReserveWifiStatusListener {
    public BaseDownloadListenerAdaptor<IReserveWifiStatusListener, AbsReserveWifiStatusListener> mBaseAdapter;

    public static class SingletonInstance {
        public static final ReserveWifiStatusListenerAdaptor INSTANCE = new ReserveWifiStatusListenerAdaptor();
    }

    public static ReserveWifiStatusListenerAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public ReserveWifiStatusListenerAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public IReserveWifiStatusListener addListener(IReserveWifiStatusListener iReserveWifiStatusListener) {
        if (!(iReserveWifiStatusListener instanceof AbsReserveWifiStatusListener) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IReserveWifiStatusListener, AbsReserveWifiStatusListener>) iReserveWifiStatusListener)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<IReserveWifiStatusListener, AbsReserveWifiStatusListener>) iReserveWifiStatusListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IReserveWifiStatusListener
    public void onStatusChanged(DownloadInfo downloadInfo, int i, int i2) {
        IReserveWifiStatusListener iReserveWifiStatusListener = (IReserveWifiStatusListener) this.mBaseAdapter.getBizListener(downloadInfo);
        if (iReserveWifiStatusListener != null) {
            iReserveWifiStatusListener.onStatusChanged(downloadInfo, i, i2);
            return;
        }
        IReserveWifiStatusListener defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.onStatusChanged(downloadInfo, i, i2);
        }
    }
}
