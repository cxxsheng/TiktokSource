package com.ss.android.ugc.aweme.o.pip.floatwindow;

import X.C08LX;
import X.C1683430tne;
import X.C1683450tng;
import X.C438180H0b;
import X.HandlerC1683400tnb;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.o.pip.floatwindow.OFloatWindow;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OFloatWindow {
    public static final /* synthetic */ int LJIJI = 0;
    public C1683430tne LIZ;
    public WindowManager LIZIZ;
    public C08LX LIZJ;
    public View LIZLLL;
    public WindowManager.LayoutParams LJ;
    public final Context LJFF;
    public Integer LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public final C1683450tng LJIIJ;
    public final long LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final HandlerC1683400tnb LJIILJJIL;
    public Long LJIILL;
    public Long LJIILLIIL;
    public boolean LJIIZILJ;
    public final Lazy LJIJ;

    public final boolean LIZJ() {
        C08LX c08lx;
        if (!this.LJII && ((c08lx = this.LIZJ) == null || !c08lx.isAttachedToWindow())) {
            return false;
        }
        return true;
    }

    public final long LIZIZ() {
        long jLongValue;
        Long l = this.LJIILL;
        long jLongValue2 = 0;
        if (l == null) {
            return 0L;
        }
        l.longValue();
        Long l2 = this.LJIILL;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        Long l3 = this.LJIILLIIL;
        if (l3 != null) {
            jLongValue2 = l3.longValue();
        }
        if (jLongValue2 > jLongValue) {
            return jLongValue2 - jLongValue;
        }
        return SystemClock.elapsedRealtime() - jLongValue;
    }

    public final void LJ() {
        int screenHeight = ScreenUtils.getScreenHeight(this.LJFF);
        int screenWidth = ScreenUtils.getScreenWidth(this.LJFF);
        int i = this.LJFF.getResources().getConfiguration().orientation;
        if (i != 2 ? i != 1 || screenHeight >= screenWidth : screenHeight <= screenWidth) {
            this.LJIIIIZZ = screenHeight;
            this.LJIIIZ = screenWidth;
        } else {
            this.LJIIIIZZ = screenWidth;
            this.LJIIIZ = screenHeight;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tng] */
    public OFloatWindow(C1683430tne config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        this.LJFF = applicationContext;
        this.LJI = 1;
        this.LJIIIIZZ = UIUtils.getScreenHeight(applicationContext);
        this.LJIIIZ = UIUtils.getScreenWidth(applicationContext);
        this.LJIIJ = new Application.ActivityLifecycleCallbacks() { // from class: X.0tng
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (ActivityStack.getTopActivity() == null) {
                    OFloatWindow.LIZ(this.a, null, 3);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                OFloatWindow oFloatWindow = this.a;
                if (oFloatWindow.LIZ.LJIIJ && oFloatWindow.LIZJ()) {
                    OFloatWindow.LIZ(oFloatWindow, null, 3);
                }
            }
        };
        this.LJIIJJI = 500L;
        this.LJIIL = 1;
        this.LJIILIIL = 2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0tnb
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (!this.r.LIZJ()) {
                    return;
                }
                int i = msg.what;
                OFloatWindow oFloatWindow = this.r;
                if (i == oFloatWindow.LJIIL) {
                    if (oFloatWindow.LIZJ() && C11XX.LIZ(oFloatWindow.LJFF)) {
                        OFloatWindow oFloatWindow2 = this.r;
                        oFloatWindow2.LJIILJJIL.sendEmptyMessageDelayed(oFloatWindow2.LJIIL, oFloatWindow2.LJIIJJI);
                        return;
                    } else {
                        OFloatWindow.LIZ(this.r, null, 3);
                        return;
                    }
                }
                if (i != oFloatWindow.LJIILIIL) {
                    return;
                }
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    OFloatWindow oFloatWindow3 = this.r;
                    sendEmptyMessageDelayed(oFloatWindow3.LJIILIIL, oFloatWindow3.LIZ.LJIIJJI);
                    return;
                }
                OFloatWindow oFloatWindow4 = this.r;
                if (!oFloatWindow4.LIZ.LJIIJ || !oFloatWindow4.LIZJ()) {
                    return;
                }
                OFloatWindow.LIZ(oFloatWindow4, null, 3);
            }
        };
        QmiHandler.setName2(transmitHandler, "OFloatWindow_<init>_H");
        this.LJIILJJIL = (HandlerC1683400tnb) transmitHandler;
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 128));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(boolean r14) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.pip.floatwindow.OFloatWindow.LIZLLL(boolean):void");
    }

    public final void LJFF(Integer num, Integer num2) {
        if (!LIZJ() || this.LJ == null) {
            return;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            WindowManager.LayoutParams layoutParams = this.LJ;
            if (layoutParams != null) {
                layoutParams.x = iIntValue;
            }
        }
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            WindowManager.LayoutParams layoutParams2 = this.LJ;
            if (layoutParams2 != null) {
                layoutParams2.y = iIntValue2;
            }
        }
        try {
            WindowManager windowManager = this.LIZIZ;
            if (windowManager != null) {
                windowManager.updateViewLayout(this.LIZJ, this.LJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.pip.fl.ofl1", "upos1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ(OFloatWindow oFloatWindow, Bundle bundle, int i) {
        boolean zIsAttachedToWindow;
        Application application;
        if ((i & 1) != 0) {
            bundle = null;
        }
        if (oFloatWindow.LIZJ()) {
            C08LX c08lx = oFloatWindow.LIZJ;
            if (c08lx != null) {
                zIsAttachedToWindow = c08lx.isAttachedToWindow();
            } else {
                zIsAttachedToWindow = false;
            }
            if (zIsAttachedToWindow) {
                try {
                    WindowManager windowManager = oFloatWindow.LIZIZ;
                    if (windowManager != null) {
                        C08LX c08lx2 = oFloatWindow.LIZJ;
                        WindowViewHook.onWindowViewRemoved(new Object[]{c08lx2});
                        windowManager.removeView(c08lx2);
                    }
                    C08LX c08lx3 = oFloatWindow.LIZJ;
                    if ((c08lx3 instanceof FrameLayout) && c08lx3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c08lx3);
                    }
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.pip.fl.ofl1", "dis", "java/lang/RuntimeException", ProfileManager.VERSION);
                }
            }
            if (ActivityStack.getTopActivity() != null) {
                if (oFloatWindow.LJII) {
                    oFloatWindow.LJIILLIIL = Long.valueOf(SystemClock.elapsedRealtime());
                    Function1<? super Bundle, Unit> function1 = oFloatWindow.LIZ.LIZJ;
                    if (function1 != null) {
                        function1.invoke(bundle);
                    }
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null && (application = topActivity.getApplication()) != null) {
                        application.unregisterActivityLifecycleCallbacks(oFloatWindow.LJIIJ);
                    }
                    if (oFloatWindow.LJIIZILJ) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(oFloatWindow.LJFF, (C438180H0b) oFloatWindow.LJIJ.getValue());
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.pip.fl.ofl1", "unregscrrec4", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        oFloatWindow.LJIIZILJ = false;
                    }
                }
                oFloatWindow.LJII = false;
            }
        }
    }
}
