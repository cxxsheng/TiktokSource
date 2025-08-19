package com.ss.android.socialbase.downloader.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.ThreadWithHandler;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes35.dex */
public class DownloadNotificationServiceImpl {
    public static volatile DownloadNotificationServiceImpl mInstance;
    public volatile long mLastImportantNotifyTimestamp;
    public volatile long mLastNotifyTimestamp;
    public volatile ThreadWithHandler mNotifyThreadHandler;
    public long mNotifyTimeWindow = 1000;
    public final SparseArray<Notification> mPendingImportantNotify = new SparseArray<>(2);
    public AtomicBoolean mInited = new AtomicBoolean(false);
    public boolean mEnabledFixLeak = isEnableFixNotificationLeak();

    private boolean isEnableFixNotificationLeak() {
        if (DownloadSetting.obtainGlobal().optInt("fix_notification_leak", 1) > 0) {
            return true;
        }
        return false;
    }

    public static DownloadNotificationServiceImpl getInstance() {
        if (mInstance == null) {
            synchronized (DownloadNotificationServiceImpl.class) {
                if (mInstance == null) {
                    mInstance = new DownloadNotificationServiceImpl();
                }
            }
        }
        return mInstance;
    }

    public void onDestroy() {
        if (DownloadSetting.obtainGlobal().optInt("enable_target_34") > 0 || this.mNotifyThreadHandler == null) {
            return;
        }
        try {
            this.mNotifyThreadHandler.quit();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.no.DownloadNotificationServiceImpl", "odes", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.mNotifyThreadHandler = null;
    }

    public void init() {
        if (this.mEnabledFixLeak && !this.mInited.compareAndSet(false, true)) {
            return;
        }
        if (Logger.debug()) {
            Logger.globalDebug("DownloadNotificationServiceImpl", "init", "Create DownloaderNotifyThread");
        }
        this.mNotifyThreadHandler = new ThreadWithHandler("DownloaderNotifyThread");
        this.mNotifyThreadHandler.start();
        long jOptLong = DownloadSetting.obtainGlobal().optLong("notification_time_window", 1000L);
        this.mNotifyTimeWindow = jOptLong;
        if (jOptLong < 0 || jOptLong > 1200) {
            this.mNotifyTimeWindow = 1000L;
        }
    }

    public void handleIntent(final Intent intent) {
        if (intent != null && !TextUtils.isEmpty(intent.getAction())) {
            init();
            if (this.mNotifyThreadHandler == null) {
                Logger.globalError("DownloadNotificationServiceImpl", "handleIntent", "NotifyThreadHandler is null");
                return;
            } else {
                this.mNotifyThreadHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.notification.DownloadNotificationServiceImpl.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        DownloadNotificationServiceImpl.this.handleIntentImpl(intent);
                    }
                });
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Intent Error:");
        sb.append(intent);
        Logger.globalError("DownloadNotificationServiceImpl", "handleIntent", StringBuilderCache.release(sb));
    }

    public void handleIntentImpl(Intent intent) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        DownloadInfo downloadInfo;
        Context appContext = DownloadComponentManager.getAppContext();
        if (appContext == null) {
            Logger.globalError("DownloadNotificationServiceImpl", "handleIntentImpl", "Context is null");
            return;
        }
        String action = intent.getAction();
        NotificationManager notificationManager = (NotificationManager) appContext.getSystemService("notification");
        int intExtra = intent.getIntExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", 0);
        if ("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY".equals(action)) {
            Notification notification = (Notification) intent.getParcelableExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA");
            int intExtra2 = intent.getIntExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", 0);
            if (intExtra != 0 && notification != null && notificationManager != null) {
                if (intExtra2 == 4) {
                    if (Downloader.getInstance(DownloadComponentManager.getAppContext()).isDownloading(intExtra) && (downloadInfo = Downloader.getInstance(DownloadComponentManager.getAppContext()).getDownloadInfo(intExtra)) != null && downloadInfo.canNotifyProgress() && System.currentTimeMillis() - this.mLastImportantNotifyTimestamp > this.mNotifyTimeWindow) {
                        doNotify(notificationManager, intExtra, notification);
                        downloadInfo.setLastNotifyProgressTime();
                        return;
                    }
                    return;
                }
                if (intExtra2 != -2 && intExtra2 != -3) {
                    doImportantNotify(notificationManager, intExtra, notification);
                    return;
                } else {
                    doImportantNotify(notificationManager, intExtra, notification);
                    return;
                }
            }
            return;
        }
        if ("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL".equals(action)) {
            if (intExtra != 0) {
                doCancel(notificationManager, intExtra);
                return;
            }
            return;
        }
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            try {
                if (DownloadHelper.checkPermission(appContext, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = (ConnectivityManager) appContext.getSystemService("connectivity")) != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                    ArrayList arrayList = new ArrayList();
                    if (!TextUtils.isEmpty(DownloadConstants.MIME_APK)) {
                        arrayList.add(DownloadConstants.MIME_APK);
                    }
                    arrayList.add("mime_type_plg");
                    Downloader.getInstance(appContext).restartAllFailedDownloadTasks(arrayList);
                    Downloader.getInstance(appContext).restartAllPauseReserveOnWifiDownloadTasks(arrayList);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.no.DownloadNotificationServiceImpl", "handleIntentImpl", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (!"android.intent.action.MEDIA_UNMOUNTED".equals(action) && !"android.intent.action.MEDIA_REMOVED".equals(action) && !"android.intent.action.MEDIA_BAD_REMOVAL".equals(action) && !"android.intent.action.MEDIA_EJECT".equals(action)) {
            return;
        }
        try {
            Downloader.getInstance(DownloadComponentManager.getAppContext()).pauseAll();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.no.DownloadNotificationServiceImpl", "handleIntentImpl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    private void doCancel(NotificationManager notificationManager, int i) {
        try {
            notificationManager.cancel(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.no.DownloadNotificationServiceImpl", "doCancel", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void performImportantNotify(NotificationManager notificationManager, int i) {
        Notification notification;
        synchronized (this.mPendingImportantNotify) {
            notification = this.mPendingImportantNotify.get(i);
            this.mPendingImportantNotify.remove(i);
        }
        if (notification != null) {
            doNotify(notificationManager, i, notification);
        }
    }

    private void doNotify(NotificationManager notificationManager, int i, Notification notification) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.mLastNotifyTimestamp < jCurrentTimeMillis) {
                this.mLastNotifyTimestamp = jCurrentTimeMillis;
            }
            notificationManager.notify(i, notification);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.no.DownloadNotificationServiceImpl", "doNotify", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private void doImportantNotify(final NotificationManager notificationManager, final int i, Notification notification) {
        synchronized (this.mPendingImportantNotify) {
            int iIndexOfKey = this.mPendingImportantNotify.indexOfKey(i);
            if (iIndexOfKey >= 0 && iIndexOfKey < this.mPendingImportantNotify.size()) {
                this.mPendingImportantNotify.setValueAt(iIndexOfKey, notification);
                return;
            }
            long jCurrentTimeMillis = this.mNotifyTimeWindow - (System.currentTimeMillis() - this.mLastNotifyTimestamp);
            if (jCurrentTimeMillis <= 0) {
                jCurrentTimeMillis = 0;
            } else if (jCurrentTimeMillis > 20000) {
                jCurrentTimeMillis = 20000;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() + jCurrentTimeMillis;
            this.mLastImportantNotifyTimestamp = jCurrentTimeMillis2;
            this.mLastNotifyTimestamp = jCurrentTimeMillis2;
            if (jCurrentTimeMillis <= 0) {
                doNotify(notificationManager, i, notification);
            } else {
                if (this.mNotifyThreadHandler == null) {
                    return;
                }
                synchronized (this.mPendingImportantNotify) {
                    this.mPendingImportantNotify.put(i, notification);
                }
                this.mNotifyThreadHandler.postDelayed(new Runnable() { // from class: com.ss.android.socialbase.downloader.notification.DownloadNotificationServiceImpl.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        DownloadNotificationServiceImpl.this.performImportantNotify(notificationManager, i);
                    }
                }, jCurrentTimeMillis);
            }
        }
    }
}
