package com.ss.android.ugc.aweme.floatwindow;

import X.C0H1Y;
import X.C1120330f9Q;
import X.C1669120tQZ;
import X.C1669160tQd;
import X.C2165608Tr;
import X.C840820Wrt;
import X.HandlerC1669140tQb;
import X.ViewOnTouchListenerC1669130tQa;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.IAppMonitorAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.ability.AppMonitorAbility;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.pad.PadBaseAbilityServiceKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FloatWinMgr {
    public static final /* synthetic */ int LJJ = 0;
    public final C2165608Tr LIZ;
    public WindowManager LIZIZ;
    public C1669120tQZ LIZJ;
    public WindowManager.LayoutParams LIZLLL;
    public final Context LJ;
    public Integer LJFF;
    public boolean LJI;
    public Pair<Integer, Integer> LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public final ViewOnTouchListenerC1669130tQa LJIILIIL;
    public final C1120330f9Q LJIILJJIL;
    public final long LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final HandlerC1669140tQb LJIJ;
    public Long LJIJI;
    public Long LJIJJ;
    public boolean LJIJJLI;
    public final Lazy LJIL;

    public final void LIZ() {
        postDelayed(new Runnable() { // from class: X.0tQf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF(false);
            }
        }, 100L);
    }

    public final boolean LJ() {
        C1669120tQZ c1669120tQZ;
        if (!this.LJI && ((c1669120tQZ = this.LIZJ) == null || !c1669120tQZ.isAttachedToWindow())) {
            return false;
        }
        return true;
    }

    public final long LIZLLL() {
        long jLongValue;
        Long l = this.LJIJI;
        long jLongValue2 = 0;
        if (l == null) {
            return 0L;
        }
        l.longValue();
        Long l2 = this.LJIJI;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        Long l3 = this.LJIJJ;
        if (l3 != null) {
            jLongValue2 = l3.longValue();
        }
        if (jLongValue2 > jLongValue) {
            return jLongValue2 - jLongValue;
        }
        return SystemClock.elapsedRealtime() - jLongValue;
    }

    public final void LJII() {
        int screenHeight = ScreenUtils.getScreenHeight(this.LJ);
        int screenWidth = ScreenUtils.getScreenWidth(this.LJ);
        int i = this.LJ.getResources().getConfiguration().orientation;
        if (PadBaseAbilityServiceKt.getPadBaseAbilityService().LIZ()) {
            this.LJIIJ = screenHeight;
            this.LJIIJJI = screenWidth;
        } else if (i != 2 ? i != 1 || screenHeight >= screenWidth : screenHeight <= screenWidth) {
            this.LJIIJ = screenHeight;
            this.LJIIJJI = screenWidth;
        } else {
            this.LJIIJ = screenWidth;
            this.LJIIJJI = screenHeight;
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [X.0tQZ, android.view.View, android.view.ViewGroup] */
    public final Pair<Boolean, Integer> LJIIIIZZ() {
        Triple<Integer, Integer, Float> triple;
        Triple<Integer, Integer, Float> triple2;
        Float third;
        WindowManager windowManager;
        Application application;
        View viewInvoke;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        Integer first;
        Triple<Integer, Integer, Float> triple3;
        Integer second;
        C2165608Tr c2165608Tr = this.LIZ;
        if (c2165608Tr.LIZ == null || (((triple = c2165608Tr.LJI) == null || (first = triple.getFirst()) == null || first.intValue() <= 0 || (triple3 = c2165608Tr.LJI) == null || (second = triple3.getSecond()) == null || second.intValue() <= 0) && ((triple2 = c2165608Tr.LJI) == null || (third = triple2.getThird()) == null || third.floatValue() <= 0.0f))) {
            return new Pair<>(Boolean.FALSE, 1);
        }
        this.LIZ.getClass();
        if (!C1669160tQd.LIZIZ()) {
            return new Pair<>(Boolean.FALSE, 2);
        }
        Object systemService = this.LJ.getSystemService("window");
        Float third2 = null;
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        this.LIZIZ = windowManager;
        if (windowManager == null) {
            return new Pair<>(Boolean.FALSE, 4);
        }
        if (PadBaseAbilityServiceKt.getPadBaseAbilityService().isFold() || PadBaseAbilityServiceKt.getPadBaseAbilityService().isPad()) {
            ScreenUtils.initScreenSize(this.LJ);
        }
        LJII();
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null && (application = topActivity.getApplication()) != null) {
            application.registerActivityLifecycleCallbacks(this.LJIILJJIL);
            final Context context = this.LJ;
            ?? r5 = new FrameLayout(context) { // from class: X.0tQZ
                @Override // android.view.View
                public final void onConfigurationChanged(Configuration configuration) {
                    super.onConfigurationChanged(configuration);
                    final FloatWinMgr floatWinMgr = this;
                    if (floatWinMgr.LJ() && configuration != null) {
                        if (PadBaseAbilityServiceKt.getPadBaseAbilityService().isFold() || PadBaseAbilityServiceKt.getPadBaseAbilityService().isPad()) {
                            ScreenUtils.initScreenSize(floatWinMgr.LJ);
                        }
                        floatWinMgr.LJII();
                        floatWinMgr.LJII = null;
                        floatWinMgr.LJIJ.postDelayed(new Runnable() { // from class: X.0tQg
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                floatWinMgr.LJFF(false);
                            }
                        }, 200L);
                    }
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fl.FloatWinMgr$assembleContentView$rootContainer$1", "com_ss_android_ugc_aweme_floatwindow_FloatWinMgr$assembleContentView$rootContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r5, this.LJIILIIL);
            if (this.LIZ.LIZLLL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r5, new ACListenerS42S0100000_4(this, 293));
            }
            Function0<? extends View> function0 = this.LIZ.LIZ;
            if (function0 != null && (viewInvoke = function0.invoke()) != null) {
                r5.addView(viewInvoke);
                this.LIZJ = r5;
                ViewTreeObserver viewTreeObserver = r5.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.addOnWindowAttachListener(new ViewTreeObserver.OnWindowAttachListener() { // from class: X.0tQc
                        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                        public final void onWindowDetached() {
                        }

                        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                        public final void onWindowAttached() {
                            if (PadBaseAbilityServiceKt.getPadBaseAbilityService().isPad()) {
                                final FloatWinMgr floatWinMgr = this.a;
                                floatWinMgr.LJIJ.postDelayed(new Runnable() { // from class: X.0tQe
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        floatWinMgr.LJII();
                                        floatWinMgr.LJFF(false);
                                    }
                                }, 200L);
                            }
                        }
                    });
                }
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.format = 1;
                layoutParams.flags = 552;
                if (Build.VERSION.SDK_INT >= 26) {
                    layoutParams.type = 2038;
                } else {
                    layoutParams.type = 2002;
                }
                Triple<Integer, Integer, Float> triple4 = this.LIZ.LJI;
                if (triple4 != null) {
                    numValueOf = triple4.getFirst();
                } else {
                    numValueOf = null;
                }
                Triple<Integer, Integer, Float> triple5 = this.LIZ.LJI;
                if (triple5 != null) {
                    numValueOf2 = triple5.getSecond();
                } else {
                    numValueOf2 = null;
                }
                Triple<Integer, Integer, Float> triple6 = this.LIZ.LJI;
                if (triple6 != null) {
                    third2 = triple6.getThird();
                }
                if (numValueOf == null || numValueOf2 == null) {
                    if (numValueOf != null && third2 != null) {
                        numValueOf2 = Integer.valueOf((int) ((numValueOf.intValue() * 1.0f) / third2.floatValue()));
                    } else if (numValueOf2 != null && third2 != null) {
                        numValueOf = Integer.valueOf((int) (numValueOf2.intValue() * 1.0f * third2.floatValue()));
                    }
                }
                int iIntValue2 = CameraPositionSearchWaitTime.DEFAULT;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = CameraPositionSearchWaitTime.DEFAULT;
                }
                layoutParams.width = iIntValue;
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                }
                layoutParams.height = iIntValue2;
                layoutParams.gravity = 8388659;
                C2165608Tr c2165608Tr2 = this.LIZ;
                Integer num = c2165608Tr2.LJIIIIZZ;
                if (num != null) {
                    layoutParams.x = num.intValue();
                } else {
                    layoutParams.x = (this.LJIIJJI - layoutParams.width) - c2165608Tr2.LJII;
                }
                Integer num2 = this.LIZ.LJIIIZ;
                if (num2 != null) {
                    layoutParams.y = num2.intValue();
                } else {
                    layoutParams.y = 0;
                }
                this.LIZLLL = layoutParams;
                WindowManager windowManager2 = this.LIZIZ;
                if (windowManager2 != null) {
                    C1669120tQZ c1669120tQZ = this.LIZJ;
                    WindowViewHook.onWindowViewAdded(new Object[]{c1669120tQZ, layoutParams});
                    windowManager2.addView(c1669120tQZ, layoutParams);
                }
                this.LJI = true;
                this.LJIJI = Long.valueOf(SystemClock.elapsedRealtime());
                Function0<Unit> function02 = this.LIZ.LIZIZ;
                if (function02 != null) {
                    function02.invoke();
                }
                sendEmptyMessageDelayed(this.LJIILLIIL, this.LJIILL);
                if (this.LIZ.LJIILIIL != null) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    intentFilter.addAction("android.intent.action.USER_PRESENT");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LJ, (BroadcastReceiver) this.LJIL.getValue(), intentFilter);
                    this.LJIJJLI = true;
                }
                C2165608Tr c2165608Tr3 = this.LIZ;
                if (c2165608Tr3.LJIIJJI) {
                    sendEmptyMessageDelayed(this.LJIIZILJ, c2165608Tr3.LJIIL);
                }
                return new Pair<>(Boolean.TRUE, 0);
            }
            return new Pair<>(Boolean.FALSE, 1);
        }
        return new Pair<>(Boolean.FALSE, 4);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tQa] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0f9Q] */
    public FloatWinMgr(C2165608Tr config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        Context contextLIZJ = C840820Wrt.LIZJ();
        this.LJ = contextLIZJ;
        this.LJFF = 1;
        ViewConfiguration.get(contextLIZJ).getScaledTouchSlop();
        this.LJIIJ = UIUtils.getScreenHeight(contextLIZJ);
        this.LJIIJJI = UIUtils.getScreenWidth(contextLIZJ);
        this.LJIILIIL = new View.OnTouchListener() { // from class: X.0tQa
            public float a;
            public float b;

            {
                UIUtils.getStatusBarHeight(this.c.LJ);
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Function0<Unit> function0;
                if (motionEvent == null) {
                    return false;
                }
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            int rawX = (int) (motionEvent.getRawX() - this.a);
                            int rawY = (int) (motionEvent.getRawY() - this.b);
                            WindowManager.LayoutParams layoutParams = this.c.LIZLLL;
                            if (layoutParams == null) {
                                return false;
                            }
                            if (Math.abs(rawX) > 5 || Math.abs(rawY) > 5) {
                                FloatWinMgr floatWinMgr = this.c;
                                floatWinMgr.LJIIL = true;
                                floatWinMgr.LJIIIIZZ = true;
                                if (!floatWinMgr.LJIIIZ) {
                                    Function0<Unit> function02 = floatWinMgr.LIZ.LJ;
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                    this.c.LJIIIZ = true;
                                }
                                C2165608Tr c2165608Tr = this.c.LIZ;
                                int i = layoutParams.x + rawX;
                                int i2 = layoutParams.y + rawY;
                                c2165608Tr.getClass();
                                this.c.LJIIIZ(Integer.valueOf(i), Integer.valueOf(i2));
                            }
                            this.a = motionEvent.getRawX();
                            this.b = motionEvent.getRawY();
                        }
                    } else {
                        FloatWinMgr floatWinMgr2 = this.c;
                        if (floatWinMgr2.LJIIL) {
                            floatWinMgr2.LIZ.getClass();
                            this.c.LJFF(true);
                        }
                        FloatWinMgr floatWinMgr3 = this.c;
                        if (floatWinMgr3.LJIIIZ && (function0 = floatWinMgr3.LIZ.LJFF) != null) {
                            function0.invoke();
                        }
                    }
                } else {
                    FloatWinMgr floatWinMgr4 = this.c;
                    floatWinMgr4.LJIIL = false;
                    floatWinMgr4.LJIIIZ = false;
                    this.a = motionEvent.getRawX();
                    this.b = motionEvent.getRawY();
                    this.c.LJII();
                }
                return this.c.LJIIL;
            }
        };
        this.LJIILJJIL = new Application.ActivityLifecycleCallbacks() { // from class: X.0f9Q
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
                    this.a.LIZIZ(null, null);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                FloatWinMgr floatWinMgr = this.a;
                if (floatWinMgr.LIZ.LJIIJJI && floatWinMgr.LJ()) {
                    floatWinMgr.LIZIZ(null, null);
                }
            }
        };
        this.LJIILL = 500L;
        this.LJIILLIIL = 1;
        this.LJIIZILJ = 2;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0tQb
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
                if (!this.r.LJ()) {
                    return;
                }
                int i = msg.what;
                FloatWinMgr floatWinMgr = this.r;
                if (i == floatWinMgr.LJIILLIIL) {
                    if (floatWinMgr.LJ() && C19591011e5.LIZLLL(floatWinMgr.LJ)) {
                        FloatWinMgr floatWinMgr2 = this.r;
                        floatWinMgr2.LJIJ.sendEmptyMessageDelayed(floatWinMgr2.LJIILLIIL, floatWinMgr2.LJIILL);
                        return;
                    } else {
                        this.r.LIZIZ(null, null);
                        return;
                    }
                }
                if (i != floatWinMgr.LJIIZILJ) {
                    return;
                }
                IAppMonitorAbility iAppMonitorAbilityLIZJ = AppMonitorAbility.LIZJ();
                Intrinsics.checkNotNull(iAppMonitorAbilityLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.IAppMonitorAbility");
                if (iAppMonitorAbilityLIZJ.isAppBackground()) {
                    sendEmptyMessageDelayed(this.r.LJIIZILJ, 300L);
                    return;
                }
                FloatWinMgr floatWinMgr3 = this.r;
                if (!floatWinMgr3.LIZ.LJIIJJI || !floatWinMgr3.LJ()) {
                    return;
                }
                floatWinMgr3.LIZIZ(null, null);
            }
        };
        QmiHandler.setName2(transmitHandler, "FloatWinMgr_<init>_H");
        this.LJIJ = (HandlerC1669140tQb) transmitHandler;
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 115));
    }

    public final void LJI(int i) {
        WindowManager.LayoutParams layoutParams = this.LIZLLL;
        if (layoutParams == null) {
            return;
        }
        int i2 = this.LIZ.LJII;
        int statusBarHeight = (((this.LJIIJ - i) - layoutParams.height) - i2) - UIUtils.getStatusBarHeight(this.LJ);
        if (layoutParams.y < statusBarHeight) {
            this.LJII = null;
            return;
        }
        this.LJII = new Pair<>(Integer.valueOf(layoutParams.x), Integer.valueOf(layoutParams.y));
        if (statusBarHeight < 0) {
            statusBarHeight = Math.max(statusBarHeight, i2);
        }
        LJIIIZ(Integer.valueOf(layoutParams.x), Integer.valueOf(statusBarHeight));
        this.LJIIIIZZ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r14) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.floatwindow.FloatWinMgr.LJFF(boolean):void");
    }

    public final void LJIIJJI(int i, int i2) {
        WindowManager windowManager;
        if (LJ() && (windowManager = this.LIZIZ) != null) {
            C1669120tQZ c1669120tQZ = this.LIZJ;
            WindowManager.LayoutParams layoutParams = this.LIZLLL;
            if (layoutParams != null) {
                layoutParams.width = i;
                layoutParams.height = i2;
            } else {
                layoutParams = null;
            }
            windowManager.updateViewLayout(c1669120tQZ, layoutParams);
        }
    }

    public final void LJIIIZ(Integer num, Integer num2) {
        if (!LJ() || this.LIZLLL == null) {
            return;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            WindowManager.LayoutParams layoutParams = this.LIZLLL;
            if (layoutParams != null) {
                layoutParams.x = iIntValue;
            }
        }
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            WindowManager.LayoutParams layoutParams2 = this.LIZLLL;
            if (layoutParams2 != null) {
                layoutParams2.y = iIntValue2;
            }
        }
        try {
            WindowManager windowManager = this.LIZIZ;
            if (windowManager != null) {
                windowManager.updateViewLayout(this.LIZJ, this.LIZLLL);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fl.flo14", "upos1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIIJ(float f, int i) {
        int i2;
        int iMin;
        if (!LJ()) {
            return;
        }
        C1669120tQZ c1669120tQZ = this.LIZJ;
        if (c1669120tQZ instanceof ViewGroup) {
            Intrinsics.checkNotNull(c1669120tQZ, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1669120tQZ, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                WindowManager.LayoutParams layoutParams = this.LIZLLL;
                int i3 = 0;
                if (layoutParams != null) {
                    i2 = layoutParams.width;
                    i3 = layoutParams.height;
                } else {
                    i2 = 0;
                }
                int iMin2 = -1;
                if (f > 1.0f) {
                    iMin2 = Math.min((int) (i3 * f), i2);
                    iMin = -1;
                } else {
                    iMin = Math.min((int) (i2 / f), i3);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new FrameLayout.LayoutParams(iMin2, iMin, 17));
            }
        }
    }

    public final void LIZIZ(Bundle bundle, Function1<? super String, Unit> function1) {
        boolean zIsAttachedToWindow;
        Application application;
        if (!LJ()) {
            return;
        }
        C1669120tQZ c1669120tQZ = this.LIZJ;
        if (c1669120tQZ != null) {
            zIsAttachedToWindow = c1669120tQZ.isAttachedToWindow();
        } else {
            zIsAttachedToWindow = false;
        }
        if (zIsAttachedToWindow) {
            try {
                WindowManager windowManager = this.LIZIZ;
                if (windowManager != null) {
                    C1669120tQZ c1669120tQZ2 = this.LIZJ;
                    WindowViewHook.onWindowViewRemoved(new Object[]{c1669120tQZ2});
                    windowManager.removeView(c1669120tQZ2);
                }
                C1669120tQZ c1669120tQZ3 = this.LIZJ;
                if ((c1669120tQZ3 instanceof FrameLayout) && c1669120tQZ3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1669120tQZ3);
                }
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fl.flo14", "dis", "java/lang/RuntimeException", ProfileManager.VERSION);
                if (function1 != null) {
                    function1.invoke(e.getMessage());
                }
            }
        }
        if (ActivityStack.getTopActivity() == null) {
            return;
        }
        if (this.LJI) {
            this.LJIJJ = Long.valueOf(SystemClock.elapsedRealtime());
            Function1<? super Bundle, Unit> function12 = this.LIZ.LIZJ;
            if (function12 != null) {
                function12.invoke(bundle);
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null && (application = topActivity.getApplication()) != null) {
                application.unregisterActivityLifecycleCallbacks(this.LJIILJJIL);
            }
            if (this.LJIJJLI) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.LJ, (C0H1Y) this.LJIL.getValue());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fl.flo14", "unregscrrec4", "java/lang/Throwable", ProfileManager.VERSION);
                }
                this.LJIJJLI = false;
            }
        }
        this.LJI = false;
    }
}
