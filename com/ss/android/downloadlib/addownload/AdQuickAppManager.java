package com.ss.android.downloadlib.addownload;

import android.text.TextUtils;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.applink.AppLinkEventCallback;
import com.ss.android.downloadlib.applink.AppLinkMonitor;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdQuickAppManager {
    public static String TAG = "AdQuickAppManager";
    public static volatile AdQuickAppManager sInstance;
    public ConcurrentHashMap<Long, Runnable> mQuickAppRunnableMap = new ConcurrentHashMap<>();

    public static AdQuickAppManager getsInstance() {
        if (sInstance == null) {
            synchronized (AdQuickAppManager.class) {
                if (sInstance == null) {
                    sInstance = new AdQuickAppManager();
                }
            }
        }
        return sInstance;
    }

    public long getQuickAppCheckTime() {
        JSONObject tTDownloaderAdSettings;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null) {
            tTDownloaderAdSettings = iAdSDKSettingsProvider.getTTDownloaderAdSettings();
        } else {
            tTDownloaderAdSettings = null;
        }
        if (tTDownloaderAdSettings == null) {
            return 1200L;
        }
        return tTDownloaderAdSettings.optLong("quick_app_check_internal", 1200L);
    }

    public static boolean isDownloadTaskClean(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.getStatus() != 0 && downloadInfo.getStatus() != -4) {
            return false;
        }
        return true;
    }

    public void unBindQuickApp(long j) {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "unBindQuickApp", "unBindQuickApp start");
        ConcurrentHashMap<Long, Runnable> concurrentHashMap = this.mQuickAppRunnableMap;
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(Long.valueOf(j));
        }
    }

    public void check(final Function1<Integer, Void> function1, final int i, final DownloadModel downloadModel) {
        AppLinkMonitor.getInstance().checkAppLinkResult(new AppLinkEventCallback() { // from class: com.ss.android.downloadlib.addownload.AdQuickAppManager.1
            @Override // com.ss.android.downloadlib.applink.AppLinkEventCallback
            public void onResult(boolean z) throws JSONException {
                AdQuickAppManager.this.checkResult(function1, z, i, downloadModel);
            }
        }, getQuickAppCheckTime());
    }

    private void sendQuickAppEvent(long j, boolean z, int i) throws JSONException {
        IAdDownloadActionProvider iAdDownloadActionProvider;
        AdEventHandler.getInstance().sendQuickAppEvent(j, z, i);
        if (z && (iAdDownloadActionProvider = (IAdDownloadActionProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadActionProvider.class)) != null) {
            iAdDownloadActionProvider.onOpenApp(null, null, null, null, null, String.valueOf(3));
        }
    }

    public void bindQuickApp(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, Runnable runnable) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        tTDownloaderLogger.innerLogD(TAG, "bindQuickApp", "bindQuickApp start");
        if (downloadModel != null && downloadModel.getQuickAppModel() != null && !TextUtils.isEmpty(downloadModel.getQuickAppModel().getQuickOpenUrl())) {
            OpenAppUtils.tryOpenByQuickAppUrl(GlobalInfo.getContext(), downloadModel.getQuickAppModel().getQuickOpenUrl());
            tTDownloaderLogger.innerLogD(TAG, "bindQuickApp", "bindQuickApp next");
            this.mQuickAppRunnableMap.put(Long.valueOf(downloadModel.getId()), runnable);
            ModelManager.getInstance().addDownloadModel(downloadModel, 0);
            ModelManager.getInstance().addDownloadEventConfig(downloadModel.getId(), downloadEventConfig);
            ModelManager.getInstance().addDownloadController(downloadModel.getId(), new AdDownloadController.Builder().build());
            check(null, 7, downloadModel);
        }
    }

    public void checkResult(Function1<Integer, Void> function1, boolean z, int i, DownloadModel downloadModel) throws JSONException {
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setFunnelType(3);
        }
        long id = downloadModel.getId();
        if (i != 4) {
            if (i != 5) {
                if (i == 7) {
                    Runnable runnableRemove = this.mQuickAppRunnableMap.remove(Long.valueOf(id));
                    if (z) {
                        AdEventHandler.getInstance().sendClickEvent(id, 1);
                        sendQuickAppEvent(id, true, 1);
                        return;
                    } else {
                        if (runnableRemove != null) {
                            DownloadDispatcher.getInstance().getMainHandler().post(runnableRemove);
                        }
                        sendQuickAppEvent(id, false, 1);
                        return;
                    }
                }
                return;
            }
            if (!z) {
                sendQuickAppEvent(id, false, 1);
                if (function1 == null) {
                    return;
                }
                function1.invoke(5);
                return;
            }
            sendQuickAppEvent(id, true, 1);
            return;
        }
        if (!z) {
            sendQuickAppEvent(id, false, 2);
            if (function1 == null) {
                return;
            }
            function1.invoke(4);
            return;
        }
        sendQuickAppEvent(id, true, 2);
    }
}
