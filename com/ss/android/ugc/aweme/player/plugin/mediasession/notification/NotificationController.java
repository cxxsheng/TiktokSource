package com.ss.android.ugc.aweme.player.plugin.mediasession.notification;

import X.BinderC2201301Ayr;
import X.C21712719rW;
import X.C2194261AnV;
import X.C2198431AuE;
import X.C2199951Awg;
import X.C2201321Ayt;
import X.C2201331Ayu;
import X.HandlerC2201291Ayq;
import X.InterfaceC2199971Awi;
import X.InterfaceC2200041Awp;
import X.ServiceConnectionC2201311Ays;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.session.MediaSessionCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.plugin.mediasession.common.MediaSessionService;
import com.ss.android.ugc.aweme.player.plugin.mediasession.notification.NotificationController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class NotificationController implements InterfaceC2199971Awi {
    public final Context a;
    public final String b;
    public final C2201321Ayt c;
    public final InterfaceC2200041Awp d;
    public final NotificationManager e;
    public final NotificationFactory f;
    public final C2199951Awg g;
    public boolean h;
    public boolean i;
    public final Lazy j;
    public final C2201331Ayu k;
    public final ServiceConnectionC2201311Ays l;

    /* renamed from: m, reason: collision with root package name */
    public BinderC2201301Ayr f11603m;

    public final HandlerC2201291Ayq LJIIIIZZ() {
        return (HandlerC2201291Ayq) this.j.getValue();
    }

    public final void LJIILLIIL() throws JSONException {
        boolean z;
        if (MediaSessionService.g < 0 && MediaSessionService.h == null) {
            MediaSessionService.g = this.c.LIZ;
            MediaSessionService.h = this.f.LIZ(this.g);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initDefaultNotificationInfo(), id = ");
            sb.append(MediaSessionService.g);
            sb.append(" --- notification is null ? = ");
            if (MediaSessionService.h == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C2198431AuE.LIZJ("NotificationController", StringBuilderCache.release(sb));
        }
    }

    public final void LJ() throws JSONException {
        boolean z;
        Object objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindForegroundController(), mForegroundController is null ? = ");
        if (this.f11603m == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C2198431AuE.LIZJ("NotificationController", StringBuilderCache.release(sb));
        if (this.f11603m != null) {
            return;
        }
        LJIILLIIL();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, new Intent(this.a, (Class<?>) MediaSessionService.class), this.l, 1);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.plu.med25.no.not13", "bindForegroundController", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C21712719rW c21712719rW = new C21712719rW("NotificationController");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Dsp.");
            sb2.append("NotificationController");
            c21712719rW.LIZIZ(StringBuilderCache.release(sb2), null, thM1869exceptionOrNullimpl);
        }
    }

    public final void LJIIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide() -> mIsActive = ");
        sb.append(this.h);
        sb.append(", isPlaying = ");
        sb.append(this.g.LIZ);
        sb.append(", mIsShown = ");
        sb.append(this.i);
        C2198431AuE.LIZJ("NotificationController", StringBuilderCache.release(sb));
        if (this.i) {
            QmiHandler.removeMessages2(LJIIIIZZ(), -2);
            QmiHandler.removeMessages2(LJIIIIZZ(), -1);
            LJIIIIZZ().sendMessageDelayed(Message.obtain(LJIIIIZZ(), -2), 300L);
        }
    }

    public final void LJIILL() {
        Object objCreateFailure;
        try {
            BinderC2201301Ayr binderC2201301Ayr = this.f11603m;
            if (binderC2201301Ayr != null) {
                try {
                    binderC2201301Ayr.a.stopForeground(true);
                    C2194261AnV.LIZIZ.LIZJ("MediaSessionService#stopForeground", null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.plu.med25.com.med29", "stofor3", "java/lang/Throwable", ProfileManager.VERSION);
                    C2194261AnV.LIZIZ.LIZIZ("MediaSessionService#stopForeground fail", null, th);
                }
            }
            this.e.cancel(this.c.LIZ);
            this.i = false;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pl.plu.med25.no.not13", "hideImmediate", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C21712719rW c21712719rW = new C21712719rW("NotificationController");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dsp.");
            sb.append("NotificationController");
            c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
        }
    }

    public final void LJIIZILJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show() -> mIsActive = ");
        sb.append(this.h);
        sb.append(", isPlaying = ");
        sb.append(this.g.LIZ);
        sb.append(", mIsShown = ");
        sb.append(this.i);
        C2198431AuE.LIZJ("NotificationController", StringBuilderCache.release(sb));
        if (this.h) {
            if (!Intrinsics.areEqual(this.g.LIZ, Boolean.TRUE) && !this.i) {
                C2198431AuE.LIZJ("NotificationController", "We try show notification, but player is not playing.");
                return;
            }
            QmiHandler.removeMessages2(LJIIIIZZ(), -2);
            QmiHandler.removeMessages2(LJIIIIZZ(), -1);
            LJIIIIZZ().sendMessageDelayed(Message.obtain(LJIIIIZZ(), -1), 300L);
            return;
        }
        LJIIJ();
    }

    @Override // X.InterfaceC2199971Awi
    public final void release() {
        Object objCreateFailure;
        LJIILL();
        try {
            BinderC2201301Ayr binderC2201301Ayr = this.f11603m;
            if (binderC2201301Ayr != null) {
                binderC2201301Ayr.unlinkToDeath(this.k, 0);
            }
            this.a.unbindService(this.l);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.plu.med25.no.not13", "unbindForegroundController", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C21712719rW c21712719rW = new C21712719rW("NotificationController");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dsp.");
            sb.append("NotificationController");
            c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1Ayu] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1Ays] */
    public NotificationController(Context mAppContext, String mNameSpace, C2201321Ayt mConfig, InterfaceC2200041Awp interfaceC2200041Awp, MediaSessionCompat.Token sessionToken, ComponentName componentName) throws JSONException {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Intrinsics.checkNotNullParameter(mNameSpace, "mNameSpace");
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.a = mAppContext;
        this.b = mNameSpace;
        this.c = mConfig;
        this.d = interfaceC2200041Awp;
        Object systemService = mAppContext.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        this.e = notificationManager;
        this.f = new NotificationFactory(mAppContext, mConfig, sessionToken, componentName);
        this.g = new C2199951Awg();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 958));
        this.k = new IBinder.DeathRecipient() { // from class: X.1Ayu
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() throws JSONException {
                NotificationController notificationController = this.a;
                BinderC2201301Ayr binderC2201301Ayr = notificationController.f11603m;
                if (binderC2201301Ayr != null) {
                    binderC2201301Ayr.unlinkToDeath(notificationController.k, 0);
                }
                notificationController.f11603m = null;
                notificationController.LJ();
                C2198431AuE.LIZJ("NotificationController", "MediaSessionService DeathRecipient.");
            }
        };
        this.l = new ServiceConnection() { // from class: X.1Ays
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName2) throws JSONException {
                NotificationController notificationController = this.a;
                BinderC2201301Ayr binderC2201301Ayr = notificationController.f11603m;
                if (binderC2201301Ayr != null) {
                    binderC2201301Ayr.unlinkToDeath(notificationController.k, 0);
                }
                notificationController.f11603m = null;
                notificationController.LJ();
                C2198431AuE.LIZJ("NotificationController", "onServiceDisconnected to MediaSessionService.");
            }

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName2, IBinder iBinder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    if (iBinder instanceof BinderC2201301Ayr) {
                        NotificationController notificationController = this.a;
                        BinderC2201301Ayr binderC2201301Ayr = (BinderC2201301Ayr) iBinder;
                        notificationController.f11603m = binderC2201301Ayr;
                        if (binderC2201301Ayr != null) {
                            binderC2201301Ayr.linkToDeath(notificationController.k, 0);
                        }
                        this.a.LJIIZILJ();
                        C2198431AuE.LIZJ("NotificationController", "onServiceConnected to MediaSessionService.");
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel(mConfig.LJFF, mConfig.LIZLLL, 2);
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(null);
            notificationChannel.setDescription(mConfig.LJ);
            notificationChannel.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannel);
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.plu.med25.no.not13", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (notificationManager.getNotificationChannel(notificationChannel.getId()) != null) {
                LJIILLIIL();
            }
        }
    }
}
