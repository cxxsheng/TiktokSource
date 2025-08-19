package com.ss.android.socialbase.appdownloader;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.service.AppDownloadServiceManager;
import com.ss.android.socialbase.appdownloader.service.IDownloadAppInstallService;
import com.ss.android.socialbase.appdownloader.service.IDownloadHandlerService;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class DownloadReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;

    public void com_ss_android_socialbase_appdownloader_DownloadReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_ss_android_socialbase_appdownloader_DownloadReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_android_socialbase_appdownloader_DownloadReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    private void autoRefreshUnsuccessDownloadTask(final Context context, final String str) {
        if (!DownloadComponentManager.needAutoRefreshUnSuccessTask()) {
            return;
        }
        long j = 2000;
        long jOptLong = DownloadSetting.obtainGlobal().optLong("delay_refresh_unsuccess_task_ms", 2000L);
        if (jOptLong > 0) {
            j = jOptLong;
        }
        DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.DownloadReceiver.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent(context, (Class<?>) DownloadHandlerService.class);
                    intent.setAction(str);
                    if (DownloadUtils.optimizeMultiProcess()) {
                        ((IDownloadHandlerService) AppDownloadServiceManager.getService(IDownloadHandlerService.class)).onStartCommand(context, intent);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.DownloadReceiver$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    public void com_ss_android_socialbase_appdownloader_DownloadReceiver__onReceive$___twin___(Context context, final Intent intent) {
        if (context != null && intent != null) {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Action:");
                sb.append(action);
                Logger.globalDebug("AppDownloadReceiver", "onReceive", StringBuilderCache.release(sb));
            }
            if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
                autoRefreshUnsuccessDownloadTask(context, action);
            } else if (action.equals("android.intent.action.PACKAGE_ADDED") || action.equals("android.intent.action.PACKAGE_REPLACED")) {
                DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.DownloadReceiver.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        Uri data = intent.getData();
                        if (data == null) {
                            return;
                        }
                        ((IDownloadAppInstallService) AppDownloadServiceManager.getService(IDownloadAppInstallService.class)).handleApkInstalled(data.getSchemeSpecificPart());
                    }
                });
            }
        }
    }

    public static void com_ss_android_socialbase_appdownloader_DownloadReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(DownloadReceiver downloadReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_ss_android_socialbase_appdownloader_DownloadReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(downloadReceiver, context, intent);
    }

    public static void com_ss_android_socialbase_appdownloader_DownloadReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(DownloadReceiver downloadReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        downloadReceiver.com_ss_android_socialbase_appdownloader_DownloadReceiver__onReceive$___twin___(context, intent);
    }
}
