package com.ss.android.ugc.aweme.back_ground_play.service;

import X.BinderC20211113vu;
import X.C1067440dm7;
import X.C1671290tU4;
import X.C2201481Az9;
import X.C2227308hI;
import X.InterfaceC1067450dm8;
import X.InterfaceC20207113vG;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlayHelper;
import com.ss.android.ugc.aweme.back_ground_play.model.BgPlayAbilityConfig;
import com.ss.android.ugc.aweme.back_ground_play.model.KeepBgPlayModel;
import com.ss.android.ugc.aweme.back_ground_play.notification.MediaSessionController;
import com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS88S0100100_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class KeepBgPlayService extends AbsKeepBgPlayService {
    public boolean b;
    public C2201481Az9 c;
    public MediaSessionController d;
    public InterfaceC20207113vG f;
    public final TransmitHandler g;
    public BgPlayAbilityConfig h;
    public InterfaceC1067450dm8 i;
    public long j;
    public int k;
    public final BinderC20211113vu a = new BinderC20211113vu(this);
    public final BackgroundAudioSessionCallback e = new BackgroundAudioSessionCallback();

    @Override // com.ss.android.ugc.aweme.back_ground_play.service.AbsKeepBgPlayService
    public final boolean LIZ() {
        return this.b;
    }

    public final class BackgroundAudioSessionCallback extends MediaSessionCompat.Callback {
        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onFastForward() {
            super.onFastForward();
            KeepBgPlayService keepBgPlayService = KeepBgPlayService.this;
            keepBgPlayService.LIZJ(new ALambdaS871S0100000_40(keepBgPlayService, 64));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onPause() {
            super.onPause();
            KeepBgPlayService keepBgPlayService = KeepBgPlayService.this;
            keepBgPlayService.LIZJ(new ALambdaS871S0100000_40(keepBgPlayService, 65));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onPlay() {
            super.onPlay();
            KeepBgPlayService keepBgPlayService = KeepBgPlayService.this;
            keepBgPlayService.LIZJ(new ALambdaS871S0100000_40(keepBgPlayService, 66));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onRewind() {
            super.onRewind();
            KeepBgPlayService keepBgPlayService = KeepBgPlayService.this;
            keepBgPlayService.LIZJ(new ALambdaS871S0100000_40(keepBgPlayService, 67));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onStop() {
            super.onStop();
            KeepBgPlayService keepBgPlayService = KeepBgPlayService.this;
            keepBgPlayService.LIZJ(new ALambdaS871S0100000_40(keepBgPlayService, 70));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onSkipToNext() {
            super.onSkipToNext();
            KeepBgPlayService keepBgPlayService = KeepBgPlayService.this;
            BgPlayAbilityConfig bgPlayAbilityConfig = keepBgPlayService.h;
            if (bgPlayAbilityConfig != null) {
                if (bgPlayAbilityConfig.e) {
                    keepBgPlayService.LIZJ(new ALambdaS871S0100000_40(keepBgPlayService, 68));
                } else {
                    if (!bgPlayAbilityConfig.c) {
                        return;
                    }
                    onFastForward();
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onSkipToPrevious() {
            super.onSkipToPrevious();
            KeepBgPlayService keepBgPlayService = KeepBgPlayService.this;
            BgPlayAbilityConfig bgPlayAbilityConfig = keepBgPlayService.h;
            if (bgPlayAbilityConfig != null) {
                if (bgPlayAbilityConfig.d) {
                    keepBgPlayService.LIZJ(new ALambdaS871S0100000_40(keepBgPlayService, 69));
                } else {
                    if (!bgPlayAbilityConfig.b) {
                        return;
                    }
                    onRewind();
                }
            }
        }

        public BackgroundAudioSessionCallback() {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onSeekTo(long j) {
            super.onSeekTo(j);
            KeepBgPlayService keepBgPlayService = KeepBgPlayService.this;
            keepBgPlayService.LIZJ(new ALambdaS88S0100100_40(keepBgPlayService, j, 0));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final boolean onMediaButtonEvent(Intent mediaButtonIntent) {
            MediaSessionCompat mediaSessionCompat;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(mediaButtonIntent, "mediaButtonIntent");
            MediaSessionController mediaSessionController = KeepBgPlayService.this.d;
            if (mediaSessionController == null || (mediaSessionCompat = mediaSessionController.LIZIZ) == null || !mediaSessionCompat.isActive()) {
                return false;
            }
            KeyEvent keyEvent = (KeyEvent) mediaButtonIntent.getParcelableExtra("android.intent.extra.KEY_EVENT");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMediaButtonEvent ");
            if (keyEvent != null) {
                numValueOf = Integer.valueOf(keyEvent.getKeyCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            ALog.d("KeepBgPlayService", StringBuilderCache.release(sb));
            return super.onMediaButtonEvent(mediaButtonIntent);
        }
    }

    public KeepBgPlayService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "KeepBgPlayService_<init>_handler");
        this.g = transmitHandler;
    }

    public final void LIZLLL() {
        if (!this.b) {
            return;
        }
        this.b = false;
        stopForeground(true);
        if (Build.VERSION.SDK_INT >= 33) {
            C2201481Az9 c2201481Az9 = this.c;
            if (c2201481Az9 == null) {
                return;
            } else {
                c2201481Az9.LIZLLL.cancel(R.id.nwk);
            }
        }
        CrashlyticsWrapper.log(6, "KeepBgPlayService", " stopForeground");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        MediaSessionCompat mediaSessionCompat;
        try {
            super.onDestroy();
            this.f = null;
            MediaSessionController mediaSessionController = this.d;
            if (mediaSessionController != null && (mediaSessionCompat = mediaSessionController.LIZIZ) != null) {
                mediaSessionCompat.setActive(false);
                mediaSessionCompat.setCallback(null);
                mediaSessionCompat.release();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac7.se.kee3", "odes", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "KeepBgPlayService", "onDestroy failed = " + e);
        }
    }

    public final EventMapBuilder LIZIZ() {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_background_mode", AppMonitor.INSTANCE.isAppBackground() ? 1 : 0);
        if (C1671290tU4.LJIIJJI()) {
            str = "all_background_play_off";
        } else {
            str = "background_play";
        }
        eventMapBuilderNewBuilder.appendParam("background_type", str);
        InterfaceC1067450dm8 interfaceC1067450dm8 = this.i;
        if (interfaceC1067450dm8 != null) {
            for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZIZ(interfaceC1067450dm8, CollectionsKt__CollectionsKt.emptyList())).entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        return eventMapBuilderNewBuilder;
    }

    @Override // android.app.Service
    public final void onCreate() {
        MediaSessionCompat mediaSessionCompat;
        MediaSessionCompat.Token sessionToken;
        try {
            super.onCreate();
            MediaSessionController mediaSessionController = new MediaSessionController(this);
            this.d = mediaSessionController;
            MediaSessionCompat mediaSessionCompat2 = new MediaSessionCompat(mediaSessionController.LIZ, "MediaSessionController");
            mediaSessionCompat2.setFlags(3);
            mediaSessionController.LIZIZ = mediaSessionCompat2;
            if (!BgAudioPlayAutoPlayConfig.LIZIZ()) {
                mediaSessionController.LIZ(mediaSessionController.LJFF, mediaSessionController.LJ);
            }
            MediaSessionController mediaSessionController2 = this.d;
            if (mediaSessionController2 != null) {
                BackgroundAudioSessionCallback callback = this.e;
                Intrinsics.checkNotNullParameter(callback, "callback");
                MediaSessionCompat mediaSessionCompat3 = mediaSessionController2.LIZIZ;
                if (mediaSessionCompat3 != null) {
                    mediaSessionCompat3.setCallback(callback);
                }
            }
            MediaSessionController mediaSessionController3 = this.d;
            C2201481Az9 c2201481Az9 = null;
            if (mediaSessionController3 != null && (mediaSessionCompat = mediaSessionController3.LIZIZ) != null && (sessionToken = mediaSessionCompat.getSessionToken()) != null) {
                c2201481Az9 = new C2201481Az9(this, sessionToken);
            }
            this.c = c2201481Az9;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac7.se.kee3", "oc", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "KeepBgPlayService", "onCreate failed = " + e);
        }
    }

    public final void LIZJ(final Function0<Unit> function0) {
        this.g.post(new Runnable() { // from class: X.0Jam
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.service.AbsKeepBgPlayService, android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public final void LJFF(long j) {
        String str;
        EventMapBuilder eventMapBuilderLIZIZ = LIZIZ();
        if (j > 0) {
            str = "front";
        } else {
            str = "back";
        }
        eventMapBuilderLIZIZ.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_progress_speed", eventMapBuilderLIZIZ.builder(), "com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService", "com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService", "updateProgress", "(J)V", "0");
        InterfaceC20207113vG interfaceC20207113vG = this.f;
        if (interfaceC20207113vG != null) {
            interfaceC20207113vG.LIZJ(j);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        MediaSessionController mediaSessionController;
        boolean z;
        KeepBgPlayModel keepBgPlayModel = null;
        if (intent != null) {
            keepBgPlayModel = (KeepBgPlayModel) intent.getParcelableExtra("bg_play_info");
        }
        if ((keepBgPlayModel instanceof KeepBgPlayModel) && keepBgPlayModel != null) {
            if (BgAudioPlayAutoPlayConfig.LIZIZ() && (mediaSessionController = this.d) != null) {
                BgPlayAbilityConfig bgPlayAbilityConfig = keepBgPlayModel.g;
                if (bgPlayAbilityConfig != null) {
                    z = bgPlayAbilityConfig.a;
                } else {
                    z = false;
                }
                mediaSessionController.LJI = z;
            }
            LJ(keepBgPlayModel);
        }
        return this.a;
    }

    public final void LJ(KeepBgPlayModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        try {
            this.k = item.e;
            MediaSessionController mediaSessionController = this.d;
            if (mediaSessionController != null) {
                mediaSessionController.LIZIZ(item);
            }
            C2201481Az9 c2201481Az9 = this.c;
            if (c2201481Az9 != null) {
                c2201481Az9.LIZJ(item);
            }
            this.h = item.g;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(item.f));
            lightenImageRequestBuilderLoad.with(this);
            lightenImageRequestBuilderLoad.callerId("KeepBgPlayService");
            lightenImageRequestBuilderLoad.transform(new ITransform() { // from class: X.0L72
                @Override // com.bytedance.lighten.core.listener.ITransform
                public final String getKey() {
                    return "center_crop_transform";
                }

                @Override // com.bytedance.lighten.core.listener.ITransform
                public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
                    Intrinsics.checkNotNullParameter(factory, "factory");
                    int width = srcBitmap.getWidth();
                    int height = srcBitmap.getHeight();
                    if (width >= height) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, (width / 2) - (height / 2), 0, height, height);
                    } else {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, 0, (height / 2) - (width / 2), width, width);
                    }
                    Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    BitmapSupplier bitmapSupplierCreateBitmap = factory.createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Intrinsics.checkNotNullExpressionValue(bitmapSupplierCreateBitmap, "createBitmap(...)");
                    return bitmapSupplierCreateBitmap;
                }
            });
            lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f08416c;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.13vy
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    ALog.e("KeepBgPlayService", "封面加载失败", th);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null) {
                        KeepBgPlayService keepBgPlayService = this.a;
                        C2201481Az9 c2201481Az92 = keepBgPlayService.c;
                        if (c2201481Az92 != null && !bitmap.isRecycled()) {
                            c2201481Az92.LJFF.b = bitmap;
                            c2201481Az92.LIZIZ();
                        }
                        MediaSessionController mediaSessionController2 = keepBgPlayService.d;
                        Object objCreateFailure = null;
                        if (mediaSessionController2 != null) {
                            if (!bitmap.isRecycled()) {
                                try {
                                    ((MediaMetadataCompat.Builder) mediaSessionController2.LIZJ.getValue()).putBitmap("android.media.metadata.ART", bitmap);
                                    MediaSessionCompat mediaSessionCompat = mediaSessionController2.LIZIZ;
                                    if (mediaSessionCompat != null) {
                                        mediaSessionCompat.setMetadata(((MediaMetadataCompat.Builder) mediaSessionController2.LIZJ.getValue()).build());
                                        objCreateFailure = Unit.INSTANCE;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac7.no.med38", "ucovim", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    CrashlyticsWrapper.log("releaseRunCatching", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                                }
                                Result.m1873isSuccessimpl(objCreateFailure);
                            }
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                    }
                    onFailed(new RuntimeException("Lighten returned a null bitmap"));
                }
            });
            CrashlyticsWrapper.log(6, "KeepBgPlayService", "updatePlayData");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac7.se.kee3", "upld", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "KeepBgPlayService");
            this.k = 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.service.AbsKeepBgPlayService, android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        this.g.post(new Runnable() { // from class: X.13vE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                KeepBgPlayService keepBgPlayService = this.a;
                Intent intent2 = intent;
                keepBgPlayService.getClass();
                if (intent2 != null) {
                    int intExtra = intent2.getIntExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", -1);
                    switch (intExtra) {
                        case 1:
                            keepBgPlayService.LJFF(-15000L);
                            break;
                        case 2:
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("handlePlayStateChange state is :");
                            InterfaceC20207113vG interfaceC20207113vG = keepBgPlayService.f;
                            if (interfaceC20207113vG != null) {
                                boolValueOf = Boolean.valueOf(interfaceC20207113vG.isPlaying());
                            } else {
                                boolValueOf = null;
                            }
                            sb.append(boolValueOf);
                            sb.append(' ');
                            ALog.i("KeepBgPlayService", StringBuilderCache.release(sb));
                            InterfaceC20207113vG interfaceC20207113vG2 = keepBgPlayService.f;
                            if (interfaceC20207113vG2 != null && interfaceC20207113vG2.isPlaying()) {
                                InterfaceC20207113vG interfaceC20207113vG3 = keepBgPlayService.f;
                                if (interfaceC20207113vG3 != null) {
                                    interfaceC20207113vG3.tryPause();
                                }
                                keepBgPlayService.a.LIZ(2);
                                break;
                            } else {
                                InterfaceC20207113vG interfaceC20207113vG4 = keepBgPlayService.f;
                                if (interfaceC20207113vG4 != null) {
                                    interfaceC20207113vG4.LIZ();
                                }
                                keepBgPlayService.a.LIZ(3);
                                break;
                            }
                            break;
                        case 3:
                            keepBgPlayService.LJFF(15000L);
                            break;
                        case 4:
                            boolean z = BgPlayHelper.LIZ;
                            boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("pullAppToForeground: isAppBackground(");
                            sb2.append(zIsAppBackground);
                            sb2.append(')');
                            ALog.e("BgPlayHelper", StringBuilderCache.release(sb2));
                            if (zIsAppBackground) {
                                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                Object systemService = applicationContext.getSystemService("activity");
                                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                                ActivityManager activityManager = (ActivityManager) systemService;
                                Activity topActivity = ActivityStack.getTopActivity();
                                if (topActivity != null) {
                                    activityManager.moveTaskToFront(topActivity.getTaskId(), 0);
                                    break;
                                } else {
                                    Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(applicationContext.getPackageManager(), applicationContext.getPackageName());
                                    if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                                        break;
                                    } else {
                                        ALog.e("BgPlayHelper", "Pull app to foreground failed.");
                                        break;
                                    }
                                }
                            }
                            break;
                        case 5:
                            InterfaceC20207113vG interfaceC20207113vG5 = keepBgPlayService.f;
                            if (interfaceC20207113vG5 != null && interfaceC20207113vG5.isPlaying()) {
                                InterfaceC20207113vG interfaceC20207113vG6 = keepBgPlayService.f;
                                if (interfaceC20207113vG6 != null) {
                                    interfaceC20207113vG6.tryPause();
                                }
                                keepBgPlayService.a.LIZ(2);
                            }
                            keepBgPlayService.LIZLLL();
                            break;
                        case 6:
                            InterfaceC20207113vG interfaceC20207113vG7 = keepBgPlayService.f;
                            if (interfaceC20207113vG7 != null) {
                                interfaceC20207113vG7.LIZIZ(false);
                                break;
                            }
                            break;
                        case 7:
                            InterfaceC20207113vG interfaceC20207113vG8 = keepBgPlayService.f;
                            if (interfaceC20207113vG8 != null) {
                                interfaceC20207113vG8.moveToPrevious();
                                break;
                            }
                            break;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" handleNotificationCommand command = ");
                    sb3.append(intExtra);
                    CrashlyticsWrapper.log(6, "KeepBgPlayService", StringBuilderCache.release(sb3));
                }
            }
        });
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(KeepBgPlayService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(KeepBgPlayService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(KeepBgPlayService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
