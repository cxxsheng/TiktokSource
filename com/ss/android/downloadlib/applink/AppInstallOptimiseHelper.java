package com.ss.android.downloadlib.applink;

import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.guide.install.IAppInstallCallback;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class AppInstallOptimiseHelper {
    public static void invoke(final NativeDownloadModel nativeDownloadModel, final IAppInstallCallback iAppInstallCallback) {
        boolean zIsAppForeground = AppStatusManager.getInstance().isAppForeground();
        if (!zIsAppForeground && Build.VERSION.SDK_INT >= 29) {
            ToolUtils.tryMoveAppToFront();
        }
        boolean zIsAppForeground2 = AppStatusManager.getInstance().isAppForeground();
        if (!zIsAppForeground && zIsAppForeground2 && nativeDownloadModel != null) {
            nativeDownloadModel.setDeeplinkAfterBackApp(true);
        }
        iAppInstallCallback.onInstallApp();
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppInstallOptimiseHelper-->isAppForegroundSecond:::");
        sb.append(zIsAppForeground2);
        tTDownloaderLogger.innerLogD("AppInstallOptimiseHelper", "invoke", StringBuilderCache.release(sb));
        if (!zIsAppForeground2) {
            AppStatusManager.getInstance().registerAppSwitchListener(new AppStatusManager.AppStatusChangeListener() { // from class: com.ss.android.downloadlib.applink.AppInstallOptimiseHelper.1
                @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
                public void onAppBackground() {
                }

                @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
                public void onAppForeground() throws JSONException {
                    TTDownloaderLogger.INSTANCE.innerLogD("AppInstallOptimiseHelper", "invoke", "AppInstallOptimiseHelper-->onAppForeground");
                    AppStatusManager.getInstance().unregisterAppSwitchListener(this);
                    if (!ToolUtils.isInstalledApp(nativeDownloadModel)) {
                        nativeDownloadModel.setInstallAfterBackApp(true);
                        AdEventHandler.getInstance().sendUnityEvent("install_delay_invoke", nativeDownloadModel);
                        iAppInstallCallback.onInstallApp();
                    }
                }
            });
        }
    }
}
