package com.ss.android.ugc.aweme.player.plugin.mediasession.common;

import X.BinderC2201301Ayr;
import X.C0HMA;
import X.C2194261AnV;
import X.C2201321Ayt;
import X.C2201361Ayx;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaBrowserCompat;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media.MediaBrowserServiceCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MediaSessionService extends MediaBrowserServiceCompat {
    public static int g = -1;
    public static Notification h;

    @Override // androidx.media.MediaBrowserServiceCompat
    public final MediaBrowserServiceCompat.BrowserRoot onGetRoot(String clientPackageName, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(clientPackageName, "clientPackageName");
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        g = -1;
        h = null;
        stopForeground(true);
        C2194261AnV.LIZIZ.LIZJ("MediaSessionService#onDestroy", null);
    }

    public final void LIZ() {
        NotificationManager notificationManager;
        if (((Boolean) NotificationChannelAb.LIZ.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 26) {
            C2201321Ayt c2201321Ayt = new C2201321Ayt();
            Object systemService = getSystemService((Class<Object>) NotificationManager.class);
            if (systemService instanceof NotificationManager) {
                notificationManager = (NotificationManager) systemService;
                if (notificationManager != null && notificationManager.getNotificationChannel(c2201321Ayt.LJFF) != null) {
                    return;
                }
            } else {
                notificationManager = null;
            }
            NotificationChannel notificationChannel = new NotificationChannel(c2201321Ayt.LJFF, c2201321Ayt.LIZLLL, 2);
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(null);
            notificationChannel.setDescription(c2201321Ayt.LJ);
            notificationChannel.setLockscreenVisibility(1);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public final void onCreate() throws JSONException {
        super.onCreate();
        Notification notification = h;
        if (g >= 0 && notification != null) {
            try {
                C2194261AnV c2194261AnV = C2194261AnV.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MediaSessionService#onCreate. startForeground() invoke before,   notification id is : ");
                sb.append(g);
                sb.append("  ---   notification is null ? = ");
                sb.append(false);
                c2194261AnV.LIZJ(StringBuilderCache.release(sb), null);
                C2201361Ayx.LIZ(this, g, notification);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MediaSessionService#onCreate. startForeground() invoke after,   notification id is : ");
                sb2.append(g);
                sb2.append("  ---   notification is null ? = ");
                sb2.append(false);
                c2194261AnV.LIZJ(StringBuilderCache.release(sb2), null);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.plu.med25.com.med28", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                C2194261AnV c2194261AnV2 = C2194261AnV.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("MediaSessionService#onCreate. startForeground() invoke exception,   notification id is : ");
                sb3.append(g);
                sb3.append("  ---   notification is null ? = ");
                sb3.append(false);
                c2194261AnV2.LIZIZ(StringBuilderCache.release(sb3), null, th);
                return;
            }
        }
        C2194261AnV.LIZIZ.LIZJ("MediaSessionService#onCreate. startForeground() default and stop it", null);
        try {
            LIZ();
            boolean zLIZ = C0HMA.LIZ();
            if (Build.VERSION.SDK_INT < 33 || ((!StringsKt__StringsJVMKt.equals(Build.BRAND, "xiaomi", true) && !StringsKt__StringsJVMKt.equals(Build.MANUFACTURER, "xiaomi", true)) || zLIZ)) {
                Notification notificationBuild = new NotificationCompat.Builder(AppContextManager.INSTANCE.getApplicationContext(), "AWE_MEDIA_PLAY_SERVICE").build();
                Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                C2201361Ayx.LIZ(this, R.id._0_res_0x7f0a0017, notificationBuild);
            }
            stopSelf();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pl.plu.med25.com.med28", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            C2194261AnV.LIZIZ.LIZIZ("MediaSessionService#onCreate. startForeground() default fail", null, th2);
        }
    }

    @Override // androidx.media.MediaBrowserServiceCompat, android.app.Service
    public final IBinder onBind(Intent intent) throws JSONException {
        C2194261AnV.LIZIZ.LIZJ("MediaSessionService#onBind", null);
        return new BinderC2201301Ayr(this);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) throws JSONException {
        C2194261AnV.LIZIZ.LIZJ("MediaSessionService#onUnbind", null);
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
    public final int onStartCommand(Intent intent, int i, int i2) throws JSONException {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        Intent intent2 = new Intent("player.plugin.mediasession.common.intent.filter.AWE_MEDIA_SESSION_BROADCAST");
        intent2.putExtra("EXTRA_MEDIA_BUTTON_DATA", intent);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent2);
        C2194261AnV.LIZIZ.LIZJ("MediaSessionService#dispatch intent", null);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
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
        return iOnStartCommand;
    }
}
