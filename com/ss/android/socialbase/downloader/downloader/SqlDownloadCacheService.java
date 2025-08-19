package com.ss.android.socialbase.downloader.downloader;

import O.O;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadCache;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class SqlDownloadCacheService extends Service {
    public static final String TAG = "SqlDownloadCacheService";

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return 2;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DownloadComponentManager.setAppContext(getApplicationContext());
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ISqlDownloadCache sqlDownloadCache;
        IDownloadCache downloadCache = DownloadComponentManager.getDownloadCache();
        if (downloadCache instanceof DefaultDownloadCache) {
            sqlDownloadCache = ((DefaultDownloadCache) downloadCache).getSqlDownloadCache();
        } else if (downloadCache instanceof ISqlDownloadCache) {
            sqlDownloadCache = (ISqlDownloadCache) downloadCache;
        } else {
            sqlDownloadCache = null;
        }
        if (sqlDownloadCache instanceof IBinder) {
            return (IBinder) sqlDownloadCache;
        }
        return new Binder();
    }

    public static void com_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(SqlDownloadCacheService sqlDownloadCacheService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        sqlDownloadCacheService.com_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService__attachBaseContext$___twin___(context);
    }

    public static void startServiceAndBind(Context context, ServiceConnection serviceConnection) {
        if (context != null) {
            try {
                Intent intent = new Intent(context, (Class<?>) SqlDownloadCacheService.class);
                if (serviceConnection != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, serviceConnection, 1);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.SqlDownloadCacheService", "startServiceAndBind", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError(TAG, "startServiceAndBind", O.C("Exception:", th.toString()));
            }
        }
    }

    public static int com_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(SqlDownloadCacheService sqlDownloadCacheService, Intent intent, int i, int i2) {
        int iCom_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService__onStartCommand$___twin___ = sqlDownloadCacheService.com_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(sqlDownloadCacheService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sqlDownloadCacheService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(sqlDownloadCacheService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_socialbase_downloader_downloader_SqlDownloadCacheService__onStartCommand$___twin___;
    }
}
