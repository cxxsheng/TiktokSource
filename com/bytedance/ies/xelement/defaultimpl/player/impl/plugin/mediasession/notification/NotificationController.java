package com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.notification;

import O.O;
import X.BinderC2201381Ayz;
import X.C2200521Axb;
import X.C2200531Axc;
import X.C2201371Ayy;
import X.C2349701Grd;
import X.HandlerC2200961AyJ;
import X.InterfaceC2200461AxV;
import X.InterfaceC2200551Axe;
import X.InterfaceC2201411Az2;
import X.ServiceConnectionC2201351Ayw;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.media.app.NotificationCompat$MediaStyle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.notification.NotificationController;
import com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.session.MediaSessionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NotificationController {
    public final Context LIZ;
    public final InterfaceC2200461AxV LIZIZ;
    public final InterfaceC2200551Axe LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final NotificationManager LJFF;
    public final NotificationFactory LJI;
    public C2200531Axc LJII;
    public final C2201371Ayy LJIIIIZZ;
    public final ServiceConnectionC2201351Ayw LJIIIZ;
    public BinderC2201381Ayz LJIIJ;

    public final HandlerC2200961AyJ LIZIZ() {
        return (HandlerC2200961AyJ) this.LIZLLL.getValue();
    }

    public final C2200521Axb LIZJ() {
        return (C2200521Axb) this.LJ.getValue();
    }

    public final void LIZ() {
        if (this.LJIIJ != null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.LIZ, new Intent(this.LIZ, (Class<?>) MediaSessionService.class), this.LJIIIZ, 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.im.plu.med25.no.not13", "bindForegroundController", "java/lang/Throwable", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ("NotificationController", th.getMessage());
        }
    }

    public final void LJ() {
        LIZLLL();
        try {
            BinderC2201381Ayz binderC2201381Ayz = this.LJIIJ;
            if (binderC2201381Ayz != null) {
                binderC2201381Ayz.unlinkToDeath(this.LJIIIIZZ, 0);
            }
            this.LIZ.unbindService(this.LJIIIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.im.plu.med25.no.not13", "unbindForegroundController", "java/lang/Throwable", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ("NotificationController", th.getMessage());
        }
        this.LJII = null;
    }

    public final void LIZLLL() {
        try {
            BinderC2201381Ayz binderC2201381Ayz = this.LJIIJ;
            if (binderC2201381Ayz != null) {
                try {
                    binderC2201381Ayz.a.stopForeground(true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.im.plu.med25.ses.med29", "stofor3", "java/lang/Throwable", ProfileManager.VERSION);
                }
                C2349701Grd.LIZ("MediaSessionService");
            }
            this.LJFF.cancel(R.string.__res_0x7f11b8e2);
            LIZJ().LIZIZ = false;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.xe.def3.pl.im.plu.med25.no.not13", "hideImmediate", "java/lang/Throwable", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ("NotificationController", O.C("hideImmediate: ", Log.getStackTraceString(th2)));
        }
    }

    public final void LJFF(C2200531Axc c2200531Axc) {
        if (!Intrinsics.areEqual(c2200531Axc.LIZ, Boolean.TRUE) && !LIZJ().LIZIZ) {
            C2349701Grd.LIZ("NotificationController");
            return;
        }
        QmiHandler.removeMessages2(LIZIZ(), 1);
        QmiHandler.removeMessages2(LIZIZ(), 2);
        LIZIZ().sendMessageDelayed(Message.obtain(LIZIZ(), 1, c2200531Axc), 150L);
    }

    public final void LJI(C2200531Axc params) {
        int i;
        int i2;
        int i3;
        NotificationFactory notificationFactory = this.LJI;
        notificationFactory.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        boolean zAreEqual = false;
        try {
            Context context = notificationFactory.LIZ;
            if (notificationFactory.LIZJ != -1) {
                NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "X_AUDIO_DEFAULT_PLAY_SERVICE");
                builder.setAutoCancel(false);
                builder.setSmallIcon(notificationFactory.LIZJ);
                builder.setSound(null);
                builder.setShowWhen(false);
                ((InterfaceC2201411Az2) notificationFactory.LJIIIZ.getValue()).LIZ();
                builder.setVisibility(1);
                builder.setContentIntent((PendingIntent) notificationFactory.LJFF.getValue());
                String str = params.LIZLLL;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                builder.setContentTitle(str);
                String str3 = params.LJ;
                if (str3 == null) {
                    str3 = "";
                }
                builder.setContentText(str3);
                String str4 = params.LJFF;
                if (str4 != null) {
                    str2 = str4;
                }
                builder.setSubText(str2);
                builder.setOngoing(Intrinsics.areEqual(params.LIZ, Boolean.TRUE));
                Object value = notificationFactory.LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-mPendingClearNotificationIntent>(...)");
                builder.setDeleteIntent((PendingIntent) value);
                builder.setGroup("x_audio_default_player_service");
                Bitmap bitmap = params.LJI;
                if (bitmap != null && bitmap.isRecycled()) {
                    C2349701Grd c2349701Grd = C2349701Grd.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("coverBitmap(");
                    sb.append(params.LJI);
                    sb.append(") already recycled.");
                    c2349701Grd.LIZLLL("NotificationFactory", StringBuilderCache.release(sb));
                } else {
                    builder.setLargeIcon(params.LJI);
                }
                Boolean bool = params.LIZIZ;
                if (bool != null && bool.booleanValue()) {
                    i = R.drawable.__res_0x7f080194;
                } else {
                    i = R.drawable.__res_0x7f080195;
                }
                builder.addAction(i, "SkipToPrevious", (PendingIntent) notificationFactory.LJI.getValue());
                Boolean bool2 = params.LIZ;
                if (bool2 != null && bool2.booleanValue()) {
                    i2 = R.drawable.__res_0x7f080193;
                } else {
                    i2 = R.drawable.__res_0x7f080190;
                }
                builder.addAction(i2, "PlayOrPause", (PendingIntent) notificationFactory.LJII.getValue());
                Boolean bool3 = params.LIZJ;
                if (bool3 != null && bool3.booleanValue()) {
                    i3 = R.drawable.__res_0x7f080191;
                } else {
                    i3 = R.drawable.__res_0x7f080192;
                }
                builder.addAction(i3, "SkipToNext", (PendingIntent) notificationFactory.LJIIIIZZ.getValue());
                NotificationCompat$MediaStyle notificationCompat$MediaStyle = new NotificationCompat$MediaStyle();
                notificationCompat$MediaStyle.setShowActionsInCompactView(0, 1, 2);
                notificationCompat$MediaStyle.setShowCancelButton(true);
                notificationCompat$MediaStyle.setMediaSession(notificationFactory.LIZIZ);
                Object value2 = notificationFactory.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "<get-mPendingCancelNotificationIntent>(...)");
                notificationCompat$MediaStyle.setCancelButtonIntent((PendingIntent) value2);
                builder.setStyle(notificationCompat$MediaStyle);
                Notification notificationBuild = builder.build();
                if (notificationBuild != null) {
                    try {
                        C2200531Axc c2200531Axc = this.LJII;
                        if (c2200531Axc != null) {
                            zAreEqual = Intrinsics.areEqual(c2200531Axc.LIZ, Boolean.TRUE);
                        }
                        if (zAreEqual) {
                            BinderC2201381Ayz binderC2201381Ayz = this.LJIIJ;
                            if (binderC2201381Ayz != null) {
                                try {
                                    binderC2201381Ayz.a.startForeground(R.string.__res_0x7f11b8e2, notificationBuild);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.im.plu.med25.ses.med29", "stfor3", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                C2349701Grd.LIZ("MediaSessionService");
                            }
                        } else {
                            this.LJFF.notify(R.string.__res_0x7f11b8e2, notificationBuild);
                        }
                        LIZJ().LIZIZ = true;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.xe.def3.pl.im.plu.med25.no.not13", "showImmediate", "java/lang/Throwable", ProfileManager.VERSION);
                        C2349701Grd.LIZ.LIZIZ("NotificationController", "showImmediate: " + Log.getStackTraceString(th2));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.im.plu.med25.no.not51", "c", "java/lang/Exception", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ("NotificationFactory", e.getMessage());
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.1Ayy] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1Ayw] */
    public NotificationController(Context mAppContext, MediaSessionCompat.Token token, InterfaceC2200461AxV mMusicQueue, ComponentName notificationReceiverComponentName, InterfaceC2200551Axe interfaceC2200551Axe, int i) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(mMusicQueue, "mMusicQueue");
        Intrinsics.checkNotNullParameter(notificationReceiverComponentName, "notificationReceiverComponentName");
        this.LIZ = mAppContext;
        this.LIZIZ = mMusicQueue;
        this.LIZJ = interfaceC2200551Axe;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 142));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(42));
        Object systemService = mAppContext.getSystemService("notification");
        if (systemService != null) {
            NotificationManager notificationManager = (NotificationManager) systemService;
            this.LJFF = notificationManager;
            this.LJIIIIZZ = new IBinder.DeathRecipient() { // from class: X.1Ayy
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    NotificationController this$0 = this.a;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    BinderC2201381Ayz binderC2201381Ayz = this$0.LJIIJ;
                    if (binderC2201381Ayz != null) {
                        binderC2201381Ayz.unlinkToDeath(this$0.LJIIIIZZ, 0);
                    }
                    this$0.LJIIJ = null;
                    this$0.LIZ();
                    C2349701Grd.LIZ("NotificationController");
                }
            };
            this.LJIIIZ = new ServiceConnection() { // from class: X.1Ayw
                public AsyncContext _async_context;

                @Override // android.content.ServiceConnection
                public final void onServiceDisconnected(ComponentName componentName) {
                    NotificationController notificationController = this.a;
                    BinderC2201381Ayz binderC2201381Ayz = notificationController.LJIIJ;
                    if (binderC2201381Ayz != null) {
                        binderC2201381Ayz.unlinkToDeath(notificationController.LJIIIIZZ, 0);
                    }
                    notificationController.LJIIJ = null;
                    notificationController.LIZ();
                    C2349701Grd.LIZ("NotificationController");
                }

                @Override // android.content.ServiceConnection
                public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        if (iBinder instanceof BinderC2201381Ayz) {
                            NotificationController notificationController = this.a;
                            BinderC2201381Ayz binderC2201381Ayz = (BinderC2201381Ayz) iBinder;
                            notificationController.LJIIJ = binderC2201381Ayz;
                            if (binderC2201381Ayz != null) {
                                binderC2201381Ayz.linkToDeath(notificationController.LJIIIIZZ, 0);
                            }
                            NotificationController notificationController2 = this.a;
                            C2200531Axc c2200531Axc = notificationController2.LJII;
                            if (c2200531Axc != null) {
                                notificationController2.LJFF(c2200531Axc);
                            }
                            C2349701Grd.LIZ("NotificationController");
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel("X_AUDIO_DEFAULT_PLAY_SERVICE", "X_AUDIO_DEFAULT_PLAY_SERVICE_CHANNEL", 2);
                notificationChannel.setSound(null, null);
                notificationChannel.enableVibration(false);
                notificationChannel.setVibrationPattern(null);
                notificationChannel.setDescription("X_AUDIO_DEFAULT_PLAY_SERVICE");
                notificationChannel.setLockscreenVisibility(1);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            this.LJI = new NotificationFactory(mAppContext, token, notificationReceiverComponentName, i);
            LIZ();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
    }
}
