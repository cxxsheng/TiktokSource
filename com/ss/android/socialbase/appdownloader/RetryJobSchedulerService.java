package com.ss.android.socialbase.appdownloader;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.appdownloader.service.AppDownloadServiceManager;
import com.ss.android.socialbase.appdownloader.service.IDownloadRetryJobSchedulerService;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class RetryJobSchedulerService extends JobService {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_socialbase_appdownloader_RetryJobSchedulerService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_socialbase_appdownloader_RetryJobSchedulerService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_ss_android_socialbase_appdownloader_RetryJobSchedulerService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_socialbase_appdownloader_RetryJobSchedulerService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DownloadComponentManager.setAppContext(this);
    }

    public static void tryCancelScheduleRetry(int i) {
        ((IDownloadRetryJobSchedulerService) AppDownloadServiceManager.getService(IDownloadRetryJobSchedulerService.class)).tryCancelScheduleRetry(i);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        ((IDownloadRetryJobSchedulerService) AppDownloadServiceManager.getService(IDownloadRetryJobSchedulerService.class)).onStartJob(jobParameters);
        return false;
    }

    public static void com_ss_android_socialbase_appdownloader_RetryJobSchedulerService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(RetryJobSchedulerService retryJobSchedulerService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        retryJobSchedulerService.com_ss_android_socialbase_appdownloader_RetryJobSchedulerService__attachBaseContext$___twin___(context);
    }

    public static void tryStartScheduleRetry(DownloadInfo downloadInfo, long j, boolean z, int i) {
        ((IDownloadRetryJobSchedulerService) AppDownloadServiceManager.getService(IDownloadRetryJobSchedulerService.class)).tryStartScheduleRetry(downloadInfo, j, z, i);
    }

    public static int com_ss_android_socialbase_appdownloader_RetryJobSchedulerService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(RetryJobSchedulerService retryJobSchedulerService, Intent intent, int i, int i2) {
        int iCom_ss_android_socialbase_appdownloader_RetryJobSchedulerService__onStartCommand$___twin___ = retryJobSchedulerService.com_ss_android_socialbase_appdownloader_RetryJobSchedulerService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(retryJobSchedulerService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(retryJobSchedulerService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(retryJobSchedulerService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_socialbase_appdownloader_RetryJobSchedulerService__onStartCommand$___twin___;
    }
}
