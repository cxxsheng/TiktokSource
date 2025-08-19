package com.ss.android.ugc.awemepushlib.mediaguide;

import X.C0I1O;
import X.C15L3;
import X.C21683419mn;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.IBinder;
import android.service.notification.StatusBarNotification;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.core.app.NotificationCompat;
import androidx.media.app.NotificationCompat$MediaStyle;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.awemepushapi.settings.PushMediaGuideExperiment;
import com.ss.android.ugc.awemepushlib.interaction.PushReportService;
import com.ss.android.ugc.awemepushlib.mediaguide.MediaGuidePlayerService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.security.SecureRandom;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MediaGuidePlayerService extends Service {
    public MediaSessionCompat a;
    public C21683419mn b;
    public final TransmitHandler c;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    public MediaGuidePlayerService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MediaGuidePlayerService_<init>_handler");
        this.c = transmitHandler;
    }

    public final PendingIntent LIZ() {
        Intent intent = new Intent(this, (Class<?>) MediaGuidePlayerService.class);
        intent.setAction("action_media_guide_delete_notification");
        PendingIntent service = PendingIntent.getService(this, new SecureRandom().nextInt(), intent, 67108864);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return service;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", "onDestroy");
        QmiHandler.removeCallbacksAndMessages2(this.c, null);
        if (Build.VERSION.SDK_INT > 26) {
            ((NotificationManager) getSystemService(NotificationManager.class)).cancelAll();
        }
        C21683419mn c21683419mn = this.b;
        if (c21683419mn != null) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this, c21683419mn);
        }
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [X.19mn, android.content.BroadcastReceiver] */
    @Override // android.app.Service
    public final void onCreate() throws Exception {
        super.onCreate();
        this.a = new MediaSessionCompat(this, "MediaGuidePlayerService");
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            StatusBarNotification[] activeNotifications = ((NotificationManager) getSystemService(NotificationManager.class)).getActiveNotifications();
            Intrinsics.checkNotNull(activeNotifications);
            if (activeNotifications.length == 0) {
                ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("general_media_player", "媒体播放通知", 3));
                PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this, new SecureRandom().nextInt(), new Intent(this, (Class<?>) MediaGuideActivity.class), 67108864);
                Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
                NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "general_media_player");
                builder.setContentTitle(PushMediaGuideExperiment.LIZ().LJII());
                String strLIZIZ = PushMediaGuideExperiment.LIZ().LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = C15L3.LIZ[C15L3.LIZIZ];
                }
                builder.setContentText(strLIZIZ);
                builder.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                builder.setDeleteIntent(LIZ());
                builder.setSmallIcon(R.drawable.status_icon);
                builder.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f0851bf));
                builder.addAction(R.drawable.__res_0x7f0851c0, "place", pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                builder.addAction(R.drawable.__res_0x7f0851c0, "place", pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                builder.addAction(R.drawable.__res_0x7f0851c0, "place", pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                builder.addAction(R.drawable.__res_0x7f082f5d, "cancel", LIZ());
                builder.addAction(R.drawable.__res_0x7f082cbf, "setting", pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                NotificationCompat$MediaStyle notificationCompat$MediaStyle = new NotificationCompat$MediaStyle();
                MediaSessionCompat mediaSessionCompat = this.a;
                if (mediaSessionCompat == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("session");
                    mediaSessionCompat = null;
                }
                notificationCompat$MediaStyle.setMediaSession(mediaSessionCompat.getSessionToken());
                builder.setStyle(notificationCompat$MediaStyle);
                Notification notificationBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                if (i >= 34) {
                    startForeground(new SecureRandom().nextInt(), notificationBuild, 2);
                } else {
                    startForeground(new SecureRandom().nextInt(), notificationBuild);
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                ?? r2 = new BroadcastReceiver() { // from class: X.19mn
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(context, intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(Context context, Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        final MediaGuidePlayerService mediaGuidePlayerService = this.LIZ;
                        mediaGuidePlayerService.getClass();
                        CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", "notifyNotificationCancel");
                        mediaGuidePlayerService.c.postDelayed(new Runnable() { // from class: X.15Kz
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", "realNotifyNotificationCancel");
                                String[] strArr = C15L3.LIZ;
                                PushReportService.LIZ().reportDialogEvent("status_bar", "notification", "cancel", String.valueOf(C15L3.LIZIZ), "play_background", C15L3.LIZIZ());
                                mediaGuidePlayerService.stopSelf();
                            }
                        }, PushMediaGuideExperiment.LIZ().LJI() * 1000);
                    }
                };
                this.b = r2;
                if (i >= 33) {
                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, r2, intentFilter, 1);
                } else {
                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, r2, intentFilter);
                }
                CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", "notifyNotificationShow");
                String[] strArr = C15L3.LIZ;
                PushReportService.LIZ().reportDialogEvent("status_bar", "notification", "show", String.valueOf(C15L3.LIZIZ), "play_background", C15L3.LIZIZ());
                C0I1O.LIZ().storeInt("media_guide_total_show_count", C0I1O.LIZ().getInt("media_guide_total_show_count", 0) + 1);
                C0I1O.LIZ().storeLong("media_guide_last_show_time", System.currentTimeMillis());
            }
        }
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
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (intent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action = ");
            sb.append(intent.getAction());
            CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", StringBuilderCache.release(sb));
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -1759053160) {
                    if (iHashCode == 851223305 && action.equals("action_media_guide_open_notification_settings")) {
                        CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", "notifyNotificationClick");
                        String[] strArr = C15L3.LIZ;
                        PushReportService.LIZ().reportDialogEvent("status_bar", "notification", "click", String.valueOf(C15L3.LIZIZ), "play_background", C15L3.LIZIZ());
                        stopSelf();
                    }
                } else if (action.equals("action_media_guide_delete_notification")) {
                    CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", "notifyNotificationClose");
                    String[] strArr2 = C15L3.LIZ;
                    PushReportService.LIZ().reportDialogEvent("status_bar", "notification", "close", String.valueOf(C15L3.LIZIZ), "play_background", C15L3.LIZIZ());
                    stopSelf();
                }
            }
        }
        CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", "on Start command");
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(MediaGuidePlayerService.class.getName())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(MediaGuidePlayerService.class.getName());
            sb2.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
            return 2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(MediaGuidePlayerService.class.getName());
        sb3.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb3));
        return 2;
    }
}
