package com.bytedance.android.xrtc.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.xrtc.ab.XrFix14NotificationANRExp;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CallingNotificationService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    static {
        new Object() { // from class: X.0Hl3
        };
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        stopForeground(true);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        String stringExtra;
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (intent == null || (stringExtra = intent.getStringExtra("userName")) == null) {
            stringExtra = "";
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(getBaseContext());
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("channel_id_rtc");
            if (notificationChannel != null) {
                if (Intrinsics.areEqual("视频通话通知", notificationChannel.getName())) {
                    notificationManager.deleteNotificationChannel("channel_id_rtc");
                    notificationManager.createNotificationChannel(new NotificationChannel("channel_id_rtc", "通话中提示", 2));
                }
                builder.setChannelId("channel_id_rtc");
            } else {
                notificationManager.createNotificationChannel(new NotificationChannel("channel_id_rtc", "通话中提示", 2));
                builder.setChannelId("channel_id_rtc");
            }
        }
        builder.setTicker(stringExtra);
        builder.setContentTitle(stringExtra);
        builder.setContentText("通话中，单击查看");
        builder.setAutoCancel(false);
        builder.setWhen(System.currentTimeMillis());
        builder.setOngoing(true);
        builder.setVisibility(1);
        builder.setSmallIcon(R.drawable.__res_0x7f08019b);
        Notification notificationBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        notificationBuild.flags = 32;
        Intent intent2 = new Intent();
        intent2.setAction("rtc_notify_receiver_action");
        notificationBuild.contentIntent = PendingIntent.getBroadcast(getBaseContext(), 1, intent2, 201326592);
        if (((Boolean) XrFix14NotificationANRExp.LIZ.getValue()).booleanValue() && i3 >= 34) {
            startForeground(110, notificationBuild, 194);
        } else {
            startForeground(110, notificationBuild);
        }
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(CallingNotificationService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(CallingNotificationService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(CallingNotificationService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
