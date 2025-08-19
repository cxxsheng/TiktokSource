package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;

/* loaded from: classes35.dex */
public class DownloadNotificationManagerImpl {
    public static volatile DownloadNotificationManagerImpl instance;
    public final long PROGRESS_NOTIFY_DURATION = 1000;
    public final SparseArray<Long> PROGRESS_NOTIFY_LAST_TIME_INFO = new SparseArray<>();
    public final SparseArray<AbsNotificationItem> notificationItemArray = new SparseArray<>();

    public static boolean isCompleteVisibility(int i) {
        return i == 1 || i == 3;
    }

    public SparseArray<AbsNotificationItem> getAllNotificationItems() {
        SparseArray<AbsNotificationItem> sparseArray;
        synchronized (this.notificationItemArray) {
            sparseArray = this.notificationItemArray;
        }
        return sparseArray;
    }

    public static DownloadNotificationManagerImpl getInstance() {
        if (instance == null) {
            synchronized (DownloadNotificationManagerImpl.class) {
                if (instance == null) {
                    instance = new DownloadNotificationManagerImpl();
                }
            }
        }
        return instance;
    }

    public void clearNotification() {
        SparseArray<AbsNotificationItem> sparseArrayClone;
        synchronized (this.notificationItemArray) {
            sparseArrayClone = this.notificationItemArray.clone();
            this.notificationItemArray.clear();
        }
        for (int i = 0; i < sparseArrayClone.size(); i++) {
            sparseArrayClone.get(sparseArrayClone.keyAt(i)).cancel();
        }
    }

    public void cancelCompleteNotification(DownloadInfo downloadInfo) {
        if (isCompleteAndVisible(downloadInfo)) {
            cancelNotification(downloadInfo.getId());
        }
    }

    public void cancelNotification(int i) {
        removeNotification(i);
        if (i != 0) {
            DownloadNotificationManager.getInstance().cancel(i);
        }
    }

    public static boolean isCompleteAndVisible(DownloadInfo downloadInfo) {
        if (downloadInfo.isDownloadOverStatus() && isCompleteVisibility(downloadInfo.getNotificationVisibility())) {
            return true;
        }
        return false;
    }

    public void addNotification(AbsNotificationItem absNotificationItem) {
        if (absNotificationItem == null) {
            return;
        }
        synchronized (this.notificationItemArray) {
            this.notificationItemArray.put(absNotificationItem.getId(), absNotificationItem);
        }
    }

    public AbsNotificationItem getNotificationItem(int i) {
        AbsNotificationItem absNotificationItem;
        if (i == 0) {
            return null;
        }
        synchronized (this.notificationItemArray) {
            absNotificationItem = this.notificationItemArray.get(i);
        }
        return absNotificationItem;
    }

    public void hideNotification(int i) {
        DownloadInfo downloadInfo = Downloader.getInstance(DownloadComponentManager.getAppContext()).getDownloadInfo(i);
        if (downloadInfo == null) {
            return;
        }
        updateNotificationState(downloadInfo);
        cancelCompleteNotification(downloadInfo);
    }

    public AbsNotificationItem removeNotification(int i) {
        AbsNotificationItem absNotificationItem;
        if (i == 0) {
            return null;
        }
        synchronized (this.notificationItemArray) {
            absNotificationItem = this.notificationItemArray.get(i);
            if (absNotificationItem != null) {
                this.notificationItemArray.remove(i);
            }
        }
        return absNotificationItem;
    }

    public void updateNotificationState(DownloadInfo downloadInfo) {
        if (downloadInfo.isDownloadOverStatus()) {
            downloadInfo.setNotificationVisibility(3);
            Downloader.getInstance(DownloadComponentManager.getAppContext()).updateDownloadInfo(downloadInfo);
        }
    }

    public void cancel(int i) {
        Context appContext = DownloadComponentManager.getAppContext();
        if (appContext != null && i != 0) {
            Intent intent = new Intent(appContext, (Class<?>) DownloadNotificationService.class);
            try {
                intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL");
                intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
                if (DownloadSetting.obtainGlobal().optInt("enable_target_34") > 0) {
                    DownloadNotificationServiceImpl.getInstance().handleIntent(intent);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(appContext, intent);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.no.DownloadNotificationManagerImpl", "can1", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error:");
                sb.append(th);
                Logger.taskError("DownloadNotificationManagerImpl", i, "cancel", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                if (DownloadSetting.obtainGlobal().optBugFix("fix_background_notification")) {
                    DownloadNotificationServiceImpl.getInstance().handleIntent(intent);
                }
            }
        }
    }

    public void notifyByService(int i, int i2, Notification notification) {
        Context appContext = DownloadComponentManager.getAppContext();
        if (appContext != null && i != 0 && notification != null) {
            if (i2 == 4) {
                synchronized (this.PROGRESS_NOTIFY_LAST_TIME_INFO) {
                    Long l = this.PROGRESS_NOTIFY_LAST_TIME_INFO.get(i);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (l != null && Math.abs(jCurrentTimeMillis - l.longValue()) < 1000) {
                        return;
                    } else {
                        this.PROGRESS_NOTIFY_LAST_TIME_INFO.put(i, Long.valueOf(jCurrentTimeMillis));
                    }
                }
            }
            Intent intent = new Intent(appContext, (Class<?>) DownloadNotificationService.class);
            try {
                intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY");
                intent.putExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", i2);
                intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
                intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA", notification);
                if (DownloadSetting.obtainGlobal().optInt("enable_target_34") > 0) {
                    DownloadNotificationServiceImpl.getInstance().handleIntent(intent);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(appContext, intent);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.no.DownloadNotificationManagerImpl", "notifyByService", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error:");
                sb.append(th);
                Logger.taskError("DownloadNotificationManagerImpl", i, "notifyByService", StringBuilderCache.release(sb));
                if (DownloadSetting.obtainGlobal().optBugFix("fix_background_notification")) {
                    DownloadNotificationServiceImpl.getInstance().handleIntent(intent);
                }
            }
        }
    }
}
