package com.ss.android.socialbase.appdownloader.depend;

import com.ss.android.socialbase.appdownloader.AhAttempt;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.downloader.depend.BaseDownloadListenerAdaptor;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class OnAhAttemptListenerAdaptor extends AbsOnAhAttemptListener {
    public BaseDownloadListenerAdaptor<AhUtils.OnAhAttemptListener, AbsOnAhAttemptListener> mBaseAdapter;

    public static class SingletonInstance {
        public static final OnAhAttemptListenerAdaptor INSTANCE = new OnAhAttemptListenerAdaptor();
    }

    public static OnAhAttemptListenerAdaptor getInstance() {
        return SingletonInstance.INSTANCE;
    }

    public OnAhAttemptListenerAdaptor() {
        this.mBaseAdapter = new BaseDownloadListenerAdaptor<>();
    }

    public AhUtils.OnAhAttemptListener addListener(AhUtils.OnAhAttemptListener onAhAttemptListener) {
        if (!(onAhAttemptListener instanceof AbsOnAhAttemptListener) || !this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<AhUtils.OnAhAttemptListener, AbsOnAhAttemptListener>) onAhAttemptListener)) {
            this.mBaseAdapter.addListener((BaseDownloadListenerAdaptor<AhUtils.OnAhAttemptListener, AbsOnAhAttemptListener>) onAhAttemptListener);
        }
        return this;
    }

    @Override // com.ss.android.socialbase.appdownloader.AhUtils.OnAhAttemptListener
    public void onAhAttemptResult(DownloadInfo downloadInfo, AhAttempt ahAttempt) {
        AhUtils.OnAhAttemptListener onAhAttemptListener = (AhUtils.OnAhAttemptListener) this.mBaseAdapter.getBizListener(downloadInfo);
        if (onAhAttemptListener != null) {
            onAhAttemptListener.onAhAttemptResult(downloadInfo, ahAttempt);
            return;
        }
        AhUtils.OnAhAttemptListener defaultListener = this.mBaseAdapter.getDefaultListener();
        if (defaultListener != null) {
            defaultListener.onAhAttemptResult(downloadInfo, ahAttempt);
        }
    }
}
