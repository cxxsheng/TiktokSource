package com.ss.android.ugc.aweme.live.livehostimpl;

import X.AbstractBinderC454560HlL;
import X.C454570HlM;
import X.C624702Pa;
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
import com.GlobalProxyLancet;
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
public final class RecordService extends Service {
    public static final C454570HlM Companion = new Object() { // from class: X.0HlM
    };
    public NotificationManager mNotificationManager;
    public AbstractBinderC454560HlL mService;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_ugc_aweme_live_livehostimpl_RecordService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_ugc_aweme_live_livehostimpl_RecordService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_ss_android_ugc_aweme_live_livehostimpl_RecordService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_ugc_aweme_live_livehostimpl_RecordService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(true);
        super.onDestroy();
        AbstractBinderC454560HlL abstractBinderC454560HlL = this.mService;
        if (abstractBinderC454560HlL != null) {
            abstractBinderC454560HlL.onDestroy();
        }
        AbstractBinderC454560HlL abstractBinderC454560HlL2 = this.mService;
        if (abstractBinderC454560HlL2 != null) {
            abstractBinderC454560HlL2.unBindService(this);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        NotificationManager notificationManager;
        super.onCreate();
        Object systemService = getSystemService("notification");
        AbstractBinderC454560HlL abstractBinderC454560HlL = null;
        if (systemService instanceof NotificationManager) {
            notificationManager = (NotificationManager) systemService;
        } else {
            notificationManager = null;
        }
        this.mNotificationManager = notificationManager;
        startForeground(R.id.o8__res_0x7f0a6550, buildNotification(this));
        Object objLJIIIZ = C624702Pa.LJIIIZ("com.bytedance.android.livesdk.chatroom.record.RecordServiceImpl", new Object[0]);
        if (objLJIIIZ instanceof AbstractBinderC454560HlL) {
            abstractBinderC454560HlL = (AbstractBinderC454560HlL) objLJIIIZ;
        }
        this.mService = abstractBinderC454560HlL;
        if (abstractBinderC454560HlL != null) {
            abstractBinderC454560HlL.bindService(this);
        }
        AbstractBinderC454560HlL abstractBinderC454560HlL2 = this.mService;
        if (abstractBinderC454560HlL2 != null) {
            abstractBinderC454560HlL2.onCreate();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mService;
    }

    private final Notification buildNotification(Context context) {
        NotificationCompat.Builder builder;
        NotificationManager notificationManager;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && ((notificationManager = this.mNotificationManager) == null || notificationManager.getNotificationChannel("RecordService.notification") == null)) {
            String string = getString(R.string.__res_0x7f11532d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            NotificationChannel notificationChannel = new NotificationChannel("RecordService.notification", string, 3);
            notificationChannel.enableVibration(false);
            NotificationManager notificationManager2 = this.mNotificationManager;
            if (notificationManager2 != null) {
                notificationManager2.createNotificationChannel(notificationChannel);
            }
        }
        PendingIntent immutablePendingIntent = getImmutablePendingIntent(context, new Intent(), 134217728);
        if (i >= 26) {
            builder = new NotificationCompat.Builder(context, "RecordService.notification");
        } else {
            builder = new NotificationCompat.Builder(context);
        }
        builder.setContentTitle(getString(R.string.__res_0x7f11532d));
        builder.setSmallIcon(R.drawable.icon);
        builder.setOngoing(true);
        builder.setWhen(System.currentTimeMillis());
        builder.setContentIntent(immutablePendingIntent);
        builder.setCategory("service");
        builder.setOnlyAlertOnce(true);
        builder.setAutoCancel(true);
        builder.setOngoing(true);
        builder.setVisibility(1);
        Notification notificationBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public static void com_ss_android_ugc_aweme_live_livehostimpl_RecordService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(RecordService recordService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        recordService.com_ss_android_ugc_aweme_live_livehostimpl_RecordService__attachBaseContext$___twin___(context);
    }

    private final PendingIntent getImmutablePendingIntent(Context context, Intent intent, int i) {
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent, i | 67108864);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
    }

    public static int com_ss_android_ugc_aweme_live_livehostimpl_RecordService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(RecordService recordService, Intent intent, int i, int i2) {
        int iCom_ss_android_ugc_aweme_live_livehostimpl_RecordService__onStartCommand$___twin___ = recordService.com_ss_android_ugc_aweme_live_livehostimpl_RecordService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(RecordService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(RecordService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(RecordService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_ugc_aweme_live_livehostimpl_RecordService__onStartCommand$___twin___;
    }
}
