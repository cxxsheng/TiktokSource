package com.bytedance.ies.ugc.aweme.classroom.background.audio;

import X.BinderC2201641AzP;
import X.C1CFV;
import X.C2201561AzH;
import X.C2201581AzJ;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioConfig;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BackgroundAudioService extends Service {
    public static BinderC2201641AzP h;
    public final TransmitHandler a;
    public boolean b;
    public final BinderC2201641AzP c;
    public MediaControllerCompat d;
    public BackgroundAudioConfig e;
    public final C2201561AzH f;
    public final C2201581AzJ g;

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1AzJ] */
    public BackgroundAudioService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BackgroundAudioService_<init>_handler");
        this.a = transmitHandler;
        this.c = new BinderC2201641AzP(this);
        this.f = new C2201561AzH(this);
        this.g = new C1CFV() { // from class: X.1AzJ
            public PlaybackStateCompat d;

            @Override // X.C1CFV
            public final void LIZ(MediaMetadataCompat mediaMetadataCompat) {
                BackgroundAudioConfig.MediaNotificationConfig mediaNotificationConfig;
                BackgroundAudioService backgroundAudioService = this.e;
                if (backgroundAudioService.b && mediaMetadataCompat != null) {
                    C2201561AzH c2201561AzH = backgroundAudioService.f;
                    c2201561AzH.LIZIZ = mediaMetadataCompat;
                    Notification notificationLIZ = c2201561AzH.LIZ();
                    BackgroundAudioService backgroundAudioService2 = this.e;
                    BackgroundAudioConfig backgroundAudioConfig = backgroundAudioService2.e;
                    if (backgroundAudioConfig != null) {
                        mediaNotificationConfig = backgroundAudioConfig.LIZJ;
                    } else {
                        mediaNotificationConfig = null;
                    }
                    C2201571AzI.LIZ(backgroundAudioService2, mediaNotificationConfig, notificationLIZ);
                }
            }

            @Override // X.C1CFV
            public final void LIZIZ(PlaybackStateCompat playbackStateCompat) {
                Integer numValueOf;
                Integer numValueOf2;
                if (playbackStateCompat != null) {
                    this.e.f.LIZ = playbackStateCompat;
                }
                PlaybackStateCompat playbackStateCompat2 = this.d;
                BackgroundAudioConfig.MediaNotificationConfig mediaNotificationConfig = null;
                if (playbackStateCompat2 != null) {
                    numValueOf = Integer.valueOf(playbackStateCompat2.getState());
                } else {
                    numValueOf = null;
                }
                if (playbackStateCompat != null) {
                    numValueOf2 = Integer.valueOf(playbackStateCompat.getState());
                } else {
                    numValueOf2 = null;
                }
                if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    return;
                }
                this.d = playbackStateCompat;
                BackgroundAudioService backgroundAudioService = this.e;
                if (backgroundAudioService.b) {
                    C2201561AzH c2201561AzH = backgroundAudioService.f;
                    c2201561AzH.LIZ = playbackStateCompat;
                    Notification notificationLIZ = c2201561AzH.LIZ();
                    BackgroundAudioService backgroundAudioService2 = this.e;
                    BackgroundAudioConfig backgroundAudioConfig = backgroundAudioService2.e;
                    if (backgroundAudioConfig != null) {
                        mediaNotificationConfig = backgroundAudioConfig.LIZJ;
                    }
                    C2201571AzI.LIZ(backgroundAudioService2, mediaNotificationConfig, notificationLIZ);
                }
            }
        };
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        BinderC2201641AzP binderC2201641AzP = this.c;
        h = binderC2201641AzP;
        return binderC2201641AzP;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        h = null;
        this.d = null;
        return super.onUnbind(intent);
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
        this.a.post(new Runnable() { // from class: X.1AzL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Long lValueOf;
                String name;
                String className;
                Class<? extends Activity> cls;
                MediaControllerCompat mediaControllerCompat;
                AbstractC2201651AzQ abstractC2201651AzQLIZIZ;
                MediaControllerCompat mediaControllerCompat2;
                AbstractC2201651AzQ abstractC2201651AzQLIZIZ2;
                MediaControllerCompat mediaControllerCompat3;
                AbstractC2201651AzQ abstractC2201651AzQLIZIZ3;
                MediaControllerCompat mediaControllerCompat4;
                AbstractC2201651AzQ abstractC2201651AzQLIZIZ4;
                AbstractC2201651AzQ abstractC2201651AzQLIZIZ5;
                PlaybackStateCompat playbackStateCompatLIZ;
                BackgroundAudioService backgroundAudioService = this.a;
                Intent intent2 = intent;
                if (intent2 != null) {
                    MediaControllerCompat mediaControllerCompat5 = backgroundAudioService.d;
                    if (mediaControllerCompat5 != null && (playbackStateCompatLIZ = mediaControllerCompat5.LIZ()) != null) {
                        lValueOf = Long.valueOf(playbackStateCompatLIZ.getActions());
                    } else {
                        lValueOf = null;
                    }
                    switch (intent2.getIntExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", 0)) {
                        case 1:
                            MediaControllerCompat mediaControllerCompat6 = backgroundAudioService.d;
                            if (mediaControllerCompat6 != null && (abstractC2201651AzQLIZIZ5 = mediaControllerCompat6.LIZIZ()) != null) {
                                abstractC2201651AzQLIZIZ5.LIZ();
                            }
                            if (!backgroundAudioService.b) {
                                return;
                            }
                            backgroundAudioService.b = false;
                            backgroundAudioService.stopForeground(true);
                            return;
                        case 2:
                            BackgroundAudioConfig backgroundAudioConfig = backgroundAudioService.e;
                            if (backgroundAudioConfig != null && (cls = backgroundAudioConfig.LIZ) != null) {
                                name = cls.getName();
                            } else {
                                name = null;
                            }
                            Object systemService = backgroundAudioService.getSystemService("activity");
                            if (systemService != null) {
                                ActivityManager activityManager = (ActivityManager) systemService;
                                if (name != null) {
                                    List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
                                    Intrinsics.checkNotNullExpressionValue(appTasks, "activityManager.appTasks");
                                    for (ActivityManager.AppTask appTask : appTasks) {
                                        Intrinsics.checkNotNullExpressionValue(appTask, "appTask");
                                        ComponentName componentName = appTask.getTaskInfo().topActivity;
                                        if (componentName != null) {
                                            className = componentName.getClassName();
                                        } else {
                                            className = null;
                                        }
                                        if (Intrinsics.areEqual(className, name)) {
                                            appTask.moveToFront();
                                            return;
                                        }
                                    }
                                }
                                List<ActivityManager.AppTask> appTasks2 = activityManager.getAppTasks();
                                Intrinsics.checkNotNullExpressionValue(appTasks2, "activityManager.appTasks");
                                ActivityManager.AppTask appTask2 = (ActivityManager.AppTask) CollectionsKt___CollectionsKt.firstOrNull((List) appTasks2);
                                if (appTask2 != null) {
                                    appTask2.moveToFront();
                                    return;
                                }
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(backgroundAudioService, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(backgroundAudioService.getPackageManager(), backgroundAudioService.getPackageName()));
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.bac2.au.BackAudioUtils", "pullAppToForeground", "java/lang/Exception", ProfileManager.VERSION);
                                    return;
                                }
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
                        case 3:
                            if (lValueOf == null || (lValueOf.longValue() & 16) == 0 || (mediaControllerCompat4 = backgroundAudioService.d) == null || (abstractC2201651AzQLIZIZ4 = mediaControllerCompat4.LIZIZ()) == null) {
                                return;
                            }
                            abstractC2201651AzQLIZIZ4.LIZLLL();
                            return;
                        case 4:
                            if (lValueOf == null || (lValueOf.longValue() & 512) == 0 || (mediaControllerCompat3 = backgroundAudioService.d) == null || (abstractC2201651AzQLIZIZ3 = mediaControllerCompat3.LIZIZ()) == null) {
                                return;
                            }
                            abstractC2201651AzQLIZIZ3.LIZIZ();
                            return;
                        case 5:
                            if (lValueOf == null || (lValueOf.longValue() & 512) == 0 || (mediaControllerCompat2 = backgroundAudioService.d) == null || (abstractC2201651AzQLIZIZ2 = mediaControllerCompat2.LIZIZ()) == null) {
                                return;
                            }
                            abstractC2201651AzQLIZIZ2.LIZ();
                            return;
                        case 6:
                            if (lValueOf == null || (lValueOf.longValue() & 32) == 0 || (mediaControllerCompat = backgroundAudioService.d) == null || (abstractC2201651AzQLIZIZ = mediaControllerCompat.LIZIZ()) == null) {
                                return;
                            }
                            abstractC2201651AzQLIZIZ.LIZJ();
                            return;
                        default:
                            return;
                    }
                }
                backgroundAudioService.getClass();
            }
        });
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(BackgroundAudioService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(BackgroundAudioService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(BackgroundAudioService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
