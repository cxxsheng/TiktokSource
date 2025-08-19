package com.ss.android.downloadlib.applink;

import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes35.dex */
public class AppLinkMonitor implements AppStatusManager.AppStatusChangeListener {
    public long lastForegroundStamp;

    public static class SingleTonHolder {
        public static AppLinkMonitor INSTANCE = new AppLinkMonitor();
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public void onAppBackground() {
    }

    public static AppLinkMonitor getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public void onAppForeground() {
        this.lastForegroundStamp = System.currentTimeMillis();
    }

    public AppLinkMonitor() {
        AppStatusManager.getInstance().registerAppSwitchListener(this);
    }

    public void checkAppLinkResult(AppLinkEventCallback appLinkEventCallback) {
        checkAppLinkResult(appLinkEventCallback, 5000L);
    }

    public void checkMarketOrInstaller(AppLinkEventCallback appLinkEventCallback) {
        int iOptInt;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (appLinkEventCallback == null) {
            return;
        }
        int i = 1200;
        if (iAdSDKSettingsProvider != null) {
            iOptInt = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("check_an_result_delay", 1200);
            if (iOptInt > 0) {
            }
            checkAppLinkResult(appLinkEventCallback, i);
        }
        iOptInt = 1200;
        i = iOptInt;
        checkAppLinkResult(appLinkEventCallback, i);
    }

    public void checkAppLinkResult(final AppLinkEventCallback appLinkEventCallback, final long j) {
        if (appLinkEventCallback == null) {
            return;
        }
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.applink.AppLinkMonitor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!AppStatusManager.getInstance().isAppFocus()) {
                    appLinkEventCallback.onResult(true);
                } else if (System.currentTimeMillis() - AppLinkMonitor.this.lastForegroundStamp <= j) {
                    appLinkEventCallback.onResult(true);
                } else {
                    appLinkEventCallback.onResult(false);
                }
            }
        }, j);
    }
}
