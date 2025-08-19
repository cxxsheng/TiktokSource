package com.ss.android.ugc.aweme.views;

import X.AbstractC2286411EUq;
import X.AnimationAnimationListenerC2286331EUi;
import X.AnimationAnimationListenerC2286361EUl;
import X.C1E7T;
import X.C1EI7;
import X.C2286341EUj;
import X.C2286351EUk;
import X.C2286371EUm;
import X.C2286401EUp;
import X.C2286431EUs;
import X.C840820Wrt;
import X.InterfaceC1017880cUB;
import X.InterfaceC202449143g;
import X.InterfaceC2187461AcX;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.Scroller;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.experiment.DupRefreshAnim;
import com.ss.android.ugc.aweme.experiment.RefreshOpt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.MaterialProgressDrawable;

/* loaded from: classes46.dex */
public class DoubleBallSwipeRefreshLayout extends ViewGroup implements NestedScrollingParent, NestedScrollingChild, InterfaceC1017880cUB {
    public static final int T = (int) UIUtils.dip2Px(C840820Wrt.LIZJ(), 16.0f);
    public static final int U = (int) UIUtils.dip2Px(C840820Wrt.LIZJ(), 14.0f);
    public static final int[] V = {R.attr.enabled};
    public int A;
    public MaterialProgressDrawable B;
    public C1EI7 C;
    public C2286351EUk D;
    public C2286351EUk E;
    public C2286371EUm F;
    public boolean G;
    public int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f13680J;
    public boolean K;
    public InterfaceC2187461AcX L;
    public InterfaceC202449143g M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public float f13681O;
    public final AnimationAnimationListenerC2286331EUi P;
    public final C2286341EUj Q;
    public final C1E7T R;
    public final C2286401EUp S;
    public View a;
    public SwipeRefreshLayout.OnRefreshListener b;
    public boolean c;
    public final int d;
    public float e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final Scroller i;
    public float j;
    public final NestedScrollingParentHelper k;
    public final NestedScrollingChildHelper l;

    /* renamed from: m, reason: collision with root package name */
    public final int[] f13682m;
    public final int[] n;
    public boolean o;
    public final int p;
    public final int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f13683t;
    public boolean u;
    public int v;
    public boolean w;
    public final DecelerateInterpolator x;
    public DoubleColorBallAnimationView y;
    public int z;

    public DoubleBallSwipeRefreshLayout() {
        throw null;
    }

    public void setAnimationProgress(float f) {
    }

    public void setColorScheme(int... iArr) {
    }

    public float getDistanceToTrigger() {
        return this.e;
    }

    public float getMoveSpinnerRate() {
        return this.f13681O;
    }

    public int getProgressCircleDiameter() {
        return this.H;
    }

    public int getProgressViewEndOffset() {
        return this.A;
    }

    public int getProgressViewStartOffset() {
        return this.z;
    }

    @Override // X.InterfaceC1017880cUB
    public boolean isRefreshing() {
        return this.c;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.k.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return this.l.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.l.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJFF();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        this.l.stopNestedScroll();
    }

    public boolean LIZIZ() {
        InterfaceC2187461AcX interfaceC2187461AcX = this.L;
        if (interfaceC2187461AcX != null) {
            return interfaceC2187461AcX.LIZ(this.a);
        }
        return ViewCompat.canScrollVertically(this.a, -1);
    }

    public final void LIZJ() {
        if (this.a == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if (!viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.equals(this.y)) {
                    this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.i.computeScrollOffset()) {
            scrollTo(this.i.getCurrX(), this.i.getCurrY());
            invalidate();
        }
    }

    public final void LJFF() {
        LIZIZ(true);
        if (!RefreshOpt.LIZ()) {
            this.B.stop();
        }
        setColorViewAlpha(255);
        if (this.w) {
            setAnimationProgress(0.0f);
        } else {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setDistanceToTriggerSync(int i) {
        this.e = i;
    }

    public void setDoNotCatchException(boolean z) {
        this.f = z;
    }

    public void setEnableDeltaX(boolean z) {
        this.N = z;
    }

    public void setMoveSpinnerRate(float f) {
        this.f13681O = f;
    }

    public void setOnChildScrollUpCallback(InterfaceC2187461AcX interfaceC2187461AcX) {
        this.L = interfaceC2187461AcX;
    }

    @Override // X.InterfaceC1017880cUB
    public void setOnRefreshListener(SwipeRefreshLayout.OnRefreshListener onRefreshListener) {
        this.b = onRefreshListener;
    }

    public void setOnSwipeChangeListener(InterfaceC202449143g interfaceC202449143g) {
        this.M = interfaceC202449143g;
    }

    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    private void setColorViewAlpha(int i) {
        this.B.b.LJIJJ = i;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.l.setNestedScrollingEnabled(z);
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.B.b.LJIL = i;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return this.l.startNestedScroll(i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            LJFF();
        }
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        this.k.onStopNestedScroll(view);
        this.o = false;
        float f = this.j;
        if (f > 0.0f) {
            LIZLLL(f);
            this.j = 0.0f;
        }
        stopNestedScroll();
    }

    public void setColorSchemeColors(int... iArr) {
        LIZJ();
        MaterialProgressDrawable materialProgressDrawable = this.B;
        C2286431EUs c2286431EUs = materialProgressDrawable.b;
        c2286431EUs.LJIIIZ = iArr;
        c2286431EUs.LIZIZ(0);
        materialProgressDrawable.b.LIZIZ(0);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setSize(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i == 0) {
            this.H = (int) (displayMetrics.density * 56.0f);
        } else {
            this.H = (int) (displayMetrics.density * 40.0f);
        }
        this.B.LIZJ(i);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1EI7, android.view.animation.Animation] */
    @Override // X.InterfaceC1017880cUB
    public void setRefreshing(boolean z) {
        if (z && this.c != z) {
            this.c = z;
            invalidate();
            this.G = false;
            InterfaceC202449143g interfaceC202449143g = this.M;
            if (interfaceC202449143g != null) {
                interfaceC202449143g.onRefreshStartManually();
                return;
            }
            AnimationAnimationListenerC2286331EUi animationAnimationListenerC2286331EUi = this.P;
            this.B.b.LJIJJ = 255;
            ?? r2 = new Animation() { // from class: X.1EI7
                @Override // android.view.animation.Animation
                public final void applyTransformation(float f, Transformation transformation) {
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.a;
                    doubleBallSwipeRefreshLayout.scrollTo(0, (int) (doubleBallSwipeRefreshLayout.e * f));
                }
            };
            this.C = r2;
            r2.setDuration(this.p);
            if (animationAnimationListenerC2286331EUi != null) {
                animationAnimationListenerC2286331EUi.onAnimationEnd(this.C);
            }
            this.y.LIZIZ();
            this.i.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, (int) (-this.e));
            return;
        }
        LJII(z, false);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.1EUm, android.view.animation.Animation] */
    public final void LIZLLL(float f) {
        Animation.AnimationListener animationListener;
        if (f * this.f13681O > this.e) {
            LJII(true, true);
            return;
        }
        this.c = false;
        MaterialProgressDrawable materialProgressDrawable = this.B;
        C2286431EUs c2286431EUs = materialProgressDrawable.b;
        c2286431EUs.LJ = 0.0f;
        c2286431EUs.LIZ();
        C2286431EUs c2286431EUs2 = materialProgressDrawable.b;
        c2286431EUs2.LJFF = 0.0f;
        c2286431EUs2.LIZ();
        if (!this.w) {
            animationListener = new Animation.AnimationListener() { // from class: X.1EUn
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    final DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.a;
                    if (!doubleBallSwipeRefreshLayout.w) {
                        Animation animation2 = new Animation() { // from class: X.1EUo
                            @Override // android.view.animation.Animation
                            public final void applyTransformation(float f2, Transformation transformation) {
                                doubleBallSwipeRefreshLayout.setAnimationProgress(1.0f - f2);
                            }
                        };
                        doubleBallSwipeRefreshLayout.getClass();
                        animation2.setDuration(150L);
                    }
                }
            };
        } else {
            animationListener = null;
        }
        C2286401EUp c2286401EUp = this.S;
        c2286401EUp.getClass();
        AnimationAnimationListenerC2286361EUl animationAnimationListenerC2286361EUl = new AnimationAnimationListenerC2286361EUl(c2286401EUp, animationListener);
        LIZIZ(false);
        if (this.w) {
            ?? r2 = new Animation() { // from class: X.1EUm
                @Override // android.view.animation.Animation
                public final void applyTransformation(float f2, Transformation transformation) {
                    this.a.getClass();
                    this.a.getClass();
                    this.a.setAnimationProgress(0.0f + ((-0.0f) * f2));
                    this.a.getClass();
                }
            };
            this.F = r2;
            r2.setDuration(150L);
            animationAnimationListenerC2286361EUl.onAnimationEnd(this.F);
        } else {
            reset();
            setDuration(200L);
            setInterpolator(this.x);
            animationAnimationListenerC2286361EUl.onAnimationEnd(this.Q);
        }
        C2286431EUs c2286431EUs3 = this.B.b;
        if (c2286431EUs3.LJIILJJIL) {
            c2286431EUs3.LJIILJJIL = false;
            c2286431EUs3.LIZ();
        }
        InterfaceC202449143g interfaceC202449143g = this.M;
        if (interfaceC202449143g == null) {
            this.i.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) * 2));
            invalidate();
            this.y.LIZJ();
            return;
        }
        interfaceC202449143g.onReleaseAndScrollBack();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r6.LIZJ()
            int r2 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.isEnabled()
            r3 = 0
            if (r0 == 0) goto L24
            boolean r0 = r6.LIZIZ()
            if (r0 != 0) goto L24
            boolean r0 = r6.c
            if (r0 != 0) goto L24
            boolean r0 = r6.o
            if (r0 != 0) goto L24
            boolean r0 = r6.h
            if (r0 == 0) goto L2f
            boolean r0 = r6.g
            if (r0 != 0) goto L2f
        L24:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Lab
            boolean r5 = r0.booleanValue()
            goto L8c
        L2f:
            if (r2 == 0) goto L71
            r0 = 1
            r1 = -1
            if (r2 == r0) goto L6c
            r0 = 2
            if (r2 == r0) goto L56
            r0 = 3
            if (r2 == r0) goto L6c
            r0 = 6
            if (r2 != r0) goto L53
            int r2 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            int r1 = r7.getPointerId(r2)
            int r0 = r6.v
            if (r1 != r0) goto L53
            if (r2 != 0) goto L4d
            r3 = 1
        L4d:
            int r0 = r7.getPointerId(r3)
            r6.v = r0
        L53:
            boolean r3 = r6.u
            goto L24
        L56:
            int r0 = r6.v
            if (r0 == r1) goto L24
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L24
            float r1 = r7.getX(r0)
            float r0 = r7.getY(r0)
            r6.LJIIIZ(r1, r0)
            goto L53
        L6c:
            r6.u = r3
            r6.v = r1
            goto L53
        L71:
            int r0 = r7.getPointerId(r3)
            r6.v = r0
            r6.u = r3
            int r1 = r7.findPointerIndex(r0)
            if (r1 < 0) goto L24
            float r0 = r7.getY(r1)
            r6.s = r0
            float r0 = r7.getX(r1)
            r6.f13683t = r0
            goto L53
        L8c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto Laa
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto Laa
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L9e
            return r5
        L9e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.vie3.dou16"
            java.lang.String r0 = "com_ss_android_ugc_aweme_views_DoubleBallSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Laa:
            return r5
        Lab:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r1 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.isEnabled()
            r3 = 0
            if (r0 == 0) goto L21
            boolean r0 = r6.LIZIZ()
            if (r0 != 0) goto L21
            boolean r0 = r6.c
            if (r0 != 0) goto L21
            boolean r0 = r6.o
            if (r0 != 0) goto L21
            boolean r0 = r6.h
            if (r0 == 0) goto L2d
            boolean r0 = r6.g
            if (r0 != 0) goto L2d
        L21:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Ld2
            boolean r5 = r0.booleanValue()
            goto Lb3
        L2d:
            r0 = 1
            if (r1 == 0) goto L88
            r4 = 1056964608(0x3f000000, float:0.5)
            if (r1 == r0) goto L95
            r0 = 2
            if (r1 == r0) goto L64
            r0 = 3
            if (r1 == r0) goto L95
            r0 = 5
            if (r1 == r0) goto L57
            r0 = 6
            if (r1 != r0) goto L55
            int r2 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            int r1 = r7.getPointerId(r2)
            int r0 = r6.v
            if (r1 != r0) goto L55
            if (r2 != 0) goto L4f
            r3 = 1
        L4f:
            int r0 = r7.getPointerId(r3)
            r6.v = r0
        L55:
            r3 = 1
            goto L21
        L57:
            int r0 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            if (r0 < 0) goto L21
            int r0 = r7.getPointerId(r0)
            r6.v = r0
            goto L55
        L64:
            int r0 = r6.v
            int r1 = r7.findPointerIndex(r0)
            if (r1 < 0) goto L21
            float r0 = r7.getX(r1)
            float r2 = r7.getY(r1)
            r6.LJIIIZ(r0, r2)
            boolean r0 = r6.u
            if (r0 == 0) goto L55
            float r0 = r6.r
            float r2 = r2 - r0
            float r2 = r2 * r4
            r1 = 0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L91
            r6.LJ(r2)
            goto L55
        L88:
            int r0 = r7.getPointerId(r3)
            r6.v = r0
            r6.u = r3
            goto L55
        L91:
            r6.LJ(r1)
            goto L21
        L95:
            int r0 = r6.v
            int r1 = r7.findPointerIndex(r0)
            if (r1 < 0) goto L21
            boolean r0 = r6.u
            if (r0 == 0) goto Lae
            float r1 = r7.getY(r1)
            float r0 = r6.r
            float r1 = r1 - r0
            float r1 = r1 * r4
            r6.u = r3
            r6.LIZLLL(r1)
        Lae:
            r0 = -1
            r6.v = r0
            goto L21
        Lb3:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc5
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc5
            if (r0 == 0) goto Ld1
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc5
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc5
            if (r0 == 0) goto Ld1
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lc5
            return r5
        Lc5:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.vie3.dou16"
            java.lang.String r0 = "com_ss_android_ugc_aweme_views_DoubleBallSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld1:
            return r5
        Ld2:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.1EUk, android.view.animation.Animation] */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.1EUk, android.view.animation.Animation] */
    public final void LJ(float f) {
        int i;
        C2286351EUk c2286351EUk;
        C2286351EUk c2286351EUk2;
        float f2 = this.f13681O;
        if (f2 != 1.0f) {
            f *= f2;
        }
        C2286431EUs c2286431EUs = this.B.b;
        if (!c2286431EUs.LJIILJJIL) {
            c2286431EUs.LJIILJJIL = true;
            c2286431EUs.LIZ();
        }
        float f3 = f / this.e;
        float fMax = (((float) Math.max(Math.min(1.0f, Math.abs(f3)) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f) - this.e;
        if (this.K) {
            i = this.A - this.z;
        } else {
            i = this.A;
        }
        float f4 = i;
        double dMax = Math.max(0.0f, Math.min(fAbs, f4 * 2.0f) / f4) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        if (this.w) {
            setAnimationProgress(Math.min(1.0f, f / this.e));
        }
        if (f < this.e) {
            final int i2 = 76;
            if (this.B.b.LJIJJ > 76 && ((c2286351EUk2 = this.D) == null || !c2286351EUk2.hasStarted() || c2286351EUk2.hasEnded())) {
                final int i3 = this.B.b.LJIJJ;
                ?? r0 = new Animation() { // from class: X.1EUk
                    @Override // android.view.animation.Animation
                    public final void applyTransformation(float f5, Transformation transformation) {
                        MaterialProgressDrawable materialProgressDrawable = this.c.B;
                        materialProgressDrawable.b.LJIJJ = (int) (i3 + ((i2 - r2) * f5));
                    }
                };
                r0.setDuration(300L);
                this.D = r0;
            }
        } else {
            final int i4 = 255;
            if (this.B.b.LJIJJ < 255 && ((c2286351EUk = this.E) == null || !c2286351EUk.hasStarted() || c2286351EUk.hasEnded())) {
                final int i5 = this.B.b.LJIJJ;
                ?? r02 = new Animation() { // from class: X.1EUk
                    @Override // android.view.animation.Animation
                    public final void applyTransformation(float f5, Transformation transformation) {
                        MaterialProgressDrawable materialProgressDrawable = this.c.B;
                        materialProgressDrawable.b.LJIJJ = (int) (i5 + ((i4 - r2) * f5));
                    }
                };
                r02.setDuration(300L);
                this.E = r02;
            }
        }
        InterfaceC202449143g interfaceC202449143g = this.M;
        if (interfaceC202449143g == null) {
            float fAtan = (float) Math.atan(f3);
            scrollTo(0, (int) ((-this.e) * fAtan));
            this.y.setProgress(Math.max(0.0f, Math.min(1.0f, fAtan - 0.5f)));
        } else {
            interfaceC202449143g.onOverScroll(Math.min(f, this.e), Math.min(f3, 1.0f));
        }
        MaterialProgressDrawable materialProgressDrawable = this.B;
        float fMin = Math.min(0.8f, fMax * 0.8f);
        C2286431EUs c2286431EUs2 = materialProgressDrawable.b;
        c2286431EUs2.LJ = 0.0f;
        c2286431EUs2.LIZ();
        C2286431EUs c2286431EUs3 = materialProgressDrawable.b;
        c2286431EUs3.LJFF = fMin;
        c2286431EUs3.LIZ();
        MaterialProgressDrawable materialProgressDrawable2 = this.B;
        float fMin2 = Math.min(1.0f, fMax);
        C2286431EUs c2286431EUs4 = materialProgressDrawable2.b;
        if (fMin2 != c2286431EUs4.LJIILLIIL) {
            c2286431EUs4.LJIILLIIL = fMin2;
            c2286431EUs4.LIZ();
        }
        C2286431EUs c2286431EUs5 = this.B.b;
        c2286431EUs5.LJI = (((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f;
        c2286431EUs5.LIZ();
        invalidate();
        LIZIZ(false);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.l.dispatchNestedPreFling(f, f2);
    }

    public final void LJIIIZ(float f, float f2) {
        boolean z;
        float f3 = f2 - this.s;
        float fAbs = Math.abs(f - this.f13683t);
        if (this.N && fAbs / f3 >= 1.0f) {
            z = false;
        } else {
            z = true;
        }
        int i = this.d;
        if (f3 > i && !this.u && z) {
            this.r = this.s + i;
            this.u = true;
            this.B.b.LJIJJ = 76;
        }
    }

    public final void LIZ(int i, Animation.AnimationListener animationListener) {
        LIZIZ(false);
        reset();
        setDuration(200L);
        setInterpolator(this.x);
        InterfaceC202449143g interfaceC202449143g = this.M;
        if (interfaceC202449143g == null) {
            this.y.setCycleBias(1);
            this.y.LIZIZ();
            this.i.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, (-GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) - this.I, Math.abs(((-GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) - this.I) * 2));
            invalidate();
        } else {
            interfaceC202449143g.onReleaseAndRefresh();
        }
        if (animationListener != null) {
            ((AnimationAnimationListenerC2286331EUi) animationListener).onAnimationEnd(this.Q);
        }
    }

    public final void LJII(boolean z, boolean z2) {
        getClass();
        if (this.c != z) {
            this.G = z2;
            LIZJ();
            this.c = z;
            if (z) {
                LIZ(this.q, this.P);
                return;
            }
            InterfaceC202449143g interfaceC202449143g = this.M;
            if (interfaceC202449143g == null) {
                this.i.forceFinished(true);
                this.i.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) * 2));
                invalidate();
                DoubleColorBallAnimationView doubleColorBallAnimationView = this.y;
                if (doubleColorBallAnimationView == null) {
                    return;
                }
                doubleColorBallAnimationView.LIZJ();
                return;
            }
            interfaceC202449143g.onRefreshFinish();
        }
    }

    public final void LJIIIIZZ(boolean z, boolean z2) {
        if (z && this.c != z) {
            setRefreshing(z);
            return;
        }
        getClass();
        if (this.c == z) {
            return;
        }
        this.G = false;
        LIZJ();
        this.c = z;
        if (z) {
            LIZ(this.q, this.P);
            return;
        }
        InterfaceC202449143g interfaceC202449143g = this.M;
        if (interfaceC202449143g == null) {
            this.i.forceFinished(true);
            this.i.startScroll(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) * 2));
            invalidate();
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.y;
            if (doubleColorBallAnimationView == null) {
                return;
            }
            doubleColorBallAnimationView.LIZJ();
            return;
        }
        interfaceC202449143g.LIZ(z2);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a == null) {
            LIZJ();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.dou16", "omea", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            ExceptionMonitor.ensureNotReachHere(e, "DoubleBallSwipeRefreshLayout");
            if (this.f) {
                throw e;
            }
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.y;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.measure(View.MeasureSpec.makeMeasureSpec(this.f13680J, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f13680J, 1073741824));
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1EUj] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1E7T] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1EUp] */
    public DoubleBallSwipeRefreshLayout(Context context, AttributeSet attributeSet) throws SecurityException {
        super(context, attributeSet);
        this.e = -1.0f;
        this.f13682m = new int[2];
        this.n = new int[2];
        this.v = -1;
        this.f13681O = 1.0f;
        this.P = new AnimationAnimationListenerC2286331EUi(this);
        this.Q = new Animation() { // from class: X.1EUj
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.a;
                if (!doubleBallSwipeRefreshLayout.K) {
                    Math.abs(doubleBallSwipeRefreshLayout.z);
                }
                float f2 = 1.0f - f;
                C2286431EUs c2286431EUs = this.a.B.b;
                if (f2 != c2286431EUs.LJIILLIIL) {
                    c2286431EUs.LJIILLIIL = f2;
                    c2286431EUs.LIZ();
                }
            }
        };
        this.R = new Animation() { // from class: X.1E7T
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                this.a.getClass();
            }
        };
        this.S = new AbstractC2286411EUq() { // from class: X.1EUp
            @Override // X.AbstractC2286411EUq
            public final void LIZ() {
            }
        };
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.i = new Scroller(context, new AccelerateDecelerateInterpolator());
        this.p = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.x = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        this.H = (int) (40.0f * f);
        this.I = (int) (f * 56.0f);
        this.f13680J = (int) (f * 32.0f);
        MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable(getContext(), this);
        this.B = materialProgressDrawable;
        materialProgressDrawable.b.LJIL = -328966;
        ViewCompat.setChildrenDrawingOrderEnabled(this, true);
        int i = (int) (displayMetrics.density * 56.0f);
        this.A = i;
        this.e = i;
        this.k = new NestedScrollingParentHelper(this);
        this.l = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.H;
        this.q = i2;
        this.z = i2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        this.y = new DoubleColorBallAnimationView(getContext(), null, 0, "swipe_refresh_layout");
        if (((Number) DupRefreshAnim.LIZ.getValue()).intValue() == 1) {
            this.y.setStartAnimationAfterAttach(false);
        }
        addView(this.y);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.l.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    public final void LJI(boolean z, int i, int i2) {
        this.w = false;
        this.z = i;
        this.A = i2;
        this.K = true;
        LJFF();
        this.c = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.k.onNestedScrollAccepted(view, view2, i);
        startNestedScroll(i & 2);
        this.j = 0.0f;
        this.o = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if (isEnabled() && !this.c && (i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.l.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.j;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.j = 0.0f;
                } else {
                    this.j = f - f2;
                    iArr[1] = i2;
                }
                LJ(this.j);
            }
        }
        int[] iArr2 = this.f13682m;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.l.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.n);
        if (i4 + this.n[1] < 0 && !LIZIZ()) {
            float fAbs = this.j + Math.abs(r6);
            this.j = fAbs;
            LJ(fAbs);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Exception {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.a == null) {
            LIZJ();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        try {
            view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.dou16", "olay", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            ExceptionMonitor.ensureNotReachHere(e, "DoubleBallSwipeRefreshLayout");
            if (this.f) {
                throw e;
            }
        }
        int measuredWidth2 = this.y.getMeasuredWidth();
        int i5 = (measuredWidth - measuredWidth2) / 2;
        this.y.layout(i5, -((this.I + this.y.getMeasuredHeight()) / 2), measuredWidth2 + i5, 0);
    }
}
