package com.bytedance.novel.audio.notification.session;

import O.O;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaBrowserCompat;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media.MediaBrowserServiceCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.NovelNotificationService;
import com.bytedance.novel.OpenNovelUtils;
import com.bytedance.novel.open_novel_api.service.INovelNotificationService;
import com.bytedance.novel.open_novel_api.service.LogLevel;
import com.bytedance.novel.open_novel_api.service.NovelHostManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.settings.Target34AdaptionSettings;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class MediaSessionService extends MediaBrowserServiceCompat {
    public static final Companion Companion = new Companion(0);
    public static int g = -1;
    public static Notification h;

    @Override // androidx.media.MediaBrowserServiceCompat
    public final MediaBrowserServiceCompat.BrowserRoot onGetRoot(String clientPackageName, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(clientPackageName, "clientPackageName");
        return null;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final Notification getInitNotification() {
            return MediaSessionService.h;
        }

        public final int getInitNotificationId() {
            return MediaSessionService.g;
        }

        public Companion() {
        }

        public final void setInitNotification(Notification notification) {
            MediaSessionService.h = notification;
        }

        public final void setInitNotificationId(int i) {
            MediaSessionService.g = i;
        }

        public static void LIZ(Service service, int i, Notification notification) {
            boolean z;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 33) {
                OpenNovelUtils.LIZ.getClass();
                if (!OpenNovelUtils.LIZ()) {
                    return;
                }
            }
            NotificationAdaptationHelper.INSTANCE.getClass();
            Target34AdaptionSettings target34AdaptionSettings = Target34AdaptionSettings.INSTANCE;
            if (i2 < 34) {
                z = true;
            } else {
                z = false;
            }
            if (target34AdaptionSettings.applyRule("old_foreground_api", z)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartForegroundTarget34Lancet_startForeground(service, i, notification);
            } else {
                service.startForeground(i, notification, 2);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        g = -1;
        h = null;
        stopForeground(true);
        NovelHostManager.LIZ.LJ("onDestroy.");
    }

    public static boolean LIZ() {
        OpenNovelUtils.LIZ.getClass();
        boolean zLIZ = OpenNovelUtils.LIZ();
        if (Build.VERSION.SDK_INT >= 33 && ((StringsKt__StringsJVMKt.equals(Build.BRAND, "xiaomi", true) || StringsKt__StringsJVMKt.equals(Build.MANUFACTURER, "xiaomi", true)) && !zLIZ)) {
            NovelHostManager novelHostManager = NovelHostManager.LIZ;
            if (novelHostManager.LIZIZ().LIZ()) {
                novelHostManager.LJ("[enableStartForeground] false");
                return false;
            }
        }
        NovelHostManager novelHostManager2 = NovelHostManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[enableStartForeground] true, notification permission:");
        sb.append(zLIZ);
        novelHostManager2.LJ(StringBuilderCache.release(sb));
        return true;
    }

    public final void LIZIZ() {
        NotificationManager notificationManager;
        NovelHostManager novelHostManager = NovelHostManager.LIZ;
        if (novelHostManager.LIZIZ().LIZIZ() && Build.VERSION.SDK_INT >= 26) {
            novelHostManager.LJ("[tryCreateNotificationChannel]");
            Object systemService = getSystemService((Class<Object>) NotificationManager.class);
            if (systemService instanceof NotificationManager) {
                notificationManager = (NotificationManager) systemService;
            } else {
                notificationManager = null;
            }
            if (notificationManager != null && notificationManager.getNotificationChannel("AWE_MEDIA_PLAY_SERVICE_NOVEL_AUDIO") != null) {
                return;
            }
            NotificationChannel notificationChannel = new NotificationChannel("AWE_MEDIA_PLAY_SERVICE_NOVEL_AUDIO", "媒体播放服务", 2);
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(null);
            notificationChannel.setDescription("AWE_MEDIA_PLAY_SERVICE_NOVEL_AUDIO");
            notificationChannel.setLockscreenVisibility(1);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public final void onCreate() {
        INovelNotificationService iNovelNotificationServiceLIZIZ;
        Boolean boolValueOf;
        super.onCreate();
        Notification notification = h;
        if (g >= 0 && notification != null) {
            try {
                NovelHostManager novelHostManager = NovelHostManager.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreate. startForeground() invoke before,   notification id is : ");
                sb.append(g);
                sb.append("  ---   notification is null ? = ");
                sb.append(false);
                novelHostManager.LJ(StringBuilderCache.release(sb));
                Companion companion = Companion;
                int i = g;
                companion.getClass();
                Companion.LIZ(this, i, notification);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCreate. startForeground() invoke after,   notification id is : ");
                sb2.append(g);
                sb2.append("  ---   notification is null ? = ");
                sb2.append(false);
                novelHostManager.LJ(StringBuilderCache.release(sb2));
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.nov.au.no.ses.med28", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                NovelHostManager novelHostManager2 = NovelHostManager.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onCreate. startForeground() invoke exception,   notification id is : ");
                sb3.append(g);
                sb3.append("  ---   notification is null ? = ");
                sb3.append(false);
                novelHostManager2.LJ(StringBuilderCache.release(sb3));
                return;
            }
        }
        NovelHostManager novelHostManager3 = NovelHostManager.LIZ;
        novelHostManager3.LJ("onCreate. startForeground() default and stop it");
        try {
            LIZIZ();
            if (LIZ()) {
                Companion companion2 = Companion;
                int iLIZ = novelHostManager3.LIZ("awe_player_service_notification_base_id");
                NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), "AWE_MEDIA_PLAY_SERVICE_NOVEL_AUDIO");
                builder.setSmallIcon(novelHostManager3.LIZ("novel_audio_common_feed_icon_media_notification"));
                Notification notificationBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                companion2.getClass();
                Companion.LIZ(this, iLIZ, notificationBuild);
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelNotificationService.class, false);
                if (serviceFromMap != null) {
                    iNovelNotificationServiceLIZIZ = (INovelNotificationService) serviceFromMap;
                } else {
                    iNovelNotificationServiceLIZIZ = NovelNotificationService.LIZIZ();
                }
                if (iNovelNotificationServiceLIZIZ == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(iNovelNotificationServiceLIZIZ.LIZ());
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    stopForeground(true);
                }
            }
            stopSelf();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.nov.au.no.ses.med28", "oc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final class ForegroundController extends Binder {
        public final MediaSessionService a;

        public ForegroundController(MediaSessionService mService) {
            Intrinsics.checkNotNullParameter(mService, "mService");
            this.a = mService;
        }

        public final void stopForeground(boolean z) {
            try {
                this.a.stopForeground(z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.nov.au.no.ses.med29", "stofor3", "java/lang/Throwable", ProfileManager.VERSION);
                NovelHostManager novelHostManager = NovelHostManager.LIZ;
                String message = O.C("stopForeground() ", th.getMessage());
                Intrinsics.checkNotNullParameter(message, "message");
                novelHostManager.LIZLLL(LogLevel.ERROR, "NovelSDKMediaSessionService", message);
            }
            NovelHostManager.LIZ.LJ("stopForeground.");
        }

        public final void startForeground(int i, Notification notification) {
            Intrinsics.checkNotNullParameter(notification, "notification");
            try {
                Companion companion = MediaSessionService.Companion;
                MediaSessionService mediaSessionService = this.a;
                companion.getClass();
                Companion.LIZ(mediaSessionService, i, notification);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.nov.au.no.ses.med29", "stfor3", "java/lang/Throwable", ProfileManager.VERSION);
                NovelHostManager novelHostManager = NovelHostManager.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startForeground() ");
                sb.append(th.getMessage());
                String message = StringBuilderCache.release(sb);
                novelHostManager.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
                novelHostManager.LIZLLL(LogLevel.ERROR, "NovelSDKMediaSessionService", message);
            }
            NovelHostManager.LIZ.LJ("startForeground(). notificationID is " + i);
        }
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public final IBinder onBind(Intent intent) {
        NovelHostManager.LIZ.LJ("onBind.");
        return new ForegroundController(this);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        NovelHostManager.LIZ.LJ("onUnbind.");
        return super.onUnbind(intent);
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public final void onLoadChildren(String parentId, MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result) {
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Intrinsics.checkNotNullParameter(result, "result");
        result.sendResult(null);
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        Intent intent2 = new Intent("novel.audio.mediasession.common.intent.filter.AWE_MEDIA_SESSION_BROADCAST");
        intent2.putExtra("EXTRA_MEDIA_BUTTON_DATA", intent);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent2);
        NovelHostManager.LIZ.LJ("dispatch intent.");
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(MediaSessionService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(MediaSessionService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(MediaSessionService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
