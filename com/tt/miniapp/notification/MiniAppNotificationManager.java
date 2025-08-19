package com.tt.miniapp.notification;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.IDCreator;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes35.dex */
public class MiniAppNotificationManager {

    public static class NotificationEntity {
        public final Notification mNotification;
        public final int mNotificationId;

        public Notification getNotification() {
            return this.mNotification;
        }

        public int getNotificationId() {
            return this.mNotificationId;
        }

        public NotificationEntity(int i, Notification notification) {
            this.mNotificationId = i;
            this.mNotification = notification;
        }
    }

    public static boolean enable() {
        return ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getPayEnable();
    }

    public static void stopMiniAppServiceForeground() {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        ProcessMonitor processMonitorWithProcessName = ProcessManager.getProcessMonitorWithProcessName(ProcessUtils.getCurProcessName(hostApplication));
        if (processMonitorWithProcessName == null) {
            return;
        }
        Intent intent = new Intent(hostApplication, processMonitorWithProcessName.service);
        intent.putExtra(MiPushCommandMessage.KEY_COMMAND, "stopForeground");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(hostApplication, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.no.min44", "stomiappserfor3", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppNotificationManager", "stopMiniAppServiceForeground", e);
        }
    }

    public static NotificationEntity createPayNotification() {
        NotificationManager notificationManager;
        NotificationCompat.Builder builder;
        int i;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (ProcessUtils.isMainProcess(hostApplication) || (notificationManager = (NotificationManager) hostApplication.getSystemService("notification")) == null) {
            return null;
        }
        if (!isNotificationSettingsOpen(hostApplication)) {
            BdpLogger.i("MiniAppNotificationManager", "notification disable");
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                builder = new NotificationCompat.Builder(hostApplication, "miniAppPay");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.no.min44", "cpaynot2", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("MiniAppNotificationManager", "createPayNotification", th);
                builder = new NotificationCompat.Builder(hostApplication);
            }
        } else {
            builder = new NotificationCompat.Builder(hostApplication);
        }
        String appId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
        if (!"1128".equals(appId) && !"2329".equals(appId) && !"8663".equals(appId) && !"1112".equals(appId)) {
            i = R.drawable.microapp_i_pay_notification_icon;
        } else {
            i = R.drawable.__res_0x7f0800f6;
        }
        builder.setContentTitle(hostApplication.getString(R.string.__res_0x7f115a4c));
        builder.setContentText(hostApplication.getString(R.string.__res_0x7f115a9b));
        NotificationCompat.Builder builder2 = builder;
        builder2.setSmallIcon(i);
        builder2.setDefaults(-1);
        builder2.setAutoCancel(false);
        Notification notificationBuild = builder.build();
        notificationBuild.flags = notificationBuild.flags | 2 | 32 | 64;
        int iCreate = IDCreator.create();
        notificationManager.notify(iCreate, notificationBuild);
        startMiniAppServiceForeground(iCreate, notificationBuild);
        return new NotificationEntity(iCreate, notificationBuild);
    }

    public static boolean isNotificationSettingsOpen(Context context) {
        try {
            return NotificationManagerCompat.from(context).areNotificationsEnabled();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.no.min44", "isnot2set1op", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public static void cancelPayNotification(NotificationEntity notificationEntity) {
        if (notificationEntity == null) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(notificationEntity.mNotificationId);
        }
        stopMiniAppServiceForeground();
    }

    public static void init(Context context) {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT < 26 || (notificationManager = (NotificationManager) context.getSystemService("notification")) == null) {
            return;
        }
        String string = context.getString(R.string.__res_0x7f115a4c);
        String string2 = context.getString(R.string.__res_0x7f115b38);
        NotificationChannel notificationChannel = new NotificationChannel("miniAppPay", string, 4);
        notificationChannel.setDescription(string2);
        notificationChannel.enableLights(false);
        notificationChannel.enableVibration(false);
        if (enable()) {
            try {
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.no.min44", "in", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.logOrThrow("MiniAppNotificationManager", "init", th);
            }
        }
    }

    public static void startMiniAppServiceForeground(int i, Notification notification) {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        ProcessMonitor processMonitorWithProcessName = ProcessManager.getProcessMonitorWithProcessName(ProcessUtils.getCurProcessName(hostApplication));
        if (processMonitorWithProcessName == null) {
            return;
        }
        Intent intent = new Intent(hostApplication, processMonitorWithProcessName.service);
        intent.putExtra(MiPushCommandMessage.KEY_COMMAND, "startForeground");
        intent.putExtra("foregroundNotificationId", i);
        intent.putExtra("foregroundNotification", notification);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(hostApplication, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.no.min44", "stmiappserfor3", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppNotificationManager", "startMiniAppServiceForeground", e);
        }
    }
}
