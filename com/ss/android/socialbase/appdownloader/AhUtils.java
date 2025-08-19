package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import android.content.Intent;
import com.ss.android.socialbase.appdownloader.depend.AppGlobalListenerAdaptor;
import com.ss.android.socialbase.appdownloader.service.AppDownloadServiceManager;
import com.ss.android.socialbase.appdownloader.service.IDownloadAhUtilsService;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AhUtils {

    public interface OnAhAttemptListener {
        void onAhAttemptResult(DownloadInfo downloadInfo, AhAttempt ahAttempt);
    }

    public interface Plan {
    }

    public static int getSavePathRedirectedCode(DownloadSetting downloadSetting) {
        return ((IDownloadAhUtilsService) AppDownloadServiceManager.getService(IDownloadAhUtilsService.class)).getSavePathRedirectedCode(downloadSetting);
    }

    public static boolean isUnknownSourceEnabled(Context context) {
        return ((IDownloadAhUtilsService) AppDownloadServiceManager.getService(IDownloadAhUtilsService.class)).isUnknownSourceEnabled(context);
    }

    public static void setOnAhAttemptListener(OnAhAttemptListener onAhAttemptListener) {
        ((IDownloadAhUtilsService) AppDownloadServiceManager.getService(IDownloadAhUtilsService.class)).setOnAhAttemptListener(AppGlobalListenerAdaptor.addListener(onAhAttemptListener));
    }

    public static AhAttempt checkBrowserInstallConfig(JSONObject jSONObject, DownloadSetting downloadSetting) {
        return ((IDownloadAhUtilsService) AppDownloadServiceManager.getService(IDownloadAhUtilsService.class)).checkBrowserInstallConfig(jSONObject, downloadSetting);
    }

    public static AhAttempt checkJumpFileManagerConfig(JSONObject jSONObject, DownloadSetting downloadSetting) {
        return ((IDownloadAhUtilsService) AppDownloadServiceManager.getService(IDownloadAhUtilsService.class)).checkJumpFileManagerConfig(jSONObject, downloadSetting);
    }

    public static boolean enableJumpUnKnownSource(Context context, JSONObject jSONObject) {
        return ((IDownloadAhUtilsService) AppDownloadServiceManager.getService(IDownloadAhUtilsService.class)).enableJumpUnKnownSource(context, jSONObject);
    }

    public static boolean antiHijack(Context context, DownloadInfo downloadInfo, Intent intent, boolean z) {
        return ((IDownloadAhUtilsService) AppDownloadServiceManager.getService(IDownloadAhUtilsService.class)).antiHijack(context, downloadInfo, intent, z);
    }

    public static boolean tryShowUnknownSource(Context context, Intent intent, JSONObject jSONObject, int i, AhAttempt ahAttempt) {
        return ((IDownloadAhUtilsService) AppDownloadServiceManager.getService(IDownloadAhUtilsService.class)).tryShowUnknownSource(context, intent, jSONObject, i, ahAttempt);
    }
}
