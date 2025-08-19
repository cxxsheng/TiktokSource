package com.ss.android.socialbase.downloader.impls;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.DownloadProcessDispatcher;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes35.dex */
public class DownloadHandleService extends Service {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_socialbase_downloader_impls_DownloadHandleService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_socialbase_downloader_impls_DownloadHandleService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_socialbase_downloader_impls_DownloadHandleService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DownloadComponentManager.setAppContext(this);
    }

    private void handleIntent(Intent intent) {
        int intExtra;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action) || (intExtra = intent.getIntExtra("extra_download_id", 0)) == 0) {
            return;
        }
        if (action.equals("com.ss.android.downloader.action.DOWNLOAD_WAKEUP")) {
            if (Logger.debug()) {
                Logger.taskError("DownloadHandleService", intExtra, "handleIntent", "Retry delay disable");
            }
        } else if (action.equals("com.ss.android.downloader.action.PROCESS_NOTIFY")) {
            DownloadProcessDispatcher.getInstance().recordTaskProcessIndependent(intExtra);
        } else {
            if (!action.equals("com.ss.android.downloader.action.MULTI_PROCESS_NOTIFY")) {
                return;
            }
            DownloadComponentManager.setDownloadInMultiProcess();
        }
    }

    public static void com_ss_android_socialbase_downloader_impls_DownloadHandleService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(DownloadHandleService downloadHandleService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        downloadHandleService.com_ss_android_socialbase_downloader_impls_DownloadHandleService__attachBaseContext$___twin___(context);
    }

    public int com_ss_android_socialbase_downloader_impls_DownloadHandleService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        handleIntent(intent);
        return 2;
    }

    public static int com_ss_android_socialbase_downloader_impls_DownloadHandleService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(DownloadHandleService downloadHandleService, Intent intent, int i, int i2) {
        int iCom_ss_android_socialbase_downloader_impls_DownloadHandleService__onStartCommand$___twin___ = downloadHandleService.com_ss_android_socialbase_downloader_impls_DownloadHandleService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(downloadHandleService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(downloadHandleService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(downloadHandleService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_socialbase_downloader_impls_DownloadHandleService__onStartCommand$___twin___;
    }
}
