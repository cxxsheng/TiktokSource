package com.ss.android.socialbase.appdownloader;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.appdownloader.service.AppDownloadServiceManager;
import com.ss.android.socialbase.appdownloader.service.IDownloadHandlerService;
import com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class DownloadHandlerService extends Service {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_socialbase_appdownloader_DownloadHandlerService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_socialbase_appdownloader_DownloadHandlerService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_socialbase_appdownloader_DownloadHandlerService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DownloadComponentManager.setAppContext(this);
    }

    public static void com_ss_android_socialbase_appdownloader_DownloadHandlerService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(DownloadHandlerService downloadHandlerService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        downloadHandlerService.com_ss_android_socialbase_appdownloader_DownloadHandlerService__attachBaseContext$___twin___(context);
    }

    public int com_ss_android_socialbase_appdownloader_DownloadHandlerService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        int intExtra;
        super.onStartCommand(intent, i, i2);
        if (DownloadUtils.optimizeMultiProcess() && intent != null && (intExtra = intent.getIntExtra("extra_notification_pid", -1)) != -1 && intExtra != DownloadUtils.getPid()) {
            Intent intent2 = new Intent();
            intent2.setAction(intent.getAction());
            intent2.putExtras(intent.getExtras());
            sendBroadcast(intent2);
            stopSelf();
            return 2;
        }
        ((IDownloadHandlerService) AppDownloadServiceManager.getService(IDownloadHandlerService.class)).onStartCommand(this, intent);
        stopSelf();
        return 2;
    }

    public static void handleActionClickWithoutType(Context context, DownloadInfo downloadInfo, IAppDownloadEventHandler iAppDownloadEventHandler, IDownloadNotificationEventListener iDownloadNotificationEventListener) {
        ((IDownloadHandlerService) AppDownloadServiceManager.getService(IDownloadHandlerService.class)).handleActionClickWithoutType(context, downloadInfo, iAppDownloadEventHandler, iDownloadNotificationEventListener);
    }

    public static int com_ss_android_socialbase_appdownloader_DownloadHandlerService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(DownloadHandlerService downloadHandlerService, Intent intent, int i, int i2) {
        int iCom_ss_android_socialbase_appdownloader_DownloadHandlerService__onStartCommand$___twin___ = downloadHandlerService.com_ss_android_socialbase_appdownloader_DownloadHandlerService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(downloadHandlerService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(downloadHandlerService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(downloadHandlerService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_socialbase_appdownloader_DownloadHandlerService__onStartCommand$___twin___;
    }
}
