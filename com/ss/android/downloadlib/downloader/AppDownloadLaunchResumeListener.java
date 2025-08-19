package com.ss.android.downloadlib.downloader;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadLaunchResumeListener;
import com.ss.android.socialbase.downloader.depend.IDownloadCacheSyncStatusListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AppDownloadLaunchResumeListener implements IAppDownloadLaunchResumeListener, IDownloadCacheSyncStatusListener {
    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadLaunchResumeListener
    public void onLaunchResume(List<DownloadInfo> list) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCacheSyncStatusListener
    public void onStart() {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCacheSyncStatusListener
    public void onSuccess() {
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.downloader.AppDownloadLaunchResumeListener.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                DownloadInfo downloadInfo;
                int spIntVal;
                ModelManager.getInstance().init();
                for (NativeDownloadModel nativeDownloadModel : ModelManager.getInstance().getAllNativeModels().values()) {
                    int downloadId = nativeDownloadModel.getDownloadId();
                    if (downloadId != 0) {
                        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadId);
                        if (downloadSettingObtain.optInt("notification_opt_2") == 1 && (downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(downloadId)) != null) {
                            if (ToolUtils.isInstalledApp(nativeDownloadModel) && !ToolUtils.isAppActivatedByPKG(nativeDownloadModel.getPackageName())) {
                                int spIntVal2 = downloadInfo.getSpIntVal("restart_notify_open_app_count");
                                if (spIntVal2 < downloadSettingObtain.optInt("noti_open_restart_times", 1)) {
                                    NotificationPusher.getInstance().notifyOpenApp(nativeDownloadModel);
                                    downloadInfo.setSpValue("restart_notify_open_app_count", String.valueOf(spIntVal2 + 1));
                                }
                            } else if (downloadInfo.getRealStatus() == -2) {
                                int spIntVal3 = downloadInfo.getSpIntVal("restart_notify_continue_count");
                                if (spIntVal3 < downloadSettingObtain.optInt("noti_continue_restart_times", 1)) {
                                    NotificationPusher.getInstance().notifyContinueDownload(nativeDownloadModel);
                                    downloadInfo.setSpValue("restart_notify_continue_count", String.valueOf(spIntVal3 + 1));
                                }
                            } else if (downloadInfo.getRealStatus() == -3 && DownloadUtils.isFileDownloaded(downloadInfo) && !ToolUtils.isInstalledApp(nativeDownloadModel) && (spIntVal = downloadInfo.getSpIntVal("restart_notify_install_count")) < downloadSettingObtain.optInt("noti_install_restart_times", 1)) {
                                NotificationPusher.getInstance().notifyInstallApp(nativeDownloadModel);
                                downloadInfo.setSpValue("restart_notify_install_count", String.valueOf(spIntVal + 1));
                            }
                        }
                    }
                }
            }
        }, 5000L);
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadLaunchResumeListener
    public void onResumeDownload(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        trySendDownloadUnCompleteEvent(downloadInfo, downloadInfo.getRealStatus(), z);
    }

    public void trySendDownloadUnCompleteEvent(DownloadInfo downloadInfo, int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        ModelManager.getInstance().init();
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo == null) {
            return;
        }
        try {
            if (!z) {
                if (nativeModelByInfo.getLastFailedResumeCount() == -1) {
                    return;
                } else {
                    nativeModelByInfo.setLastFailedResumeCount(-1);
                }
            } else {
                nativeModelByInfo.setLastFailedResumeCount(downloadInfo.getFailedResumeCount());
            }
            SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeModelByInfo);
            DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
            int iOptInt = downloadSettingObtain.optInt("failed_resume_max_count", 0);
            double dOptDouble = downloadSettingObtain.optDouble("failed_resume_max_hours", 72.0d);
            double dOptDouble2 = downloadSettingObtain.optDouble("failed_resume_min_hours", 12.0d);
            if (downloadSettingObtain.optInt("failed_resume_need_wifi", 1) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (downloadSettingObtain.optInt("failed_resume_need_wait_wifi", 0) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("download_id", downloadInfo.getId());
            jSONObject.put("name", downloadInfo.getName());
            jSONObject.put("url", downloadInfo.getUrl());
            jSONObject.put("download_time", downloadInfo.getDownloadTime());
            jSONObject.put("download_status", i);
            jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
            jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
            if (downloadInfo.isOnlyWifi()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("only_wifi", i2);
            jSONObject.put("last_download_time", downloadInfo.getLastDownloadTime());
            jSONObject.put("last_uninstalled_resume_time", downloadInfo.getLastFailedResumeTime());
            jSONObject.put("is_pause_reserve_on_wifi", downloadInfo.isPauseReserveOnWifi());
            jSONObject.put("current_timestamp", System.currentTimeMillis());
            jSONObject.put("current_is_wifi", DownloadUtils.isWifi(GlobalInfo.getContext()));
            jSONObject.put("failed_resume_max_count", iOptInt);
            jSONObject.put("failed_resume_max_hours", dOptDouble);
            jSONObject.put("failed_resume_min_hours", dOptDouble2);
            jSONObject.put("failed_resume_need_wifi", z2);
            jSONObject.put("failed_resume_need_wait_wifi", z3);
            if (z) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.put("launch_resumed", i3);
            jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
            AdEventHandler.getInstance().sendEvent("embeded_ad", "download_uncompleted", jSONObject, nativeModelByInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.dow.AppDownloadLaunchResumeListener", "trySendDownloadUnCompleteEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
