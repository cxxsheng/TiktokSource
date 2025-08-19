package com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast;

import X.C06U6;
import X.C1740710vI2;
import X.C1846230y2E;
import X.C303660BoX;
import X.InterfaceC1352570lC0;
import X.InterfaceC1846250y2G;
import X.InterfaceC1846360y2R;
import X.InterfaceC840350Wr8;
import X.InterpolatorC1846340y2P;
import X.RunnableC1846280y2J;
import Y.ACListenerS41S0100000_3;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS228S0200000_36;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast;
import com.ss.android.ugc.aweme.im.service.share.IBottomToast;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class BottomToast implements IBottomToast {
    public static final int LJJIIZ = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), -8.5f);
    public static final Lazy<Integer> LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(731));
    public final Context LIZIZ;
    public final View LIZJ;
    public final ScrollLayout LIZLLL;
    public final WindowManager LJ;
    public final WindowManager.LayoutParams LJFF;
    public ViewGroup LJI;
    public ViewGroup.MarginLayoutParams LJII;
    public final RelativeLayout.LayoutParams LJIIIIZZ;
    public final FrameLayout.LayoutParams LJIIIZ;
    public final C1846230y2E LJIIJ;
    public final TransmitHandler LJIIJJI;
    public int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public final int LJIL;
    public Runnable LJJ;
    public final RunnableC1846280y2J LJJI;
    public ValueAnimator LJJIFFI;
    public ValueAnimator LJJII;
    public InterfaceC1846360y2R LJJIII;
    public boolean LJJIIJ;
    public C06U6 LJJIIJZLJL;

    public final int LIZLLL() {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.LJII;
        if (marginLayoutParams != null) {
            Intrinsics.checkNotNull(marginLayoutParams);
            return marginLayoutParams.bottomMargin;
        }
        return this.LJFF.y;
    }

    public final void LJIIJ() {
        try {
            LJIIIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.bot8.bot9", "uwipos", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static class BottomToastBuilder implements IBottomToast.IBottomToastBuilder {
        public final Context LIZ;
        public final Lazy LIZIZ;
        public int LIZJ;
        public int LIZLLL;
        public boolean LJ;
        public int LJFF;
        public int LJI;
        public C06U6 LJII;
        public InterfaceC1846360y2R LJIIIIZZ;
        public final boolean LJIIIZ;
        public View LJIIJ;
        public View LJIIJJI;
        public FrameLayout.LayoutParams LJIIL;
        public Map<String, ? extends Object> LJIILIIL;
        public IBottomToast.ShareFloatingAnimator LJIILJJIL;
        public IBottomToast.ShareFloatingAnimator LJIILL;

        public static boolean LIZJ(int i, int i2) {
            return (i & i2) == i2;
        }

        public static int LIZIZ() {
            Window window;
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity == null || (window = topActivity.getWindow()) == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) == null || !C303660BoX.LIZ(topActivity)) {
                return 0;
            }
            return BottomToast.LJJIIZI.getValue().intValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final IBottomToast show() {
            final BottomToast bottomToast;
            ValueAnimator valueAnimator;
            ValueAnimator valueAnimator2;
            boolean z;
            boolean z2;
            boolean z3;
            Context context = this.LIZ;
            if (context == null) {
                bottomToast = null;
            } else {
                Intrinsics.checkNotNull(context);
                C1846230y2E c1846230y2E = new C1846230y2E(context);
                int i = this.LIZJ;
                if (i > 0) {
                    c1846230y2E.LIZ = i;
                }
                int i2 = this.LIZLLL;
                if (i2 == 0) {
                    c1846230y2E.LIZIZ = ((Number) this.LIZIZ.getValue()).intValue() + LIZIZ() + BottomToast.LJJIIZ;
                } else {
                    c1846230y2E.LIZIZ = i2 + LIZIZ();
                }
                if (this.LJIIJJI == null) {
                    this.LJIIJJI = new TextView(this.LIZ);
                }
                Context context2 = this.LIZ;
                Intrinsics.checkNotNull(context2);
                View view = this.LJIIJJI;
                Intrinsics.checkNotNull(view);
                FrameLayout.LayoutParams layoutParams = this.LJIIL;
                IBottomToast.LIZ.getClass();
                bottomToast = new BottomToast(context2, view, layoutParams, c1846230y2E);
                KeyEvent.Callback callback = this.LJIIJJI;
                if (callback instanceof InterfaceC1352570lC0) {
                    Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.share.IBottomToast.IUpdateContentView");
                    ((InterfaceC1352570lC0) callback).LIZ(this.LJIILIIL);
                }
                InterfaceC1846360y2R interfaceC1846360y2R = this.LJIIIIZZ;
                if (interfaceC1846360y2R != null) {
                    Intrinsics.checkNotNull(interfaceC1846360y2R);
                    bottomToast.LJJIII = interfaceC1846360y2R;
                }
                C06U6 c06u6 = this.LJII;
                if (c06u6 != null) {
                    Intrinsics.checkNotNull(c06u6);
                    bottomToast.LJJIIJZLJL = c06u6;
                    View view2 = bottomToast.LIZJ;
                    if (view2 instanceof InterfaceC1846250y2G) {
                        View contentClickView = ((InterfaceC1846250y2G) view2).getContentClickView();
                        if (contentClickView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(contentClickView, new ACListenerS41S0100000_3(bottomToast, 359));
                        }
                    } else if (view2 != 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(bottomToast, 360));
                    }
                }
                View view3 = this.LJIIJ;
                if (view3 != null && ((view3 instanceof FrameLayout) || (view3 instanceof RelativeLayout))) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    bottomToast.LJI = viewGroup;
                    bottomToast.LJ(viewGroup);
                }
                if (this.LJ) {
                    c1846230y2E.LIZIZ = this.LIZLLL;
                }
                int i3 = this.LJFF;
                boolean z4 = false;
                if (i3 != 15) {
                    if (!LIZJ(i3, IBottomToast.Companion.SlideDirection.LEFT_SLIDE.getValue()) && !LIZJ(this.LJFF, IBottomToast.Companion.SlideDirection.RIGHT_SLIDE.getValue())) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    bottomToast.LJIILL = z2;
                    if (!LIZJ(this.LJFF, IBottomToast.Companion.SlideDirection.UP_SLIDE.getValue()) && !LIZJ(this.LJFF, IBottomToast.Companion.SlideDirection.DOWN_SLIDE.getValue())) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    bottomToast.LJIILLIIL = z3;
                }
                int i4 = this.LJI;
                if (i4 != 15) {
                    if (!LIZJ(i4, IBottomToast.Companion.SlideDirection.LEFT_SLIDE.getValue()) && !LIZJ(this.LJI, IBottomToast.Companion.SlideDirection.RIGHT_SLIDE.getValue())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    bottomToast.LJIIZILJ = z;
                    if (LIZJ(this.LJI, IBottomToast.Companion.SlideDirection.UP_SLIDE.getValue()) || LIZJ(this.LJI, IBottomToast.Companion.SlideDirection.DOWN_SLIDE.getValue())) {
                        z4 = true;
                    }
                    bottomToast.LJIJ = z4;
                }
                IBottomToast.ShareFloatingAnimator shareFloatingAnimator = this.LJIILJJIL;
                if (shareFloatingAnimator != null) {
                    bottomToast.LJJIFFI = ValueAnimator.ofFloat(0.0f, 1.0f);
                    bottomToast.LIZLLL();
                    ValueAnimator valueAnimator3 = bottomToast.LJJIFFI;
                    if (valueAnimator3 != null) {
                        valueAnimator3.addUpdateListener(new AUListenerS228S0200000_36(shareFloatingAnimator, bottomToast, 10));
                    }
                    TimeInterpolator timeInterpolator = shareFloatingAnimator.LIZLLL;
                    if (timeInterpolator != null && (valueAnimator2 = bottomToast.LJJIFFI) != null) {
                        valueAnimator2.setInterpolator(timeInterpolator);
                    }
                    ValueAnimator valueAnimator4 = bottomToast.LJJIFFI;
                    if (valueAnimator4 != null) {
                        valueAnimator4.setDuration(shareFloatingAnimator.LIZ);
                    }
                }
                final IBottomToast.ShareFloatingAnimator shareFloatingAnimator2 = this.LJIILL;
                if (shareFloatingAnimator2 != null) {
                    bottomToast.LJJII = ValueAnimator.ofFloat(0.0f, 1.0f);
                    final int iLIZLLL = bottomToast.LIZLLL();
                    ValueAnimator valueAnimator5 = bottomToast.LJJII;
                    if (valueAnimator5 != null) {
                        valueAnimator5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0y2D
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Object animatedValue = animation.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue = ((Float) animatedValue).floatValue();
                                int i5 = -bottomToast.LIZLLL.getMeasuredHeight();
                                int i6 = (int) ((fFloatValue * (i5 - r1)) + iLIZLLL);
                                BottomToast bottomToast2 = bottomToast;
                                bottomToast2.LJFF.y = i6;
                                ViewGroup.MarginLayoutParams marginLayoutParams = bottomToast2.LJII;
                                if (marginLayoutParams != null) {
                                    marginLayoutParams.bottomMargin = i6;
                                }
                                View view4 = bottomToast2.LIZJ;
                                IBottomToast.ShareFloatingAnimator shareFloatingAnimator3 = shareFloatingAnimator2;
                                float f = shareFloatingAnimator3.LIZIZ;
                                view4.setAlpha(f + ((shareFloatingAnimator3.LIZJ - f) * i6));
                                bottomToast.LJIIJ();
                            }
                        });
                    }
                    ValueAnimator valueAnimator6 = bottomToast.LJJII;
                    if (valueAnimator6 != null) {
                        valueAnimator6.setDuration(shareFloatingAnimator2.LIZ);
                    }
                    TimeInterpolator timeInterpolator2 = shareFloatingAnimator2.LIZLLL;
                    if (timeInterpolator2 != null && (valueAnimator = bottomToast.LJJII) != null) {
                        valueAnimator.setInterpolator(timeInterpolator2);
                    }
                }
                bottomToast.LJJIIJ = this.LJIIIZ;
            }
            if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                if (bottomToast == null || !bottomToast.LJI()) {
                    return null;
                }
            } else {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BottomToast$BottomToastBuilder_show");
                transmitHandler.post(new Runnable() { // from class: X.0y2F
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BottomToast bottomToast2 = bottomToast;
                        if (bottomToast2 != null) {
                            bottomToast2.LJI();
                        }
                    }
                });
            }
            return bottomToast;
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final BottomToastBuilder LIZ(Map map) {
            this.LJIILIIL = map;
            return this;
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final IBottomToast.IBottomToastBuilder setAutoDismissTime(int i) {
            this.LIZJ = i;
            return this;
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final IBottomToast.IBottomToastBuilder setIsCustomBottomMargin(boolean z) {
            this.LJ = z;
            return this;
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final IBottomToast.IBottomToastBuilder setMarginBottomTop(int i) {
            this.LIZLLL = i;
            return this;
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final IBottomToast.IBottomToastBuilder setRootView(View view) {
            this.LJIIJ = view;
            return this;
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final IBottomToast.IBottomToastBuilder setSlideDirection(int i) {
            this.LJFF = i;
            return this;
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final IBottomToast.IBottomToastBuilder setSlideVanishDirection(int i) {
            this.LJI = i;
            return this;
        }

        public final BottomToastBuilder LIZLLL(C06U6 l) {
            Intrinsics.checkNotNullParameter(l, "l");
            this.LJII = l;
            return this;
        }

        public final BottomToastBuilder LJ(InterfaceC1846360y2R l) {
            Intrinsics.checkNotNullParameter(l, "l");
            this.LJIIIIZZ = l;
            return this;
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final IBottomToast.IBottomToastBuilder setEnterAnimator(IBottomToast.ShareFloatingAnimator floatingAnimator) {
            Intrinsics.checkNotNullParameter(floatingAnimator, "floatingAnimator");
            this.LJIILJJIL = floatingAnimator;
            return this;
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast.IBottomToastBuilder
        public final IBottomToast.IBottomToastBuilder setExitAnimator(IBottomToast.ShareFloatingAnimator floatingAnimator) {
            Intrinsics.checkNotNullParameter(floatingAnimator, "floatingAnimator");
            this.LJIILL = floatingAnimator;
            return this;
        }

        public BottomToastBuilder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(context, 572));
            this.LIZ = context;
            this.LIZJ = 3500;
            IBottomToast.LIZ.getClass();
            this.LJIIIZ = true;
        }
    }

    public final void LIZ() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(LIZLLL(), this.LJIILJJIL);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 110));
        valueAnimatorOfInt.setInterpolator(new InterpolatorC1846340y2P());
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
    }

    public final void LJIIIZ() {
        ViewParent parent;
        ViewGroup viewGroup;
        if (this.LJI != null) {
            ScrollLayout scrollLayout = this.LIZLLL;
            if (scrollLayout != null) {
                parent = scrollLayout.getParent();
            } else {
                parent = null;
            }
            if (Intrinsics.areEqual(parent, this.LJI) && (viewGroup = this.LJI) != null) {
                viewGroup.updateViewLayout(this.LIZLLL, this.LJII);
                return;
            }
            return;
        }
        this.LJ.updateViewLayout(this.LIZLLL, this.LJFF);
    }

    public final boolean LJI() {
        try {
            Context context = this.LIZIZ;
            if (context instanceof Activity) {
                IBottomToast.LIZ.getClass();
                IBottomToast.Companion.LIZIZ();
            }
            ViewGroup viewGroup = this.LJI;
            if (viewGroup != null) {
                viewGroup.addView(this.LIZLLL, this.LJII);
            } else {
                WindowManager windowManager = this.LJ;
                ScrollLayout scrollLayout = this.LIZLLL;
                WindowManager.LayoutParams layoutParams = this.LJFF;
                WindowViewHook.onWindowViewAdded(new Object[]{scrollLayout, layoutParams});
                windowManager.addView(scrollLayout, layoutParams);
            }
            Runnable runnable = new Runnable() { // from class: X.0y2I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i = 0;
                    this.a.LIZLLL.setCanTouch(false);
                    BottomToast bottomToast = this.a;
                    if (bottomToast.LJJIFFI == null) {
                        int[] iArr = new int[2];
                        iArr[0] = bottomToast.LIZLLL();
                        C1846230y2E c1846230y2E = bottomToast.LJIIJ;
                        if (c1846230y2E != null) {
                            i = c1846230y2E.LIZIZ;
                        }
                        iArr[1] = i;
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
                        if (valueAnimatorOfInt != null) {
                            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(bottomToast, 112));
                            valueAnimatorOfInt.setInterpolator(new InterpolatorC1846340y2P());
                            valueAnimatorOfInt.setDuration(600L);
                        }
                        Intrinsics.checkNotNull(valueAnimatorOfInt);
                        bottomToast.LJJIFFI = valueAnimatorOfInt;
                    }
                    ValueAnimator valueAnimator = this.a.LJJIFFI;
                    if (valueAnimator != null) {
                        final BottomToast bottomToast2 = this.a;
                        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.0y2K
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationCancel(animation);
                                bottomToast2.LIZLLL.setCanTouch(true);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                InterfaceC1846360y2R interfaceC1846360y2R = bottomToast2.LJJIII;
                                if (interfaceC1846360y2R != null) {
                                    interfaceC1846360y2R.LIZ();
                                }
                                super.onAnimationEnd(animation);
                                bottomToast2.LIZLLL.setCanTouch(true);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationStart(animation);
                                bottomToast2.LIZLLL.setCanTouch(false);
                            }
                        });
                    }
                    ValueAnimator valueAnimator2 = this.a.LJJIFFI;
                    if (valueAnimator2 != null) {
                        valueAnimator2.start();
                    }
                }
            };
            this.LJJ = runnable;
            ScrollLayout scrollLayout2 = this.LIZLLL;
            if (scrollLayout2 != null) {
                TimonTransmit.android_view_View_post(scrollLayout2, runnable);
            }
            IBottomToast.Companion companion = IBottomToast.LIZ;
            companion.getClass();
            this.LJIJJLI = true;
            this.LIZLLL.setOnScrollListener(new InterfaceC840350Wr8() { // from class: X.0y2H
                @Override // X.InterfaceC840350Wr8
                public final void LIZ(int i, boolean z) {
                    Logger.debug();
                    ValueAnimator valueAnimator = this.LIZ.LJJIFFI;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        return;
                    }
                    ValueAnimator valueAnimator2 = this.LIZ.LJJII;
                    if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                        return;
                    }
                    if (i == 0) {
                        BottomToast bottomToast = this.LIZ;
                        if (bottomToast.LJIIZILJ) {
                            bottomToast.LIZIZ(!z);
                        }
                    } else {
                        int i2 = this.LIZ.LJIL;
                        IBottomToast.LIZ.getClass();
                        if (i2 != 1 ? z : !z) {
                            BottomToast bottomToast2 = this.LIZ;
                            if (bottomToast2.LJIILLIIL) {
                                bottomToast2.LIZ();
                            }
                        } else {
                            BottomToast bottomToast3 = this.LIZ;
                            if (bottomToast3.LJIJ) {
                                bottomToast3.LIZJ(false, true);
                            }
                        }
                    }
                    BottomToast bottomToast4 = this.LIZ;
                    bottomToast4.LJIJI = false;
                    if (bottomToast4.LJIJJ) {
                        bottomToast4.LJIIJJI.postDelayed(bottomToast4.LJJI, 200L);
                    }
                }

                @Override // X.InterfaceC840350Wr8
                public final void LIZIZ(float f, float f2, int i) {
                    Logger.debug();
                    ValueAnimator valueAnimator = this.LIZ.LJJIFFI;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        return;
                    }
                    ValueAnimator valueAnimator2 = this.LIZ.LJJII;
                    if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                        return;
                    }
                    BottomToast bottomToast = this.LIZ;
                    int i2 = -((int) f2);
                    bottomToast.LJIIL = i2;
                    if (i == 0) {
                        if (bottomToast.LJIILL) {
                            bottomToast.LIZJ.setTranslationX(i2);
                            BottomToast bottomToast2 = this.LIZ;
                            bottomToast2.LJIIIIZZ(bottomToast2.LJIIL);
                        }
                    } else if (bottomToast.LJIILLIIL) {
                        int i3 = bottomToast.LJIL;
                        IBottomToast.LIZ.getClass();
                        if (i3 == 1) {
                            BottomToast bottomToast3 = this.LIZ;
                            bottomToast3.LJII(bottomToast3.LIZLLL() - ((int) f));
                        } else {
                            BottomToast bottomToast4 = this.LIZ;
                            bottomToast4.LJII(bottomToast4.LIZLLL() + ((int) f));
                        }
                        int iLIZLLL = this.LIZ.LIZLLL();
                        BottomToast bottomToast5 = this.LIZ;
                        int i4 = bottomToast5.LJIILIIL;
                        if (iLIZLLL < i4) {
                            bottomToast5.LJII(i4);
                        }
                        int iLIZLLL2 = this.LIZ.LIZLLL();
                        BottomToast bottomToast6 = this.LIZ;
                        int i5 = bottomToast6.LJIILJJIL;
                        if (iLIZLLL2 > i5) {
                            bottomToast6.LJII(i5);
                        }
                        BottomToast bottomToast7 = this.LIZ;
                        bottomToast7.LJIIIIZZ(bottomToast7.LJIILJJIL - bottomToast7.LIZLLL());
                        this.LIZ.LJIIJ();
                    }
                    this.LIZ.LJIJI = true;
                }

                /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
                @Override // X.InterfaceC840350Wr8
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZJ(float r10, float r11, int r12) {
                    /*
                        r9 = this;
                        com.bytedance.common.utility.Logger.debug()
                        com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast r0 = r9.LIZ
                        X.0y2E r2 = r0.LJIIJ
                        if (r2 != 0) goto La
                        return
                    La:
                        android.animation.ValueAnimator r0 = r0.LJJIFFI
                        r6 = 1
                        r5 = 0
                        if (r0 == 0) goto L17
                        boolean r0 = r0.isRunning()
                        if (r0 != r6) goto L17
                        return
                    L17:
                        com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast r0 = r9.LIZ
                        android.animation.ValueAnimator r0 = r0.LJJII
                        if (r0 == 0) goto L24
                        boolean r0 = r0.isRunning()
                        if (r0 != r6) goto L24
                        return
                    L24:
                        r0 = 200(0xc8, double:9.9E-322)
                        if (r12 != 0) goto L83
                        com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast r2 = r9.LIZ
                        boolean r2 = r2.LJIIZILJ
                        r8 = 0
                        if (r2 == 0) goto L5a
                        float r4 = java.lang.Math.abs(r10)
                        com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast r3 = r9.LIZ
                        X.0y2E r2 = r3.LJIIJ
                        if (r2 == 0) goto L58
                        int r2 = r2.LIZJ
                    L3b:
                        float r2 = (float) r2
                        int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                        if (r2 <= 0) goto L5a
                        int r2 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                        if (r2 < 0) goto L45
                        r6 = 0
                    L45:
                        r3.LIZIZ(r6)
                    L48:
                        com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast r4 = r9.LIZ
                        r4.LJIJI = r5
                        boolean r2 = r4.LJIJJ
                        if (r2 == 0) goto L57
                        com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = r4.LJIIJJI
                        X.0y2J r2 = r4.LJJI
                        r3.postDelayed(r2, r0)
                    L57:
                        return
                    L58:
                        r2 = 0
                        goto L3b
                    L5a:
                        com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast r7 = r9.LIZ
                        boolean r2 = r7.LJIILL
                        if (r2 == 0) goto L48
                        android.view.View r4 = r7.LIZJ
                        r2 = 2
                        float[] r3 = new float[r2]
                        int r2 = r7.LJIIL
                        float r2 = (float) r2
                        r3[r5] = r2
                        r3[r6] = r8
                        java.lang.String r2 = "translationX"
                        android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r4, r2, r3)
                        Y.AUListenerS192S0100000_4 r3 = new Y.AUListenerS192S0100000_4
                        r2 = 111(0x6f, float:1.56E-43)
                        r3.<init>(r7, r2)
                        r4.addUpdateListener(r3)
                        r4.setDuration(r0)
                        r4.start()
                        goto L48
                    L83:
                        int r2 = r2.LIZLLL
                        int r2 = -r2
                        float r2 = (float) r2
                        int r2 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
                        if (r2 >= 0) goto La5
                        r4 = 1
                    L8c:
                        com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast r2 = r9.LIZ
                        int r3 = r2.LJIL
                        com.ss.android.ugc.aweme.im.service.share.IBottomToast$Companion r2 = com.ss.android.ugc.aweme.im.service.share.IBottomToast.LIZ
                        r2.getClass()
                        if (r3 != r6) goto L99
                        r4 = r4 ^ 1
                    L99:
                        if (r4 == 0) goto La7
                        com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast r3 = r9.LIZ
                        boolean r2 = r3.LJIJ
                        if (r2 == 0) goto La7
                        r3.LIZJ(r5, r6)
                        goto L48
                    La5:
                        r4 = 0
                        goto L8c
                    La7:
                        com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast r3 = r9.LIZ
                        boolean r2 = r3.LJIILLIIL
                        if (r2 == 0) goto L48
                        if (r4 != 0) goto L48
                        r3.LIZ()
                        goto L48
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1846260y2H.LIZJ(float, float, int):void");
                }
            });
            C1846230y2E c1846230y2E = this.LJIIJ;
            if (c1846230y2E != null && c1846230y2E.LIZ > 0) {
                QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJJI);
                TransmitHandler transmitHandler = this.LJIIJJI;
                RunnableC1846280y2J runnableC1846280y2J = this.LJJI;
                Intrinsics.checkNotNull(this.LJIIJ);
                transmitHandler.postDelayed(runnableC1846280y2J, r0.LIZ);
            }
            InterfaceC1846360y2R interfaceC1846360y2R = this.LJJIII;
            if (interfaceC1846360y2R != null) {
                interfaceC1846360y2R.onShow();
            }
            if (this.LJJIIJ) {
                Context context2 = this.LIZIZ;
                if (context2 instanceof Activity) {
                    companion.getClass();
                    IBottomToast.Companion.LIZ((Activity) context2, this);
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.bot8.bot9", "s", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final void LJ(ViewGroup viewGroup) {
        int i;
        int i2;
        if (viewGroup == null) {
            return;
        }
        if (viewGroup instanceof RelativeLayout) {
            this.LJII = this.LJIIIIZZ;
            int i3 = this.LJIL;
            IBottomToast.LIZ.getClass();
            if (i3 == 0) {
                i2 = 12;
            } else {
                i2 = 10;
            }
            this.LJIIIIZZ.addRule(i2);
        } else if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams = this.LJIIIZ;
            this.LJII = layoutParams;
            int i4 = this.LJIL;
            IBottomToast.LIZ.getClass();
            if (i4 == 0) {
                i = 80;
            } else {
                i = 48;
            }
            layoutParams.gravity = i;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = this.LJII;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = this.LJIILIIL;
        }
    }

    public final void LJII(int i) {
        float fAbs;
        int i2;
        this.LJFF.y = i;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.LJII;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = i;
        }
        C1846230y2E c1846230y2E = this.LJIIJ;
        if (c1846230y2E != null) {
            int i3 = this.LJIILJJIL;
            Intrinsics.checkNotNull(c1846230y2E);
            if (i >= i3 - c1846230y2E.LIZLLL && i <= (i2 = this.LJIILJJIL)) {
                float f = i2 - i;
                Intrinsics.checkNotNull(this.LJIIJ);
                fAbs = 1 - Math.abs(f / r0.LIZLLL);
            } else if (i > this.LJIILJJIL) {
                fAbs = 1.0f;
            } else {
                fAbs = 0.0f;
            }
            this.LIZJ.setAlpha(fAbs);
        }
    }

    public final void LJIIIIZZ(int i) {
        C1846230y2E c1846230y2E = this.LJIIJ;
        if (c1846230y2E == null) {
            return;
        }
        float f = 1;
        float fAbs = f - (((f - c1846230y2E.LJFF) / c1846230y2E.LJ) * Math.abs(i));
        float f2 = c1846230y2E.LJFF;
        if (fAbs < f2) {
            fAbs = f2;
        }
        if (fAbs > 1.0f) {
            fAbs = 1.0f;
        }
        this.LIZJ.setScaleX(fAbs);
        this.LIZJ.setScaleY(fAbs);
    }

    public final void LIZIZ(boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZJ, "translationX", this.LJIIL, r2.getMeasuredWidth());
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZJ, "translationX", this.LJIIL, -r2.getMeasuredWidth());
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        }
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0y2M
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.LJFF(false, true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LJFF(false, true);
            }
        });
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.8f, 0.74f, 1.0f));
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.IBottomToast
    public final void dismiss(boolean z) {
        if (z) {
            LIZJ(false, false);
        } else {
            LJFF(false, false);
        }
        IBottomToast.LIZ.getClass();
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            IBottomToast.Companion.LIZIZ = null;
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "IBottomToast$Companion_releaseToast");
            transmitHandler.post(new Runnable() { // from class: X.0y2Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IBottomToast.Companion.LIZIZ = null;
                }
            });
        }
        try {
            ScrollLayout scrollLayout = this.LIZLLL;
            if (scrollLayout != null) {
                TimonTransmit.android_view_View_removeCallbacks(scrollLayout, this.LJJ);
            }
            ValueAnimator valueAnimator = this.LJJIFFI;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.bot8.bot9", "dis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJFF(boolean z, boolean z2) {
        try {
            this.LJIJJLI = false;
            IBottomToast.LIZ.getClass();
            QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJJI);
            ViewGroup viewGroup = this.LJI;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZLLL);
            } else {
                this.LJ.removeViewImmediate(this.LIZLLL);
            }
            InterfaceC1846360y2R interfaceC1846360y2R = this.LJJIII;
            if (interfaceC1846360y2R != null) {
                interfaceC1846360y2R.onDismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.bot8.bot9", "remvimm5", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZJ(final boolean z, final boolean z2) {
        if (this.LJJII == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(LIZLLL(), -this.LIZLLL.getMeasuredHeight());
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 113));
                valueAnimatorOfInt.setInterpolator(new InterpolatorC1846340y2P());
                valueAnimatorOfInt.setDuration(200L);
            }
            PathInterpolator pathInterpolator = new PathInterpolator(0.4f, 0.8f, 0.74f, 1.0f);
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setInterpolator(pathInterpolator);
            }
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            this.LJJII = valueAnimatorOfInt;
        }
        ValueAnimator valueAnimator = this.LJJII;
        if (valueAnimator != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.0y2L
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.a.LIZLLL.setCanTouch(true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.LIZLLL.setCanTouch(true);
                    this.a.LJFF(z, z2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    this.a.LIZLLL.setCanTouch(false);
                }
            });
        }
        ValueAnimator valueAnimator2 = this.LJJII;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0y2J] */
    public BottomToast(Context mContext, View mContentView, FrameLayout.LayoutParams layoutParams, C1846230y2E config) {
        int i;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity;
        Window window;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mContentView, "mContentView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = mContext;
        this.LIZJ = mContentView;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BottomToast_<init>_mHandler");
        this.LJIIJJI = transmitHandler;
        this.LJIILL = true;
        this.LJIILLIIL = true;
        this.LJIIZILJ = true;
        this.LJIJ = true;
        IBottomToast.LIZ.getClass();
        this.LJIL = 0;
        this.LJJI = new Runnable() { // from class: X.0y2J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    BottomToast bottomToast = this.a;
                    if (!bottomToast.LJIJI) {
                        if (bottomToast.LJIJJLI) {
                            bottomToast.LIZJ(true, false);
                            return;
                        }
                        return;
                    }
                    bottomToast.LJIJJ = true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.bot8.BottomToast$mAutoDismissRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        this.LJJIIJ = true;
        this.LJIIJ = config;
        this.LJIL = 0;
        View viewInflate = LayoutInflater.from(mContext).inflate(R.layout.__res_0x7f0d16b3, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.ScrollLayout");
        ScrollLayout scrollLayout = (ScrollLayout) viewInflate;
        this.LIZLLL = scrollLayout;
        if (layoutParams != null) {
            Intrinsics.checkNotNull(layoutParams);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        }
        scrollLayout.addView(mContentView, layoutParams);
        Object systemService = mContext.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.LJ = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            i = 2038;
        } else {
            i = 2002;
        }
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, -2, i, 520, -3);
        this.LJFF = layoutParams2;
        layoutParams2.gravity = 80;
        scrollLayout.measure(0, 0);
        int i2 = -scrollLayout.getMeasuredHeight();
        this.LJIILIIL = i2;
        layoutParams2.y = i2;
        this.LJIILJJIL = config.LIZIZ;
        this.LJIIIZ = new FrameLayout.LayoutParams(-1, -2);
        this.LJIIIIZZ = new RelativeLayout.LayoutParams(-1, -2);
        if ((mContext instanceof Activity) && (activity = (Activity) mContext) != null && (window = activity.getWindow()) != null) {
            callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        ViewGroup viewGroup = callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup ? (ViewGroup) callbackCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView : null;
        this.LJI = viewGroup;
        if ((viewGroup instanceof FrameLayout) || (viewGroup instanceof RelativeLayout)) {
            LJ(viewGroup);
        }
    }
}
