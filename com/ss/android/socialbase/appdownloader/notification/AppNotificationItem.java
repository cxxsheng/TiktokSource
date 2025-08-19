package com.ss.android.socialbase.appdownloader.notification;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppResourceUtils;
import com.ss.android.socialbase.appdownloader.ResourceUtils;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.AbsNotificationItem;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;

/* loaded from: classes35.dex */
public class AppNotificationItem extends AbsNotificationItem {
    public String extra;
    public final Context mContext;
    public IMockNotificationProgressHandler mockNotificationProgressHandler;
    public final Resources res;
    public String targetFileName;
    public String targetSavePath;

    private RemoteViews createRemoteViews() {
        RemoteViews remoteViews = new RemoteViews(this.mContext.getPackageName(), AppResourceUtils.getNotificationLayout());
        try {
            if (AppDownloadUtils.isMaterialNotification(this.mContext)) {
                remoteViews.setInt(AppResourceUtils.getNotificationRootId(), "setBackgroundColor", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.mContext.getResources(), AppResourceUtils.getNotificationColorId()));
                return remoteViews;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.no.AppNotificationItem", "createRemoteViews", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return remoteViews;
    }

    private NotificationCompat.Builder getNotificationBuilder() {
        String notificationChannelId = AppDownloader.getInstance().getNotificationChannelId();
        if (Build.VERSION.SDK_INT < 26) {
            return new NotificationCompat.Builder(this.mContext);
        }
        if (TextUtils.isEmpty(notificationChannelId)) {
            notificationChannelId = AppDownloadUtils.getNotificationChannelId(this.mContext);
        }
        try {
            if (AppDownloader.getInstance().getAppDownloadNotificationBuilder() != null) {
                return AppDownloader.getInstance().getAppDownloadNotificationBuilder().createNotification(this.mContext, notificationChannelId);
            }
            return new NotificationCompat.Builder(this.mContext, notificationChannelId);
        } catch (NoSuchMethodError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.no.AppNotificationItem", "getNotificationBuilder", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            return new NotificationCompat.Builder(this.mContext);
        }
    }

    private int getDownloadProgressId(int i) {
        if (DownloadSetting.obtain(i).optInt("enable_notification_ui") >= 1) {
            return AppResourceUtils.getNewDownloadProgressId();
        }
        return AppResourceUtils.getDownloadProgressId();
    }

    @Override // com.ss.android.socialbase.downloader.notification.AbsNotificationItem
    public void updateNotificationItem(DownloadInfo downloadInfo) {
        super.updateNotificationItem(downloadInfo);
        this.targetSavePath = downloadInfo.getSavePath();
        this.targetFileName = downloadInfo.getName();
        this.extra = downloadInfo.getExtra();
    }

    @Override // com.ss.android.socialbase.downloader.notification.AbsNotificationItem
    public void updateNotification(BaseException baseException, boolean z) {
        if (this.mContext == null) {
            return;
        }
        try {
            Notification notificationCreateNotification = createNotification(baseException, z);
            this.notification = notificationCreateNotification;
            notify(notificationCreateNotification);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.no.AppNotificationItem", "unot2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private int getSmallIcon(int i, int i2) {
        if (DownloadSetting.obtain(i2).optInt("notification_opt_2") == 1) {
            return AppResourceUtils.getAndroidCompleteDrawable();
        }
        if (i != 1 && i != 4) {
            if (i == 2) {
                return AppResourceUtils.getAndroidWarningDrawable();
            }
            if (i == 3) {
                return AppResourceUtils.getAndroidCompleteDrawable();
            }
            return 0;
        }
        return AppResourceUtils.getAndroidDownloadDrawable();
    }

    private CharSequence formatDuration(Resources resources, long j) {
        if (j >= 3600000) {
            return resources.getString(ResourceUtils.getStringId(this.mContext, "tt_appdownloader_duration_hours"), Integer.valueOf((int) ((j + 1800000) / 3600000)));
        }
        if (j >= 60000) {
            return resources.getString(ResourceUtils.getStringId(this.mContext, "tt_appdownloader_duration_minutes"), Integer.valueOf((int) ((j + 30000) / 60000)));
        }
        return resources.getString(ResourceUtils.getStringId(this.mContext, "tt_appdownloader_duration_seconds"), Integer.valueOf((int) ((j + 500) / 1000)));
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x049b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.app.Notification createNotification(com.ss.android.socialbase.downloader.exception.BaseException r23, boolean r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.notification.AppNotificationItem.createNotification(com.ss.android.socialbase.downloader.exception.BaseException, boolean):android.app.Notification");
    }

    private PendingIntent getCommonHandleIntent(String str, int i, int i2) {
        return getCommonHandleIntentImpl(AppDownloader.createHandlerIntent(this.mContext, i2), str, i, i2);
    }

    private boolean needShowWaitNetText(BaseException baseException, DownloadSetting downloadSetting, DownloadInfo downloadInfo) {
        if (baseException == null) {
            return false;
        }
        if ((baseException.getErrorCode() != 1013 && baseException.getErrorCode() != 1049) || downloadInfo == null || !"application/vnd.android.package-archive".contains(downloadInfo.getMimeType()) || downloadSetting.optInt("notification_text_opt", 0) != 1) {
            return false;
        }
        return true;
    }

    private PendingIntent getCommonHandleIntentImpl(Pair<Intent, Boolean> pair, String str, int i, int i2) {
        Intent intent = (Intent) pair.first;
        intent.setAction(str);
        intent.putExtra("extra_click_download_ids", i2);
        intent.putExtra("extra_click_download_type", i);
        intent.putExtra("extra_from_notification", true);
        return AppDownloader.getHandlerPendingIntent(this.mContext, pair, i2);
    }

    private PendingIntent getCommonHandleIntent(String str, int i, int i2, int i3) {
        Pair<Intent, Boolean> pairCreateHandlerIntent;
        if (DownloadSetting.obtainGlobal().optInt("target_34_opt_notification", 1) > 0 && "android.ss.intent.action.DOWNLOAD_CLICK_BTN".equals(str) && i3 != -3) {
            pairCreateHandlerIntent = AppDownloader.createHandlerIntent(this.mContext, i2, true);
        } else {
            pairCreateHandlerIntent = AppDownloader.createHandlerIntent(this.mContext, i2);
        }
        return getCommonHandleIntentImpl(pairCreateHandlerIntent, str, i, i2);
    }

    public AppNotificationItem(Context context, int i, String str, String str2, String str3, String str4) {
        super(i, str);
        this.targetSavePath = str2;
        this.targetFileName = str3;
        this.extra = str4;
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.res = applicationContext.getResources();
        this.mockNotificationProgressHandler = AppDownloader.getInstance().getMockNotificationProgressHandler();
    }
}
