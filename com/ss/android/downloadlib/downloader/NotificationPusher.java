package com.ss.android.downloadlib.downloader;

import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.EventAppendUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.notification.AppNotificationItem;
import com.ss.android.socialbase.appdownloader.notification.NotificationIconCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class NotificationPusher {

    public interface ERROR_CODE {
    }

    public interface NOTIFY_TYPE {
    }

    public static class SingleTonHolder {
        public static NotificationPusher INSTANCE = new NotificationPusher();
    }

    public NotificationPusher() {
    }

    public static NotificationPusher getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public void notifyContinueDownload(NativeDownloadModel nativeDownloadModel) {
        innerNotifyContinueDownload(nativeDownloadModel, 5L);
    }

    public void notifyInstallApp(NativeDownloadModel nativeDownloadModel) {
        innerNotifyInstallApp(nativeDownloadModel, 5L);
    }

    public void notifyOpenApp(NativeDownloadModel nativeDownloadModel) {
        innerNotifyOpenApp(nativeDownloadModel, 5L);
    }

    public void delayNotifyContinueDownload(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel == null) {
            return;
        }
        innerNotifyContinueDownload(nativeDownloadModel, DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("noti_continue_delay_secs", 5));
    }

    public void delayNotifyInstallApp(NativeDownloadModel nativeDownloadModel) {
        innerNotifyInstallApp(nativeDownloadModel, DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("noti_install_delay_secs", 5));
    }

    public void delayNotifyOpenApp(NativeDownloadModel nativeDownloadModel) {
        innerNotifyOpenApp(nativeDownloadModel, DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("noti_open_delay_secs", 5));
    }

    public void makeSureIcon(int i) {
        DownloadInfo downloadInfo;
        if (NotificationIconCache.inst().getAppIconByInfoId(i) == null && (downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i)) != null) {
            NotificationIconCache.inst().parseAndCacheIcon(i, downloadInfo.getIconUrl());
        }
    }

    private void innerNotifyContinueDownload(final NativeDownloadModel nativeDownloadModel, long j) {
        final int downloadId = nativeDownloadModel.getDownloadId();
        if (DownloadSetting.obtain(downloadId).optInt("notification_opt_2") != 1) {
            return;
        }
        makeSureIcon(downloadId);
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.downloader.NotificationPusher.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(downloadId);
                JSONObject jSONObject = new JSONObject();
                ToolUtils.safePut(jSONObject, "ttdownloader_type", 1);
                EventAppendUtils.appendInfoJson(downloadInfo, jSONObject);
                if (downloadInfo != null && -2 == downloadInfo.getRealStatus() && !downloadInfo.isPauseReserveOnWifi()) {
                    NotificationPusher.this.addNotification(downloadId, nativeDownloadModel, jSONObject);
                } else {
                    ToolUtils.safePut(jSONObject, "error_code", 1001);
                }
                AdEventHandler.getInstance().sendEvent("download_notification_try_show", jSONObject, nativeDownloadModel);
            }
        }, j * 1000);
    }

    private void innerNotifyInstallApp(final NativeDownloadModel nativeDownloadModel, long j) {
        final int downloadId = nativeDownloadModel.getDownloadId();
        if (DownloadSetting.obtain(downloadId).optInt("notification_opt_2") != 1) {
            return;
        }
        makeSureIcon(downloadId);
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.downloader.NotificationPusher.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(downloadId);
                JSONObject jSONObject = new JSONObject();
                ToolUtils.safePut(jSONObject, "ttdownloader_type", 2);
                EventAppendUtils.appendInfoJson(downloadInfo, jSONObject);
                if (ToolUtils.isInstalledApp(nativeDownloadModel)) {
                    ToolUtils.safePut(jSONObject, "error_code", 1002);
                } else {
                    NotificationPusher.this.addNotification(downloadId, nativeDownloadModel, jSONObject);
                }
                AdEventHandler.getInstance().sendEvent("download_notification_try_show", jSONObject, nativeDownloadModel);
            }
        }, j * 1000);
    }

    public void innerNotifyOpenApp(final NativeDownloadModel nativeDownloadModel, long j) {
        final int downloadId = nativeDownloadModel.getDownloadId();
        if (DownloadSetting.obtain(downloadId).optInt("notification_opt_2") != 1) {
            return;
        }
        makeSureIcon(downloadId);
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.downloader.NotificationPusher.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(downloadId);
                JSONObject jSONObject = new JSONObject();
                ToolUtils.safePut(jSONObject, "ttdownloader_type", 3);
                EventAppendUtils.appendInfoJson(downloadInfo, jSONObject);
                if (ToolUtils.isAppActivatedByPKG(nativeDownloadModel.getPackageName())) {
                    ToolUtils.safePut(jSONObject, "error_code", 1003);
                } else {
                    NotificationPusher.this.addNotification(downloadId, nativeDownloadModel, jSONObject);
                }
                AdEventHandler.getInstance().sendEvent("download_notification_try_show", jSONObject, nativeDownloadModel);
            }
        }, j * 1000);
    }

    public void addNotification(int i, NativeDownloadModel nativeDownloadModel, JSONObject jSONObject) throws JSONException {
        if (!NotificationPermissionHelperKt.isNotificationEnabled()) {
            ToolUtils.safePut(jSONObject, "error_code", 1004);
            return;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i);
        if (downloadInfo == null) {
            ToolUtils.safePut(jSONObject, "error_code", 1005);
            return;
        }
        if (DownloadNotificationManager.getInstance().getNotificationItem(i) != null) {
            DownloadNotificationManager.getInstance().cancelNotification(i);
        }
        AppNotificationItem appNotificationItem = new AppNotificationItem(GlobalInfo.getContext(), i, downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
        appNotificationItem.setCurBytes(downloadInfo.getCurBytes());
        appNotificationItem.setTotalBytes(downloadInfo.getTotalBytes());
        appNotificationItem.refreshStatus(downloadInfo.getStatus(), null, false, false);
        DownloadNotificationManager.getInstance().addNotification(appNotificationItem);
        appNotificationItem.updateNotification(null, false);
        AdEventHandler.getInstance().sendEvent("download_notification_show", jSONObject, nativeDownloadModel);
    }
}
