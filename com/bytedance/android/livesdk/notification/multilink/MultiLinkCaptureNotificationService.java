package com.bytedance.android.livesdk.notification.multilink;

import X.C1621630sBy;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.utils.SDKVersionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class MultiLinkCaptureNotificationService extends Service {
    public static final /* synthetic */ int c = 0;
    public NotificationManager a;
    public Notification b;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ALogger.d("MultiLinkCaptureNotificationService", "onDestroy");
        LIZ();
    }

    public final void LIZ() {
        ALogger.d("MultiLinkCaptureNotificationService", "hideNotification");
        try {
            if (Build.VERSION.SDK_INT < 30) {
                startForeground(318, new NotificationCompat.Builder(this, "multi_link_capture_notify_channel").build());
            } else {
                startForeground(318, new NotificationCompat.Builder(this, "multi_link_capture_notify_channel").build(), 128);
            }
            stopForeground(true);
            NotificationManagerCompat.from(this).cancel(318);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.no.mul3.mul51", "hinot2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        ALogger.d("MultiLinkCaptureNotificationService", "onCreate");
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.a = (NotificationManager) systemService;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("multi_link_capture_notify_channel", "multi_link_capture_channel", 3);
            notificationChannel.setDescription("multi_link_capture_notification");
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setLockscreenVisibility(1);
            NotificationManager notificationManager = this.a;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        if (i >= 30) {
            startForeground(318, new NotificationCompat.Builder(this, "multi_link_capture_notify_channel").build(), 128);
        } else {
            startForeground(318, new NotificationCompat.Builder(this, "multi_link_capture_notify_channel").build());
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
    public final int onStartCommand(final Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.notification.multilink.MultiLinkCaptureNotificationService.onStartCommand.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String action;
                int i3;
                boolean z;
                int i4;
                MultiLinkCaptureNotificationService multiLinkCaptureNotificationService = MultiLinkCaptureNotificationService.this;
                if (multiLinkCaptureNotificationService.b == null) {
                    multiLinkCaptureNotificationService.b = new NotificationCompat.Builder(multiLinkCaptureNotificationService, "multi_link_capture_notify_channel").build();
                }
                MultiLinkCaptureNotificationService multiLinkCaptureNotificationService2 = MultiLinkCaptureNotificationService.this;
                Notification notification = multiLinkCaptureNotificationService2.b;
                if (notification != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        multiLinkCaptureNotificationService2.startForeground(318, notification, 128);
                    } else {
                        multiLinkCaptureNotificationService2.startForeground(318, notification);
                    }
                }
                Intent intent2 = intent;
                if (intent2 != null && (action = intent2.getAction()) != null) {
                    MultiLinkCaptureNotificationService multiLinkCaptureNotificationService3 = MultiLinkCaptureNotificationService.this;
                    if (Intrinsics.areEqual(action, "com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.audio_action.SHOW")) {
                        multiLinkCaptureNotificationService3.getClass();
                        ALogger.d("MultiLinkCaptureNotificationService", "showNotification");
                        ActivityUtil activityUtil = ActivityUtil.LIZ;
                        String packageName = multiLinkCaptureNotificationService3.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        activityUtil.getClass();
                        Intent intentLIZ = ActivityUtil.LIZ(multiLinkCaptureNotificationService3, packageName);
                        if (intentLIZ != null) {
                            if (Build.VERSION.SDK_INT >= 31) {
                                i3 = 201326592;
                            } else {
                                i3 = 134217728;
                            }
                            PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(multiLinkCaptureNotificationService3, 0, intentLIZ, i3);
                            NotificationCompat.Builder builder = new NotificationCompat.Builder(multiLinkCaptureNotificationService3, "multi_link_capture_notify_channel");
                            String str = Build.MANUFACTURER;
                            if (!Intrinsics.areEqual(str, "OnePlus") && !Intrinsics.areEqual(str, "Google")) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                i4 = R.drawable.__res_0x7f08017f;
                            } else {
                                i4 = R.drawable.__res_0x7f08017b;
                            }
                            builder.setSmallIcon(i4);
                            builder.setPriority(1);
                            builder.setOngoing(true);
                            builder.setAutoCancel(true);
                            builder.setWhen(System.currentTimeMillis());
                            builder.setVisibility(1);
                            builder.setCategory("transport");
                            builder.setSound(null);
                            builder.setContentTitle(C1621630sBy.LJJIII(R.string.__res_0x7f1190d5));
                            builder.setContentText(C1621630sBy.LJJIII(R.string.__res_0x7f1190d4));
                            builder.setLargeIcon(BitmapFactory.decodeResource(multiLinkCaptureNotificationService3.getResources(), R.drawable.__res_0x7f08017b));
                            builder.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                            builder.setSound(null);
                            if (SDKVersionUtil.INSTANCE.isAboveJellyBeanMR1()) {
                                builder.setShowWhen(false);
                            }
                            Notification notificationBuild = builder.build();
                            multiLinkCaptureNotificationService3.b = notificationBuild;
                            if (notificationBuild != null) {
                                try {
                                    NotificationManagerCompat.from(multiLinkCaptureNotificationService3.getApplicationContext()).notify(318, notificationBuild);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.no.mul3.mul51", "snot2", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    } else if (Intrinsics.areEqual(action, "com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.audio_action.CANCEL")) {
                        multiLinkCaptureNotificationService3.LIZ();
                    }
                }
                return Unit.INSTANCE;
            }
        });
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(MultiLinkCaptureNotificationService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(MultiLinkCaptureNotificationService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(MultiLinkCaptureNotificationService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
