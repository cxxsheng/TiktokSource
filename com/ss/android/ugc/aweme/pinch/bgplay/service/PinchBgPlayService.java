package com.ss.android.ugc.aweme.pinch.bgplay.service;

import X.BinderC1668260tPB;
import X.C0L74;
import X.C1664560tJD;
import X.C2201491AzA;
import X.C2227308hI;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.pinch.bgplay.PinchBgPlayAudioManager;
import com.ss.android.ugc.aweme.pinch.bgplay.service.PinchBgPlayService;
import com.ss.android.ugc.aweme.pinch.bgplay.service.notification.MediaSessionController;
import com.ss.android.ugc.aweme.pinch.bgplay.service.notification.MediaSessionController.BackgroundAudioSessionCallback;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchBgPlayService extends Service {
    public final BinderC1668260tPB a = new BinderC1668260tPB(this);
    public final PinchBgPlayAudioManager b = C1664560tJD.LIZ;
    public C2201491AzA c;
    public MediaSessionController d;
    public boolean e;
    public Aweme f;

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        MediaSessionController mediaSessionController = this.d;
        if (mediaSessionController != null) {
            MediaSessionCompat mediaSessionCompat = mediaSessionController.LIZIZ;
            if (mediaSessionCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
                mediaSessionCompat = null;
            }
            mediaSessionCompat.setActive(false);
            mediaSessionCompat.setCallback(null);
            mediaSessionCompat.release();
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        MediaSessionController mediaSessionController = new MediaSessionController(this);
        this.d = mediaSessionController;
        MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(mediaSessionController.LIZ, "MediaSessionController");
        mediaSessionCompat.setFlags(3);
        mediaSessionCompat.setCallback(mediaSessionController.new BackgroundAudioSessionCallback());
        mediaSessionController.LIZIZ = mediaSessionCompat;
        PinchBgPlayAudioManager pinchBgPlayAudioManager = C1664560tJD.LIZ;
        if (pinchBgPlayAudioManager.LJIIIIZZ()) {
            mediaSessionController.LIZLLL(pinchBgPlayAudioManager.LIZLLL(), 3);
        } else {
            mediaSessionController.LIZLLL(pinchBgPlayAudioManager.LIZLLL(), 2);
        }
        MediaSessionCompat mediaSessionCompat2 = mediaSessionController.LIZIZ;
        if (mediaSessionCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
            mediaSessionCompat2 = null;
        }
        MediaSessionCompat.Token sessionToken = mediaSessionCompat2.getSessionToken();
        Intrinsics.checkNotNullExpressionValue(sessionToken, "getSessionToken(...)");
        this.c = new C2201491AzA(this, sessionToken);
        LIZIZ(this.b.LIZ());
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.a;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public final void LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        try {
            this.f = aweme;
            MediaSessionController mediaSessionController = this.d;
            if (mediaSessionController != null) {
                mediaSessionController.LJFF(aweme);
            }
            C2201491AzA c2201491AzA = this.c;
            if (c2201491AzA != null) {
                c2201491AzA.LIZJ(aweme);
            }
            LIZ(aweme);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.bgp.se.pin10", "uauit", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "PinchBgPlayService");
        }
    }

    public final void LIZ(final Aweme aweme) {
        UrlModel originCover;
        final String aid = aweme.getAid();
        if (aid == null) {
            return;
        }
        PinchBgPlayAudioManager pinchBgPlayAudioManager = this.b;
        pinchBgPlayAudioManager.getClass();
        if (pinchBgPlayAudioManager.LJI.containsKey(aid)) {
            PinchBgPlayAudioManager pinchBgPlayAudioManager2 = this.b;
            pinchBgPlayAudioManager2.getClass();
            Bitmap bitmap = pinchBgPlayAudioManager2.LJI.get(aid);
            if (bitmap != null) {
                C2201491AzA c2201491AzA = this.c;
                if (c2201491AzA != null && !bitmap.isRecycled()) {
                    c2201491AzA.LIZLLL.LIZ = bitmap;
                    c2201491AzA.LIZIZ();
                }
                MediaSessionController mediaSessionController = this.d;
                if (mediaSessionController != null) {
                    mediaSessionController.LJ(bitmap);
                    return;
                }
                return;
            }
            return;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            originCover = video.getOriginCover();
        } else {
            originCover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
        lightenImageRequestBuilderLoad.with(this);
        lightenImageRequestBuilderLoad.callerId("PinchBgPlayService");
        lightenImageRequestBuilderLoad.transform(new C0L74());
        lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f084bcf;
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0tPA
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("封面加载失败 aid=");
                sb.append(aweme.getAid());
                ALog.e("PinchBgPlayService", StringBuilderCache.release(sb), th);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap2) {
                String str = aid;
                Aweme aweme2 = this.f;
                String aid2 = null;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                if (!Intrinsics.areEqual(str, aid2)) {
                    return;
                }
                if (bitmap2 != null) {
                    PinchBgPlayService pinchBgPlayService = this;
                    C2201491AzA c2201491AzA2 = pinchBgPlayService.c;
                    if (c2201491AzA2 != null && !bitmap2.isRecycled()) {
                        c2201491AzA2.LIZLLL.LIZ = bitmap2;
                        c2201491AzA2.LIZIZ();
                    }
                    MediaSessionController mediaSessionController2 = pinchBgPlayService.d;
                    if (mediaSessionController2 != null) {
                        mediaSessionController2.LJ(bitmap2);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
                onFailed(new RuntimeException("Lighten returned a null bitmap"));
            }
        });
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        long jLongValue;
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        PinchBgPlayAudioManager pinchBgPlayAudioManager = this.b;
        pinchBgPlayAudioManager.getClass();
        if (intent != null) {
            int intExtra = intent.getIntExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatchCommand, cmd(");
            sb.append(intExtra);
            sb.append(')');
            ALog.v("PinchBgPlayAudioManager", StringBuilderCache.release(sb));
            Long l = (Long) ((LinkedHashMap) pinchBgPlayAudioManager.LIZJ).get(Integer.valueOf(intExtra));
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > 200) {
                pinchBgPlayAudioManager.LIZJ.put(Integer.valueOf(intExtra), Long.valueOf(jUptimeMillis));
                if (intExtra != 1) {
                    if (intExtra != 2) {
                        if (intExtra != 3) {
                            if (intExtra != 4) {
                                if (intExtra != 6) {
                                    if (intExtra == 7) {
                                        pinchBgPlayAudioManager.LJIIJJI();
                                    }
                                } else {
                                    pinchBgPlayAudioManager.LJIILJJIL();
                                }
                            } else {
                                boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("pullAppToForeground: isAppBackground(");
                                sb2.append(zIsAppBackground);
                                sb2.append(')');
                                StringBuilderCache.release(sb2);
                                if (zIsAppBackground) {
                                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                    Object systemService = applicationContext.getSystemService("activity");
                                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                                    ActivityManager activityManager = (ActivityManager) systemService;
                                    Activity topActivity = ActivityStack.getTopActivity();
                                    if (topActivity != null) {
                                        activityManager.moveTaskToFront(topActivity.getTaskId(), 0);
                                    } else {
                                        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(applicationContext.getPackageManager(), applicationContext.getPackageName());
                                        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                                        }
                                    }
                                }
                            }
                        } else {
                            pinchBgPlayAudioManager.LJIIL(((Number) pinchBgPlayAudioManager.LJII.getValue()).intValue());
                        }
                    } else if (pinchBgPlayAudioManager.LJIIIIZZ()) {
                        pinchBgPlayAudioManager.LJIILLIIL();
                    } else {
                        pinchBgPlayAudioManager.LJIIZILJ();
                    }
                } else {
                    pinchBgPlayAudioManager.LJIIL(-((Number) pinchBgPlayAudioManager.LJII.getValue()).intValue());
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("is double click, cmd(");
                sb3.append(intExtra);
                sb3.append(')');
                ALog.w("PinchBgPlayAudioManager", StringBuilderCache.release(sb3));
            }
        }
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(PinchBgPlayService.class.getName())) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(PinchBgPlayService.class.getName());
            sb4.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb4));
            return 2;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(PinchBgPlayService.class.getName());
        sb5.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb5));
        return 2;
    }
}
