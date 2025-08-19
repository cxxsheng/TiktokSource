package com.ss.android.socialbase.downloader.notification;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class DownloadNotificationService extends Service {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_socialbase_downloader_notification_DownloadNotificationService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_socialbase_downloader_notification_DownloadNotificationService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_socialbase_downloader_notification_DownloadNotificationService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DownloadComponentManager.setAppContext(this);
        DownloadNotificationServiceImpl.getInstance().init();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        DownloadNotificationServiceImpl.getInstance().onDestroy();
    }

    public static void com_ss_android_socialbase_downloader_notification_DownloadNotificationService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(DownloadNotificationService downloadNotificationService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        downloadNotificationService.com_ss_android_socialbase_downloader_notification_DownloadNotificationService__attachBaseContext$___twin___(context);
    }

    public int com_ss_android_socialbase_downloader_notification_DownloadNotificationService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        DownloadNotificationServiceImpl.getInstance().handleIntent(intent);
        return 2;
    }

    public static int com_ss_android_socialbase_downloader_notification_DownloadNotificationService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(DownloadNotificationService downloadNotificationService, Intent intent, int i, int i2) {
        int iCom_ss_android_socialbase_downloader_notification_DownloadNotificationService__onStartCommand$___twin___ = downloadNotificationService.com_ss_android_socialbase_downloader_notification_DownloadNotificationService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(downloadNotificationService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(downloadNotificationService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(downloadNotificationService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_socialbase_downloader_notification_DownloadNotificationService__onStartCommand$___twin___;
    }
}
