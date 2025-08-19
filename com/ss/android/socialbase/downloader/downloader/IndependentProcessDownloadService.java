package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import android.content.Intent;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.lang.ref.WeakReference;

/* loaded from: classes35.dex */
public class IndependentProcessDownloadService extends DownloadService {
    @Override // com.ss.android.socialbase.downloader.downloader.DownloadService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.DownloadService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.DownloadService, android.app.Service
    public void onCreate() {
        super.onCreate();
        DownloadComponentManager.setAppContext(this);
        if (DownloadComponentManager.getIndependentHolderCreator() == null) {
            DownloadComponentManager.setIndependentServiceCreator(new MultiProcCreater());
        }
        IDownloadServiceHandler independentDownloadServiceHandler = DownloadComponentManager.getIndependentDownloadServiceHandler();
        this.downloadServiceHandler = independentDownloadServiceHandler;
        independentDownloadServiceHandler.setDownloadService(new WeakReference(this));
    }

    public static void com_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(IndependentProcessDownloadService independentProcessDownloadService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        independentProcessDownloadService.com_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService__attachBaseContext$___twin___(context);
    }

    public static int com_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(IndependentProcessDownloadService independentProcessDownloadService, Intent intent, int i, int i2) {
        int iCom_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService__onStartCommand$___twin___ = independentProcessDownloadService.com_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(independentProcessDownloadService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(independentProcessDownloadService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(independentProcessDownloadService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_socialbase_downloader_downloader_IndependentProcessDownloadService__onStartCommand$___twin___;
    }
}
