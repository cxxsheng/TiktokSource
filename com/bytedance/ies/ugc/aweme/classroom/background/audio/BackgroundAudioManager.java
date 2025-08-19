package com.bytedance.ies.ugc.aweme.classroom.background.audio;

import X.BinderC2201641AzP;
import X.C2201621AzN;
import X.C438130Gzw;
import X.C438140Gzx;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Handler;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioConfig;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioManager;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BackgroundAudioManager {
    public final BackAudioMediaSession LIZ;
    public final C2201621AzN LIZIZ;
    public C438140Gzx LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public final Context LJ;
    public final BackgroundAudioConfig LJFF;

    public final void dismissNotification() {
        BinderC2201641AzP binderC2201641AzP = this.LIZIZ.LIZ;
        if (binderC2201641AzP != null) {
            BackgroundAudioService backgroundAudioService = binderC2201641AzP.a;
            if (backgroundAudioService.b) {
                backgroundAudioService.b = false;
                backgroundAudioService.stopForeground(true);
            }
        }
        this.LIZIZ.LIZIZ = null;
    }

    public final void showNotification() {
        C2201621AzN c2201621AzN = this.LIZIZ;
        Runnable runnable = new Runnable() { // from class: X.1AzK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionCompat.Token token;
                BackgroundAudioConfig backgroundAudioConfig;
                MediaMetadataCompat mediaMetadataCompatLIZ;
                BackgroundAudioManager backgroundAudioManager = this.a;
                BinderC2201641AzP binderC2201641AzP = backgroundAudioManager.LIZIZ.LIZ;
                if (binderC2201641AzP != null) {
                    BackgroundAudioConfig config = backgroundAudioManager.LJFF;
                    MediaSessionCompat.Token sessionToken = backgroundAudioManager.LIZ.LIZ().getSessionToken();
                    Intrinsics.checkNotNullExpressionValue(sessionToken, "baseMediaSession.sessionToken");
                    Intrinsics.checkNotNullParameter(config, "config");
                    BackgroundAudioService backgroundAudioService = binderC2201641AzP.a;
                    if (!Intrinsics.areEqual(backgroundAudioService.e, config)) {
                        backgroundAudioService.e = config;
                        C2201561AzH c2201561AzH = backgroundAudioService.f;
                        BackgroundAudioConfig.MediaNotificationConfig config2 = config.LIZJ;
                        c2201561AzH.getClass();
                        Intrinsics.checkNotNullParameter(config2, "config");
                        c2201561AzH.LIZLLL = config2;
                        Class<? extends Activity> activityClass = config.LIZ;
                        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
                        c2201561AzH.LJ = activityClass;
                    }
                    MediaControllerCompat mediaControllerCompat = backgroundAudioService.d;
                    if (mediaControllerCompat != null) {
                        token = mediaControllerCompat.LIZIZ;
                    } else {
                        token = null;
                    }
                    if (!Intrinsics.areEqual(token, sessionToken)) {
                        MediaControllerCompat mediaControllerCompat2 = backgroundAudioService.d;
                        if (mediaControllerCompat2 != null) {
                            C2201581AzJ c2201581AzJ = backgroundAudioService.g;
                            if (c2201581AzJ != null) {
                                try {
                                    mediaControllerCompat2.LIZJ.remove(c2201581AzJ);
                                    mediaControllerCompat2.LIZ.LIZLLL(c2201581AzJ);
                                } finally {
                                    c2201581AzJ.LIZLLL(null);
                                }
                            } else {
                                throw new IllegalArgumentException("callback must not be null");
                            }
                        }
                        MediaControllerCompat mediaControllerCompat3 = new MediaControllerCompat(backgroundAudioService, sessionToken);
                        backgroundAudioService.d = mediaControllerCompat3;
                        C2201561AzH c2201561AzH2 = backgroundAudioService.f;
                        c2201561AzH2.LIZJ = mediaControllerCompat3.LIZIZ;
                        MediaMetadata metadata = ((MediaController) mediaControllerCompat3.LIZ.LIZ).getMetadata();
                        if (metadata != null) {
                            mediaMetadataCompatLIZ = MediaMetadataCompat.LIZ(metadata);
                        } else {
                            mediaMetadataCompatLIZ = null;
                        }
                        c2201561AzH2.LIZIZ = mediaMetadataCompatLIZ;
                        c2201561AzH2.LIZ = mediaControllerCompat3.LIZ();
                        MediaControllerCompat mediaControllerCompat4 = backgroundAudioService.d;
                        if (mediaControllerCompat4 != null) {
                            C2201581AzJ c2201581AzJ2 = backgroundAudioService.g;
                            if (c2201581AzJ2 != null) {
                                TransmitHandler transmitHandler = new TransmitHandler();
                                QmiHandler.setName2(transmitHandler, "MediaControllerCompat_registerCallback_handler");
                                c2201581AzJ2.LIZLLL(transmitHandler);
                                mediaControllerCompat4.LIZ.LIZJ(c2201581AzJ2, transmitHandler);
                                mediaControllerCompat4.LIZJ.add(c2201581AzJ2);
                            } else {
                                throw new IllegalArgumentException("callback must not be null");
                            }
                        }
                    }
                    backgroundAudioService.b = true;
                    Notification notificationLIZ = backgroundAudioService.f.LIZ();
                    if (notificationLIZ != null && (backgroundAudioConfig = backgroundAudioService.e) != null) {
                        BackgroundAudioConfig.MediaNotificationConfig notificationConfig = backgroundAudioConfig.LIZJ;
                        Intrinsics.checkNotNullParameter(notificationConfig, "notificationConfig");
                        if (Build.VERSION.SDK_INT >= 26) {
                            NotificationManager notificationManager = (NotificationManager) backgroundAudioService.getSystemService(NotificationManager.class);
                            NotificationChannel notificationChannel = new NotificationChannel(notificationConfig.LJI, notificationConfig.LJ, 2);
                            notificationChannel.setSound(null, null);
                            notificationChannel.enableVibration(false);
                            notificationChannel.setVibrationPattern(null);
                            notificationChannel.setDescription(notificationConfig.LJFF);
                            notificationChannel.setLockscreenVisibility(1);
                            try {
                                notificationManager.createNotificationChannel(notificationChannel);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.bac2.au.BackAudioUtils", "createNotificationChannel", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        backgroundAudioService.startForeground(backgroundAudioConfig.LIZJ.LIZ, notificationLIZ);
                    }
                }
            }
        };
        if (c2201621AzN.LIZ != null) {
            runnable.run();
        } else {
            c2201621AzN.LIZIZ = runnable;
        }
    }

    public final void destroy() {
        C2201621AzN c2201621AzN = this.LIZIZ;
        c2201621AzN.getClass();
        try {
            c2201621AzN.LIZIZ = null;
            BinderC2201641AzP binderC2201641AzP = c2201621AzN.LIZ;
            if (binderC2201641AzP != null) {
                BackgroundAudioService backgroundAudioService = binderC2201641AzP.a;
                if (backgroundAudioService.b) {
                    backgroundAudioService.b = false;
                    backgroundAudioService.stopForeground(true);
                }
            }
            c2201621AzN.LIZLLL.unbindService(c2201621AzN.LIZJ);
            c2201621AzN.LIZLLL.stopService(new Intent(c2201621AzN.LIZLLL, (Class<?>) BackgroundAudioService.class));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.bac2.au.BackAudioServiceConnection", "unbser", "java/lang/Throwable", ProfileManager.VERSION);
        }
        MediaSessionCompat mediaSessionCompatLIZ = this.LIZ.LIZ();
        mediaSessionCompatLIZ.setActive(false);
        mediaSessionCompatLIZ.setCallback(null);
        mediaSessionCompatLIZ.release();
        C438140Gzx c438140Gzx = this.LIZJ;
        if (c438140Gzx != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c438140Gzx.LIZLLL, c438140Gzx.LIZJ);
        }
        this.LIZJ = null;
    }

    public final void init() {
        C2201621AzN c2201621AzN = this.LIZIZ;
        c2201621AzN.getClass();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(c2201621AzN.LIZLLL, new Intent(c2201621AzN.LIZLLL, (Class<?>) BackgroundAudioService.class), c2201621AzN.LIZJ, 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.bac2.au.BackAudioServiceConnection", "biser", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.LJFF.LIZIZ && this.LIZJ == null) {
            C438140Gzx c438140Gzx = new C438140Gzx(this.LJ);
            this.LIZJ = c438140Gzx;
            Function1<Boolean, Unit> headPhoneStateListener = this.LIZLLL;
            Intrinsics.checkNotNullParameter(headPhoneStateListener, "headPhoneStateListener");
            c438140Gzx.LIZIZ = headPhoneStateListener;
            Context context = c438140Gzx.LIZLLL;
            C438130Gzw c438130Gzw = c438140Gzx.LIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c438130Gzw, c438130Gzw.LIZ);
        }
    }

    public final void setMediaCallback(MediaSessionCompat.Callback callback, Handler handler) {
        this.LIZ.LIZ().setCallback(callback, handler);
    }

    public BackgroundAudioManager(Context context, BackgroundAudioConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJ = context;
        this.LJFF = config;
        this.LIZ = new BackAudioMediaSession(context);
        this.LIZIZ = new C2201621AzN(context);
        this.LIZLLL = new ALambdaS930S0100000_46(this, 8);
    }

    public static void updateMediaMetadata$default(BackgroundAudioManager backgroundAudioManager, String str, String str2, Long l, Bitmap bitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        if ((i & 8) != 0) {
            bitmap = null;
        }
        backgroundAudioManager.LIZ.LIZIZ(str, str2, l, bitmap);
    }

    public static void updatePlayState$default(BackgroundAudioManager backgroundAudioManager, Integer num, Long l, Float f, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i, Object obj) {
        Boolean bool5 = bool4;
        Boolean bool6 = bool3;
        Boolean bool7 = bool2;
        Boolean bool8 = bool;
        Float f2 = f;
        Long l2 = l;
        Integer num2 = num;
        if ((i & 1) != 0) {
            num2 = null;
        }
        if ((i & 2) != 0) {
            l2 = null;
        }
        if ((i & 4) != 0) {
            f2 = null;
        }
        if ((i & 8) != 0) {
            bool8 = null;
        }
        if ((i & 16) != 0) {
            bool7 = null;
        }
        if ((i & 32) != 0) {
            bool6 = null;
        }
        if ((i & 64) != 0) {
            bool5 = null;
        }
        backgroundAudioManager.LIZ.LIZJ(num2, l2, f2, bool8, bool7, bool6, bool5);
    }

    public static void updateNotificationState$default(BackgroundAudioManager backgroundAudioManager, String str, String str2, Bitmap bitmap, Integer num, Long l, Long l2, Float f, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i, Object obj) {
        Long l3 = l2;
        Boolean bool5 = bool4;
        Boolean bool6 = bool3;
        Boolean bool7 = bool;
        Float f2 = f;
        Long l4 = l;
        Boolean bool8 = bool2;
        Integer num2 = num;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            bitmap = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            l4 = null;
        }
        if ((i & 32) != 0) {
            l3 = null;
        }
        if ((i & 64) != 0) {
            f2 = null;
        }
        if ((i & 128) != 0) {
            bool7 = null;
        }
        if ((i & 256) != 0) {
            bool8 = null;
        }
        if ((i & 512) != 0) {
            bool6 = null;
        }
        if ((i & 1024) != 0) {
            bool5 = null;
        }
        backgroundAudioManager.LIZ.LIZIZ(str, str2, l3, bitmap);
        backgroundAudioManager.LIZ.LIZJ(num2, l4, f2, bool7, bool8, bool6, bool5);
    }
}
