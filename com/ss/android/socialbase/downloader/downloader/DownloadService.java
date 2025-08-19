package com.ss.android.socialbase.downloader.downloader;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* loaded from: classes35.dex */
public class DownloadService extends Service {
    public static final String TAG = "DownloadService";
    public IDownloadServiceHandler downloadServiceHandler;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_socialbase_downloader_downloader_DownloadService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_socialbase_downloader_downloader_DownloadService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_socialbase_downloader_downloader_DownloadService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DownloadComponentManager.setAppContext(this);
        IDownloadServiceHandler downloadServiceHandler = DownloadComponentManager.getDownloadServiceHandler();
        this.downloadServiceHandler = downloadServiceHandler;
        downloadServiceHandler.setDownloadService(new WeakReference(this));
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (Logger.debug()) {
            Logger.globalDebug(TAG, "onDestroy", "Run");
        }
        IDownloadServiceHandler iDownloadServiceHandler = this.downloadServiceHandler;
        if (iDownloadServiceHandler != null) {
            iDownloadServiceHandler.onDestroy();
            this.downloadServiceHandler = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        boolean z;
        if (Logger.debug()) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DownloadServiceHandler != null:");
            if (this.downloadServiceHandler != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            Logger.globalDebug(str, "onBind", StringBuilderCache.release(sb));
        }
        IDownloadServiceHandler iDownloadServiceHandler = this.downloadServiceHandler;
        if (iDownloadServiceHandler != null) {
            return iDownloadServiceHandler.onBind(intent);
        }
        return null;
    }

    public static void com_ss_android_socialbase_downloader_downloader_DownloadService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(DownloadService downloadService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        downloadService.com_ss_android_socialbase_downloader_downloader_DownloadService__attachBaseContext$___twin___(context);
    }

    public int com_ss_android_socialbase_downloader_downloader_DownloadService__onStartCommand$___twin___(final Intent intent, final int i, final int i2) {
        if (Logger.debug()) {
            Logger.globalDebug(TAG, "onStartCommand", "Run");
        }
        try {
            IDownloadServiceHandler iDownloadServiceHandler = this.downloadServiceHandler;
            if (iDownloadServiceHandler != null) {
                iDownloadServiceHandler.onStartCommandOnMainThread();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.DownloadService", "com_ss_android_socialbase_downloader_downloader_DownloadService__onStartCommand$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        ExecutorService cPUThreadExecutor = DownloadComponentManager.getCPUThreadExecutor();
        if (cPUThreadExecutor != null) {
            cPUThreadExecutor.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.DownloadService.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IDownloadServiceHandler iDownloadServiceHandler2 = DownloadService.this.downloadServiceHandler;
                        if (iDownloadServiceHandler2 != null) {
                            iDownloadServiceHandler2.onStartCommand(intent, i, i2);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.dow.DownloadService$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                }
            });
            return 2;
        }
        return 2;
    }

    public static int com_ss_android_socialbase_downloader_downloader_DownloadService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(DownloadService downloadService, Intent intent, int i, int i2) {
        int iCom_ss_android_socialbase_downloader_downloader_DownloadService__onStartCommand$___twin___ = downloadService.com_ss_android_socialbase_downloader_downloader_DownloadService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(downloadService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(downloadService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(downloadService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_socialbase_downloader_downloader_DownloadService__onStartCommand$___twin___;
    }
}
