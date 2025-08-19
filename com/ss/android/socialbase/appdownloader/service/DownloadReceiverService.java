package com.ss.android.socialbase.appdownloader.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.DownloadReceiver;
import com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class DownloadReceiverService implements IDownloadReceiverService {
    public static boolean mIsAppInstallRegistered;
    public static boolean mIsRegistered;
    public Future mAppInstallFuture;
    public int mAppInstallReceiverKeepTime;
    public DownloadReceiver mDownloadReceiver = new DownloadReceiver();
    public BroadcastReceiver mNotificationSubprocessReceiver;
    public ITempAppInstallDownloadReceiverListener mTempAppInstallDownloadReceiverListener;

    private void registerNotificationSubprocessReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.ss.intent.action.DOWNLOAD_OPEN");
        intentFilter.addAction("android.ss.intent.action.DOWNLOAD_DELETE");
        intentFilter.addAction("android.ss.intent.action.DOWNLOAD_CLICK_CONTENT");
        intentFilter.addAction("android.ss.intent.action.DOWNLOAD_CLICK_BTN");
        intentFilter.addAction("android.ss.intent.action.DOWNLOAD_HIDE");
        this.mNotificationSubprocessReceiver = new BroadcastReceiver() { // from class: com.ss.android.socialbase.appdownloader.service.DownloadReceiverService.2
            public AsyncContext _async_context;

            public void com_ss_android_socialbase_appdownloader_service_DownloadReceiverService$2_fork_by_transmit_onReceive(Context context, Intent intent) {
                com_ss_android_socialbase_appdownloader_service_DownloadReceiverService$2_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_ss_android_socialbase_appdownloader_service_DownloadReceiverService$2_fork_by_transmit_onReceive(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_ss_android_socialbase_appdownloader_service_DownloadReceiverService$2__onReceive$___twin___(Context context, Intent intent) {
                int intExtra;
                if (intent == null) {
                    return;
                }
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if ((action.equals("android.ss.intent.action.DOWNLOAD_OPEN") || action.equals("android.ss.intent.action.DOWNLOAD_DELETE") || action.equals("android.ss.intent.action.DOWNLOAD_CLICK_CONTENT") || action.equals("android.ss.intent.action.DOWNLOAD_CLICK_BTN") || action.equals("android.ss.intent.action.DOWNLOAD_HIDE")) && (intExtra = intent.getIntExtra("extra_notification_pid", -1)) != -1 && intExtra == DownloadUtils.getPid()) {
                    ((IDownloadHandlerService) AppDownloadServiceManager.getService(IDownloadHandlerService.class)).onStartCommand(context, intent);
                }
            }

            public static void com_ss_android_socialbase_appdownloader_service_DownloadReceiverService$2_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass2 anonymousClass2, Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_ss_android_socialbase_appdownloader_service_DownloadReceiverService$2_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass2, context, intent);
            }

            public static void com_ss_android_socialbase_appdownloader_service_DownloadReceiverService$2_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass2 anonymousClass2, Context context, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                anonymousClass2.com_ss_android_socialbase_appdownloader_service_DownloadReceiverService$2__onReceive$___twin___(context, intent);
            }
        };
        if (Build.VERSION.SDK_INT >= 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(DownloadComponentManager.getAppContext(), this.mNotificationSubprocessReceiver, intentFilter, 2);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(DownloadComponentManager.getAppContext(), this.mNotificationSubprocessReceiver, intentFilter);
        }
    }

    private void registerAppInstallDownloadReceiver() {
        synchronized (this.mDownloadReceiver) {
            if (mIsAppInstallRegistered) {
                return;
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                intentFilter.addDataScheme("package");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(DownloadComponentManager.getAppContext(), this.mDownloadReceiver, intentFilter);
                mIsAppInstallRegistered = true;
                ITempAppInstallDownloadReceiverListener iTempAppInstallDownloadReceiverListener = this.mTempAppInstallDownloadReceiverListener;
                if (iTempAppInstallDownloadReceiverListener != null) {
                    iTempAppInstallDownloadReceiverListener.onRegister();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.se.DownloadReceiverService", "registerAppInstallDownloadReceiver", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Logger.globalError("DownloadReceiverService", "registerTempAppInstallDownloadReceiver", "Error:" + th);
            }
            if (Logger.debug()) {
                Logger.globalDebug("DownloadReceiverService", "registerDownloadReceiver", "Run isAppInstallRegistered:" + mIsAppInstallRegistered);
            }
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.service.IDownloadReceiverService
    public void registerDownloadReceiver() {
        synchronized (this.mDownloadReceiver) {
            if (mIsRegistered) {
                return;
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
                intentFilter.addDataScheme("file");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(DownloadComponentManager.getAppContext(), this.mDownloadReceiver, intentFilter);
                if (AppDownloader.isEnableAppInstallDownloadReceiver()) {
                    registerAppInstallDownloadReceiver();
                }
                if (DownloadUtils.optimizeMultiProcess() && !DownloadHelper.isMainProcess()) {
                    registerNotificationSubprocessReceiver();
                }
                mIsRegistered = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.se.DownloadReceiverService", "registerDownloadReceiver", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                Logger.globalError("DownloadReceiverService", "registerDownloadReceiver", "Error:" + e);
            }
            if (Logger.debug()) {
                Logger.globalDebug("DownloadReceiverService", "registerDownloadReceiver", "Run isRegistered:" + mIsRegistered);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067 A[Catch: all -> 0x007e, TryCatch #1 {, blocks: (B:4:0x0007, B:5:0x001d, B:7:0x0021, B:9:0x002e, B:11:0x0032, B:12:0x0035, B:14:0x0039, B:17:0x0067, B:18:0x006c, B:16:0x0044), top: B:28:0x0007, inners: #0 }] */
    @Override // com.ss.android.socialbase.appdownloader.service.IDownloadReceiverService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void unRegisterDownloadReceiver() {
        /*
            r7 = this;
            java.lang.String r6 = "Error:"
            java.lang.String r0 = "Run:"
            com.ss.android.socialbase.appdownloader.DownloadReceiver r5 = r7.mDownloadReceiver
            monitor-enter(r5)
            java.lang.String r3 = "DownloadReceiverService"
            java.lang.String r2 = "unRegisterDownloadReceiver"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L7e
            boolean r0 = com.ss.android.socialbase.appdownloader.service.DownloadReceiverService.mIsRegistered     // Catch: java.lang.Throwable -> L7e
            r1.append(r0)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L7e
            com.ss.android.socialbase.downloader.logger.Logger.globalError(r3, r2, r0)     // Catch: java.lang.Throwable -> L7e
            boolean r0 = com.ss.android.socialbase.appdownloader.service.DownloadReceiverService.mIsRegistered     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            if (r0 == 0) goto L67
            android.content.Context r1 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            com.ss.android.socialbase.appdownloader.DownloadReceiver r0 = r7.mDownloadReceiver     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(r1, r0)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            boolean r0 = com.ss.android.socialbase.appdownloader.service.DownloadReceiverService.mIsAppInstallRegistered     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            if (r0 == 0) goto L35
            com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener r0 = r7.mTempAppInstallDownloadReceiverListener     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            if (r0 == 0) goto L35
            r0.onUnRegister()     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
        L35:
            android.content.BroadcastReceiver r0 = r7.mNotificationSubprocessReceiver     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            if (r0 == 0) goto L67
            android.content.Context r1 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            android.content.BroadcastReceiver r0 = r7.mNotificationSubprocessReceiver     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(r1, r0)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L7e
            goto L67
        L43:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.soc26.app16.se.DownloadReceiverService"
            java.lang.String r2 = "unRegisterDownloadReceiver"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L7e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r2 = "DownloadReceiverService"
            java.lang.String r1 = "unRegisterDownloadReceiver"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L7e
            r0.append(r4)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L7e
            com.ss.android.socialbase.downloader.logger.Logger.globalError(r2, r1, r0)     // Catch: java.lang.Throwable -> L7e
        L67:
            r0 = 0
            com.ss.android.socialbase.appdownloader.service.DownloadReceiverService.mIsRegistered = r0     // Catch: java.lang.Throwable -> L7e
            com.ss.android.socialbase.appdownloader.service.DownloadReceiverService.mIsAppInstallRegistered = r0     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7e
            boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()
            if (r0 == 0) goto L7d
            java.lang.String r2 = "DownloadReceiverService"
            java.lang.String r1 = "unRegisterDownloadReceiver"
            java.lang.String r0 = "Run"
            com.ss.android.socialbase.downloader.logger.Logger.globalDebug(r2, r1, r0)
        L7d:
            return
        L7e:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.service.DownloadReceiverService.unRegisterDownloadReceiver():void");
    }

    @Override // com.ss.android.socialbase.appdownloader.service.IDownloadReceiverService
    public void setTempAppInstallDownloadReceiverListener(ITempAppInstallDownloadReceiverListener iTempAppInstallDownloadReceiverListener) {
        this.mTempAppInstallDownloadReceiverListener = iTempAppInstallDownloadReceiverListener;
    }

    @Override // com.ss.android.socialbase.appdownloader.service.IDownloadReceiverService
    public void tryRegisterTempAppInstallDownloadReceiver(int i) {
        if (DownloadSetting.obtainGlobal().optInt("enable_app_install_receiver") <= 0) {
            if (Logger.debug()) {
                Logger.globalDebug("DownloadReceiverService", "tryRegisterTempAppInstallDownloadReceiver", "Disable app install receiver");
            }
        } else {
            registerAppInstallDownloadReceiver();
            tryUnRegisterAppInstallDownloadReceiver(i);
        }
    }

    private void tryUnRegisterAppInstallDownloadReceiver(int i) {
        this.mAppInstallReceiverKeepTime = DownloadSetting.obtainGlobal().optInt("app_install_keep_receiver_time_s");
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run appInstallReceiverKeepTime:");
            sb.append(this.mAppInstallReceiverKeepTime);
            Logger.globalDebug("DownloadReceiverService", "tryUnRegisterTempAppInstallDownloadReceiver", StringBuilderCache.release(sb));
        }
        if (this.mAppInstallReceiverKeepTime <= 0) {
            return;
        }
        if (i > 0) {
            this.mAppInstallReceiverKeepTime = i;
        }
        Future future = this.mAppInstallFuture;
        if (future != null) {
            try {
                future.cancel(true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.se.DownloadReceiverService", "tryUnRegisterAppInstallDownloadReceiver", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error:");
                sb2.append(th);
                Logger.globalError("DownloadReceiverService", "tryUnRegisterTempAppInstallDownloadReceiver", StringBuilderCache.release(sb2));
            }
        }
        this.mAppInstallFuture = DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.service.DownloadReceiverService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (Logger.debug()) {
                    Logger.globalDebug("DownloadReceiverService", "tryUnRegisterTempAppInstallDownloadReceiver", "Run inner");
                }
                DownloadReceiverService.this.unRegisterDownloadReceiver();
                DownloadReceiverService.this.registerDownloadReceiver();
            }
        }, this.mAppInstallReceiverKeepTime, TimeUnit.SECONDS);
    }
}
