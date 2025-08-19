package com.ss.android.socialbase.appdownloader.impls;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadLaunchResumeListener;
import com.ss.android.socialbase.appdownloader.notification.AppNotificationItem;
import com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.IDownloadLaunchHandler;
import com.ss.android.socialbase.downloader.downloader.IReserveWifiStatusListener;
import com.ss.android.socialbase.downloader.impls.RetryScheduler;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.AbsNotificationItem;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class DefaultDownloadLaunchHandler implements IDownloadLaunchHandler {
    public BroadcastReceiver mReceiver;
    public List<Integer> mWaitingWifiTasks;

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadLaunchHandler
    public List<String> getResumeMimeTypes() {
        return AppDownloadUtils.getApplicationMimeTypes();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadLaunchHandler
    public void onLaunchResume(final List<DownloadInfo> list, final int i) throws JSONException {
        if (DownloadUtils.isMainThread()) {
            DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.impls.DefaultDownloadLaunchHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DefaultDownloadLaunchHandler.this.launchResumeInSubThread(list, i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.imp3.DefaultDownloadLaunchHandler$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        } else {
            launchResumeInSubThread(list, i);
        }
    }

    public void launchResumeInSubThread(List<DownloadInfo> list, int i) throws JSONException {
        if (list != null && !list.isEmpty()) {
            IAppDownloadLaunchResumeListener appDownloadLaunchResumeListener = AppDownloader.getInstance().getAppDownloadLaunchResumeListener();
            if (appDownloadLaunchResumeListener != null) {
                appDownloadLaunchResumeListener.onLaunchResume(list);
            }
            Context appContext = DownloadComponentManager.getAppContext();
            if (appContext == null) {
                return;
            }
            boolean zIsWifi = DownloadUtils.isWifi(appContext);
            Iterator<DownloadInfo> it = list.iterator();
            while (it.hasNext()) {
                doLaunchResume(appContext, it.next(), zIsWifi, i);
            }
            if (AppInstallStatsReporter.isEnabled()) {
                AppInstallStatsReporter.report();
            }
            List<Integer> list2 = this.mWaitingWifiTasks;
            if (list2 != null && !list2.isEmpty() && this.mReceiver == null) {
                this.mReceiver = new BroadcastReceiver() { // from class: com.ss.android.socialbase.appdownloader.impls.DefaultDownloadLaunchHandler.2
                    public AsyncContext _async_context;

                    public void com_ss_android_socialbase_appdownloader_impls_DefaultDownloadLaunchHandler$2_fork_by_transmit_onReceive(Context context, Intent intent) {
                        com_ss_android_socialbase_appdownloader_impls_DefaultDownloadLaunchHandler$2_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
                    }

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            com_ss_android_socialbase_appdownloader_impls_DefaultDownloadLaunchHandler$2_fork_by_transmit_onReceive(context, intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public void com_ss_android_socialbase_appdownloader_impls_DefaultDownloadLaunchHandler$2__onReceive$___twin___(Context context, Intent intent) {
                        final Context applicationContext = context.getApplicationContext();
                        if (!DownloadUtils.isWifi(applicationContext)) {
                            return;
                        }
                        if (Logger.debug()) {
                            Logger.globalDebug("LaunchResume", "onReceive", "Wifi connected");
                        }
                        DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.impls.DefaultDownloadLaunchHandler.2.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    List<Integer> list3 = DefaultDownloadLaunchHandler.this.mWaitingWifiTasks;
                                    if (list3 != null && !list3.isEmpty()) {
                                        int size = DefaultDownloadLaunchHandler.this.mWaitingWifiTasks.size();
                                        Integer[] numArr = new Integer[size];
                                        DefaultDownloadLaunchHandler.this.mWaitingWifiTasks.toArray(numArr);
                                        DefaultDownloadLaunchHandler.this.mWaitingWifiTasks.clear();
                                        for (int i2 = 0; i2 < size; i2++) {
                                            DownloadInfo downloadInfo = Downloader.getInstance(applicationContext).getDownloadInfo(numArr[i2].intValue());
                                            if (downloadInfo != null && (downloadInfo.getRealStatus() == -5 || (downloadInfo.getRealStatus() == -2 && downloadInfo.isPauseReserveOnWifi()))) {
                                                DefaultDownloadLaunchHandler.this.doLaunchResume(applicationContext, downloadInfo, true, 2);
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.imp3.DefaultDownloadLaunchHandler$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        });
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(applicationContext, DefaultDownloadLaunchHandler.this.mReceiver);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.imp3.DefaultDownloadLaunchHandler$2", "com_ss_android_socialbase_appdownloader_impls_DefaultDownloadLaunchHandler$2__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        DefaultDownloadLaunchHandler.this.mReceiver = null;
                    }

                    public static void com_ss_android_socialbase_appdownloader_impls_DefaultDownloadLaunchHandler$2_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass2 anonymousClass2, Context context, Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        com_ss_android_socialbase_appdownloader_impls_DefaultDownloadLaunchHandler$2_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass2, context, intent);
                    }

                    public static void com_ss_android_socialbase_appdownloader_impls_DefaultDownloadLaunchHandler$2_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass2 anonymousClass2, Context context, Intent intent) {
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        anonymousClass2.com_ss_android_socialbase_appdownloader_impls_DefaultDownloadLaunchHandler$2__onReceive$___twin___(context, intent);
                    }
                };
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(appContext, this.mReceiver, intentFilter);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.imp3.DefaultDownloadLaunchHandler", "launchResumeInSubThread", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    this.mReceiver = null;
                }
            }
        }
    }

    private void notifyInPausedResume(DownloadInfo downloadInfo, Context context) throws JSONException {
        boolean z;
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
        int iOptInt = downloadSettingObtain.optInt("paused_resume_max_count", 0);
        double dOptDouble = downloadSettingObtain.optDouble("paused_resume_max_hours", 72.0d);
        int pausedResumeCount = downloadInfo.getPausedResumeCount();
        if (pausedResumeCount < iOptInt && System.currentTimeMillis() - downloadInfo.getLastDownloadTime() < 3600000.0d * dOptDouble) {
            z = true;
        } else {
            z = false;
        }
        if (AppInstallStatsReporter.isEnabled(downloadInfo.getMonitorScene())) {
            StringBuilder sb = new StringBuilder("PAUSED");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" name:");
            sb2.append(downloadInfo.getName());
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" packagename:");
            sb3.append(downloadInfo.getPackageName());
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" uninstallResumeCount:");
            sb4.append(downloadInfo.getUninstallResumeCount());
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" lastDownloadTime:");
            sb5.append(downloadInfo.getLastDownloadTime());
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" lastUninstallResumeTime:");
            sb6.append(downloadInfo.getLastUninstallResumeTime());
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" curBytes:");
            sb7.append(downloadInfo.getCurBytes());
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(" totalBytes:");
            sb8.append(downloadInfo.getTotalBytes());
            sb.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(" pauseReserveOnWifi:");
            sb9.append(downloadInfo.isPauseReserveOnWifi());
            sb.append(StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(" downloaded:");
            sb10.append(downloadInfo.isDownloaded());
            sb.append(StringBuilderCache.release(sb10));
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(" pausedResumeMaxCount:");
            sb11.append(iOptInt);
            sb.append(StringBuilderCache.release(sb11));
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(" pausedResumeMaxHours:");
            sb12.append(dOptDouble);
            sb.append(StringBuilderCache.release(sb12));
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(" pausedResumeCount:");
            sb13.append(pausedResumeCount);
            sb.append(StringBuilderCache.release(sb13));
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(" lastDownloadTime:");
            sb14.append(downloadInfo.getLastDownloadTime());
            sb.append(StringBuilderCache.release(sb14));
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append(" canResume:");
            sb15.append(z);
            sb.append(StringBuilderCache.release(sb15));
            AppInstallStatsReporter.addStats(downloadInfo.getId(), "DefaultDownloadLaunchHandler_notifyInPausedResume", sb.toString());
        }
        if (z) {
            AbsNotificationItem notificationItem = DownloadNotificationManager.getInstance().getNotificationItem(downloadInfo.getId());
            if (notificationItem == null) {
                notificationItem = new AppNotificationItem(context, downloadInfo.getId(), downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
                DownloadNotificationManager.getInstance().addNotification(notificationItem);
            } else {
                notificationItem.updateNotificationItem(downloadInfo);
            }
            notificationItem.setTotalBytes(downloadInfo.getTotalBytes());
            notificationItem.setCurBytes(downloadInfo.getCurBytes());
            notificationItem.refreshStatus(downloadInfo.getStatus(), null, false, false);
            downloadInfo.setPausedResumeCount(pausedResumeCount + 1);
            downloadInfo.updateSpData();
        }
    }

    public void doLaunchResume(Context context, DownloadInfo downloadInfo, boolean z, int i) throws JSONException {
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        boolean z6;
        if (downloadInfo != null && downloadInfo.isShowNotification()) {
            int realStatus = downloadInfo.getRealStatus();
            if (realStatus == -5) {
                if ("application/ttpatch".equalsIgnoreCase(downloadInfo.getMimeType()) || !downloadInfo.isDownloaded()) {
                    DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
                    int iOptInt = downloadSettingObtain.optInt("failed_resume_max_count", 0);
                    double dOptDouble = downloadSettingObtain.optDouble("failed_resume_max_hours", 72.0d);
                    double dOptDouble2 = downloadSettingObtain.optDouble("failed_resume_min_hours", 12.0d);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (downloadInfo.getFailedResumeCount() < iOptInt && jCurrentTimeMillis - downloadInfo.getLastDownloadTime() < dOptDouble * 3600000.0d && jCurrentTimeMillis - downloadInfo.getLastFailedResumeTime() > 3600000.0d * dOptDouble2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (downloadInfo.isPauseReserveOnWifi() && z) {
                        z4 = true;
                    }
                    if (AppInstallStatsReporter.isEnabled(downloadInfo.getMonitorScene())) {
                        StringBuilder sb = new StringBuilder("PAUSED_BY_DB_INIT");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" name:");
                        sb2.append(downloadInfo.getName());
                        sb.append(StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" packagename:");
                        sb3.append(downloadInfo.getPackageName());
                        sb.append(StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" failedResumeMaxCount:");
                        sb4.append(iOptInt);
                        sb.append(StringBuilderCache.release(sb4));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(" failedResumeMaxHours:");
                        sb5.append(dOptDouble);
                        sb.append(StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(" failedResumeMinHours:");
                        sb6.append(dOptDouble2);
                        sb.append(StringBuilderCache.release(sb6));
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(" failedResumeCount:");
                        sb7.append(downloadInfo.getFailedResumeCount());
                        sb.append(StringBuilderCache.release(sb7));
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(" lastDownloadTime:");
                        sb8.append(downloadInfo.getLastDownloadTime());
                        sb.append(StringBuilderCache.release(sb8));
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append(" lastFailedResumeTime:");
                        sb9.append(downloadInfo.getLastFailedResumeTime());
                        sb.append(StringBuilderCache.release(sb9));
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append(" isWifi:");
                        sb10.append(z);
                        sb.append(StringBuilderCache.release(sb10));
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append(" failedResumeNeedWifi:");
                        sb11.append(downloadSettingObtain.optInt("failed_resume_need_wifi", 1));
                        sb.append(StringBuilderCache.release(sb11));
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append(" failedResumeNeedWaitWifi:");
                        sb12.append(downloadSettingObtain.optInt("failed_resume_need_wait_wifi", 0));
                        sb.append(StringBuilderCache.release(sb12));
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append(" curBytes:");
                        sb13.append(downloadInfo.getCurBytes());
                        sb.append(StringBuilderCache.release(sb13));
                        StringBuilder sb14 = StringBuilderCache.get();
                        sb14.append(" totalBytes:");
                        sb14.append(downloadInfo.getTotalBytes());
                        sb.append(StringBuilderCache.release(sb14));
                        StringBuilder sb15 = StringBuilderCache.get();
                        sb15.append(" dbInitStatus:");
                        sb15.append(downloadInfo.getDBInitStatus());
                        sb.append(StringBuilderCache.release(sb15));
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append(" canResume:");
                        sb16.append(z4);
                        sb.append(StringBuilderCache.release(sb16));
                        StringBuilder sb17 = StringBuilderCache.get();
                        sb17.append(" pauseReserveOnWifi:");
                        sb17.append(downloadInfo.isPauseReserveOnWifi());
                        sb.append(StringBuilderCache.release(sb17));
                        StringBuilder sb18 = StringBuilderCache.get();
                        sb18.append(" downloaded:");
                        sb18.append(downloadInfo.isDownloaded());
                        sb.append(StringBuilderCache.release(sb18));
                        AppInstallStatsReporter.addStats(downloadInfo.getId(), "DefaultDownloadLaunchHandler_doLaunchResume1", sb.toString());
                    }
                    if (z4) {
                        boolean z7 = true;
                        if (downloadSettingObtain.optInt("failed_resume_need_wifi", 1) == 1) {
                            z6 = true;
                            i4 = 0;
                        } else {
                            i4 = 0;
                            z6 = false;
                        }
                        if (downloadSettingObtain.optInt("failed_resume_need_wait_wifi", i4) != 1) {
                            z7 = false;
                        }
                        if (!z && z6 && z7) {
                            if (this.mWaitingWifiTasks == null) {
                                this.mWaitingWifiTasks = new ArrayList();
                            }
                            int id = downloadInfo.getId();
                            if (!this.mWaitingWifiTasks.contains(Integer.valueOf(id))) {
                                this.mWaitingWifiTasks.add(Integer.valueOf(id));
                            }
                            downloadInfo.setOnlyWifi(true);
                            RetryScheduler.getInstance().tryStartScheduleRetry(downloadInfo);
                            z5 = false;
                            i3 = 2;
                        } else {
                            AppDownloadUtils.createDownloadTask(downloadInfo, true, z6);
                            downloadInfo.setLastFailedResumeTime(jCurrentTimeMillis);
                            downloadInfo.setFailedResumeCount(downloadInfo.getFailedResumeCount() + 1);
                            downloadInfo.updateSpData();
                            if (downloadInfo.isPauseReserveOnWifi() && z) {
                                downloadInfo.setDownloadFromReserveWifi(true);
                                IReserveWifiStatusListener reserveWifiStatusListener = AppDownloader.getInstance().getReserveWifiStatusListener();
                                if (reserveWifiStatusListener != null) {
                                    reserveWifiStatusListener.onStatusChanged(downloadInfo, 5, i);
                                }
                            }
                            z5 = true;
                            i3 = 1;
                        }
                    } else {
                        z5 = false;
                        i3 = 3;
                    }
                    if (AppInstallStatsReporter.isEnabled(downloadInfo.getMonitorScene())) {
                        StringBuilder sb19 = new StringBuilder();
                        StringBuilder sb20 = StringBuilderCache.get();
                        sb20.append(" downloadResumed:");
                        sb20.append(z5);
                        sb19.append(StringBuilderCache.release(sb20));
                        StringBuilder sb21 = StringBuilderCache.get();
                        sb21.append(" state:");
                        sb21.append(i3);
                        sb19.append(StringBuilderCache.release(sb21));
                        AppInstallStatsReporter.addStats(downloadInfo.getId(), "DefaultDownloadLaunchHandler_doLaunchResume2", sb19.toString());
                    }
                    if (Logger.debugScene(downloadInfo)) {
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("LaunchResume name = ");
                        sb22.append(downloadInfo.getTitle());
                        sb22.append(", canShowNotification = ");
                        sb22.append(z4);
                        sb22.append(", downloadResumed = ");
                        sb22.append(z5);
                        Logger.taskDebug("LaunchResume", downloadInfo, "doLaunchResume", StringBuilderCache.release(sb22));
                    }
                    IAppDownloadLaunchResumeListener appDownloadLaunchResumeListener = AppDownloader.getInstance().getAppDownloadLaunchResumeListener();
                    if (appDownloadLaunchResumeListener != null) {
                        appDownloadLaunchResumeListener.onResumeDownload(downloadInfo, z5);
                        return;
                    }
                    return;
                }
                return;
            }
            if (realStatus == -3) {
                if (!DownloadUtils.isFileDownloaded(downloadInfo, false, downloadInfo.getMd5())) {
                    return;
                }
                DownloadSetting downloadSettingObtain2 = DownloadSetting.obtain(downloadInfo.getId());
                if (AppDownloadUtils.isApkInstalled(context, downloadInfo)) {
                    return;
                }
                int iOptInt2 = downloadSettingObtain2.optInt("uninstall_resume_max_count", 0);
                double dOptDouble3 = downloadSettingObtain2.optDouble("uninstall_resume_max_hours", 72.0d);
                double dOptDouble4 = downloadSettingObtain2.optDouble("uninstall_resume_min_hours", 12.0d);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (downloadInfo.getUninstallResumeCount() < iOptInt2 && jCurrentTimeMillis2 - downloadInfo.getLastDownloadTime() < dOptDouble3 * 3600000.0d && jCurrentTimeMillis2 - downloadInfo.getLastUninstallResumeTime() > 3600000.0d * dOptDouble4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (Logger.debugScene(downloadInfo)) {
                    StringBuilder sb23 = StringBuilderCache.get();
                    sb23.append("UninstallResume, name = ");
                    sb23.append(downloadInfo.getTitle());
                    sb23.append(", canShowNotification = ");
                    sb23.append(z2);
                    Logger.taskDebug("LaunchResume", downloadInfo, "doLaunchResume", StringBuilderCache.release(sb23));
                }
                if (!z2) {
                    return;
                }
                if (AppInstallStatsReporter.isEnabled(downloadInfo.getMonitorScene())) {
                    StringBuilder sb24 = new StringBuilder("SUCCESS");
                    StringBuilder sb25 = StringBuilderCache.get();
                    sb25.append(" name:");
                    sb25.append(downloadInfo.getName());
                    sb24.append(StringBuilderCache.release(sb25));
                    StringBuilder sb26 = StringBuilderCache.get();
                    sb26.append(" packagename:");
                    sb26.append(downloadInfo.getPackageName());
                    sb24.append(StringBuilderCache.release(sb26));
                    StringBuilder sb27 = StringBuilderCache.get();
                    sb27.append(" uninstallResumeCount:");
                    sb27.append(downloadInfo.getUninstallResumeCount());
                    sb24.append(StringBuilderCache.release(sb27));
                    StringBuilder sb28 = StringBuilderCache.get();
                    sb28.append(" lastDownloadTime:");
                    sb28.append(downloadInfo.getLastDownloadTime());
                    sb24.append(StringBuilderCache.release(sb28));
                    StringBuilder sb29 = StringBuilderCache.get();
                    sb29.append(" lastUninstallResumeTime:");
                    sb29.append(downloadInfo.getLastUninstallResumeTime());
                    sb24.append(StringBuilderCache.release(sb29));
                    StringBuilder sb30 = StringBuilderCache.get();
                    sb30.append(" uninstallResumeMaxCount:");
                    sb30.append(iOptInt2);
                    sb24.append(StringBuilderCache.release(sb30));
                    StringBuilder sb31 = StringBuilderCache.get();
                    sb31.append(" uninstallResumeMaxHours:");
                    sb31.append(dOptDouble3);
                    sb24.append(StringBuilderCache.release(sb31));
                    StringBuilder sb32 = StringBuilderCache.get();
                    sb32.append(" uninstallResumeMinHours:");
                    sb32.append(dOptDouble4);
                    sb24.append(StringBuilderCache.release(sb32));
                    StringBuilder sb33 = StringBuilderCache.get();
                    sb33.append(" curBytes:");
                    sb33.append(downloadInfo.getCurBytes());
                    sb24.append(StringBuilderCache.release(sb33));
                    StringBuilder sb34 = StringBuilderCache.get();
                    sb34.append(" totalBytes:");
                    sb34.append(downloadInfo.getTotalBytes());
                    sb24.append(StringBuilderCache.release(sb34));
                    StringBuilder sb35 = StringBuilderCache.get();
                    sb35.append(" pauseReserveOnWifi:");
                    sb35.append(downloadInfo.isPauseReserveOnWifi());
                    sb24.append(StringBuilderCache.release(sb35));
                    StringBuilder sb36 = StringBuilderCache.get();
                    sb36.append(" downloaded:");
                    sb36.append(downloadInfo.isDownloaded());
                    sb24.append(StringBuilderCache.release(sb36));
                    AppInstallStatsReporter.addStats(downloadInfo.getId(), "DefaultDownloadLaunchHandler_doLaunchResume3", sb24.toString());
                }
                AbsNotificationItem notificationItem = DownloadNotificationManager.getInstance().getNotificationItem(downloadInfo.getId());
                if (notificationItem == null) {
                    z3 = false;
                    notificationItem = new AppNotificationItem(context, downloadInfo.getId(), downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
                    DownloadNotificationManager.getInstance().addNotification(notificationItem);
                } else {
                    z3 = false;
                    notificationItem.updateNotificationItem(downloadInfo);
                }
                notificationItem.setTotalBytes(downloadInfo.getTotalBytes());
                notificationItem.setCurBytes(downloadInfo.getTotalBytes());
                notificationItem.refreshStatus(downloadInfo.getStatus(), null, z3, z3);
                downloadInfo.setLastUninstallResumeTime(jCurrentTimeMillis2);
                downloadInfo.setUninstallResumeCount(downloadInfo.getUninstallResumeCount() + 1);
                downloadInfo.updateSpData();
                return;
            }
            if (realStatus != -2) {
                return;
            }
            if (downloadInfo.isPauseReserveOnWifi()) {
                if (z) {
                    AppDownloadUtils.createDownloadTask(downloadInfo, true, true);
                    downloadInfo.updateSpData();
                    downloadInfo.setDownloadFromReserveWifi(true);
                    IAppDownloadLaunchResumeListener appDownloadLaunchResumeListener2 = AppDownloader.getInstance().getAppDownloadLaunchResumeListener();
                    if (appDownloadLaunchResumeListener2 != null) {
                        appDownloadLaunchResumeListener2.onResumeDownload(downloadInfo, true);
                    }
                    IReserveWifiStatusListener reserveWifiStatusListener2 = AppDownloader.getInstance().getReserveWifiStatusListener();
                    if (reserveWifiStatusListener2 != null) {
                        reserveWifiStatusListener2.onStatusChanged(downloadInfo, 5, i);
                    }
                    if (AppInstallStatsReporter.isEnabled(downloadInfo.getMonitorScene())) {
                        StringBuilder sb37 = new StringBuilder("PAUSED");
                        StringBuilder sb38 = StringBuilderCache.get();
                        sb38.append(" name:");
                        sb38.append(downloadInfo.getName());
                        sb37.append(StringBuilderCache.release(sb38));
                        StringBuilder sb39 = StringBuilderCache.get();
                        sb39.append(" packagename:");
                        sb39.append(downloadInfo.getPackageName());
                        sb37.append(StringBuilderCache.release(sb39));
                        StringBuilder sb40 = StringBuilderCache.get();
                        sb40.append(" uninstallResumeCount:");
                        sb40.append(downloadInfo.getUninstallResumeCount());
                        sb37.append(StringBuilderCache.release(sb40));
                        StringBuilder sb41 = StringBuilderCache.get();
                        sb41.append(" lastDownloadTime:");
                        sb41.append(downloadInfo.getLastDownloadTime());
                        sb37.append(StringBuilderCache.release(sb41));
                        StringBuilder sb42 = StringBuilderCache.get();
                        sb42.append(" lastUninstallResumeTime:");
                        sb42.append(downloadInfo.getLastUninstallResumeTime());
                        sb37.append(StringBuilderCache.release(sb42));
                        StringBuilder sb43 = StringBuilderCache.get();
                        sb43.append(" curBytes:");
                        sb43.append(downloadInfo.getCurBytes());
                        sb37.append(StringBuilderCache.release(sb43));
                        StringBuilder sb44 = StringBuilderCache.get();
                        sb44.append(" totalBytes:");
                        sb44.append(downloadInfo.getTotalBytes());
                        sb37.append(StringBuilderCache.release(sb44));
                        StringBuilder sb45 = StringBuilderCache.get();
                        sb45.append(" pauseReserveOnWifi:");
                        sb45.append(downloadInfo.isPauseReserveOnWifi());
                        sb37.append(StringBuilderCache.release(sb45));
                        StringBuilder sb46 = StringBuilderCache.get();
                        sb46.append(" downloaded:");
                        sb46.append(downloadInfo.isDownloaded());
                        sb37.append(StringBuilderCache.release(sb46));
                        StringBuilder sb47 = StringBuilderCache.get();
                        sb47.append(" isWifi:");
                        sb47.append(z);
                        sb37.append(StringBuilderCache.release(sb47));
                        AppInstallStatsReporter.addStats(downloadInfo.getId(), "DefaultDownloadLaunchHandler_doLaunchResume4", sb37.toString());
                    }
                    i2 = 1;
                } else {
                    if (this.mWaitingWifiTasks == null) {
                        this.mWaitingWifiTasks = new ArrayList();
                    }
                    int id2 = downloadInfo.getId();
                    if (!this.mWaitingWifiTasks.contains(Integer.valueOf(id2))) {
                        this.mWaitingWifiTasks.add(Integer.valueOf(id2));
                    }
                    RetryScheduler.getInstance().tryStartScheduleRetry(downloadInfo);
                    notifyInPausedResume(downloadInfo, context);
                    i2 = 2;
                }
            } else {
                notifyInPausedResume(downloadInfo, context);
                i2 = 3;
            }
            if (!AppInstallStatsReporter.isEnabled(downloadInfo.getMonitorScene())) {
                return;
            }
            StringBuilder sb48 = new StringBuilder();
            StringBuilder sb49 = StringBuilderCache.get();
            sb49.append(" state:");
            sb49.append(i2);
            sb48.append(StringBuilderCache.release(sb49));
            AppInstallStatsReporter.addStats(downloadInfo.getId(), "DefaultDownloadLaunchHandler_doLaunchResume5", sb48.toString());
        }
    }
}
