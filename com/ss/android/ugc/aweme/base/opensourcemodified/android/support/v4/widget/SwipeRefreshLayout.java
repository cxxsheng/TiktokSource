package com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget;

import X.AbstractC2286411EUq;
import X.AnimationAnimationListenerC2286361EUl;
import X.AnimationAnimationListenerC2286471EUw;
import X.C1EV0;
import X.C1EV1;
import X.C1EV2;
import X.C1EV4;
import X.C1EV5;
import X.C2286421EUr;
import X.C2286481EUx;
import X.C2286491EUy;
import X.C2286501EUz;
import X.C840250Wqy;
import X.InterfaceC1017880cUB;
import X.InterfaceC202449143g;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.MaterialProgressDrawable;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* loaded from: classes46.dex */
public class SwipeRefreshLayout extends ViewGroup implements NestedScrollingParent, NestedScrollingChild, InterfaceC1017880cUB {

    /* renamed from: O, reason: collision with root package name */
    public static final int[] f8661O = {R.attr.enabled};
    public MaterialProgressDrawable A;
    public C1EV2 B;
    public C1EV0 C;
    public C2286491EUy D;
    public C2286491EUy E;
    public C2286501EUz F;
    public boolean G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C1EV4 f8662J;
    public final AnimationAnimationListenerC2286471EUw K;
    public final C2286481EUx L;
    public final C1EV1 M;
    public final C2286421EUr N;
    public View a;
    public OnRefreshListener b;
    public boolean c;
    public final int d;
    public float e;
    public boolean f;
    public float g;
    public final NestedScrollingParentHelper h;
    public final NestedScrollingChildHelper i;
    public final int[] j;
    public final int[] k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8663m;
    public int n;
    public float o;
    public float p;
    public boolean q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final DecelerateInterpolator f8664t;
    public C840250Wqy u;
    public int v;
    public int w;
    public float x;
    public int y;
    public int z;

    public interface OnRefreshListener {
        void onRefresh();
    }

    public SwipeRefreshLayout() {
        throw null;
    }

    public void setOnSwipeChangeListener(InterfaceC202449143g interfaceC202449143g) {
    }

    public int getProgressCircleDiameter() {
        return this.H;
    }

    public int getProgressViewEndOffset() {
        return this.z;
    }

    public int getProgressViewStartOffset() {
        return this.y;
    }

    @Override // X.InterfaceC1017880cUB
    public final boolean isRefreshing() {
        return this.c;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.h.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return this.i.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.i.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJFF();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        this.i.stopNestedScroll();
    }

    public final boolean LIZ() {
        C1EV4 c1ev4 = this.f8662J;
        if (c1ev4 != null) {
            return c1ev4.LIZ();
        }
        return ViewCompat.canScrollVertically(this.a, -1);
    }

    public final void LIZIZ() {
        if (this.a == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if (!viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.equals(this.u)) {
                    this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    return;
                }
            }
        }
    }

    public final void LJFF() {
        LIZIZ(true);
        this.u.clearAnimation();
        this.A.stop();
        this.u.setVisibility(8);
        setColorViewAlpha(255);
        if (this.s) {
            setAnimationProgress(0.0f);
        } else {
            LJII(this.y - this.n);
        }
        this.n = this.u.getTop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setDistanceToTriggerSync(int i) {
        this.e = i;
    }

    public void setDoNotCatchException(boolean z) {
        this.f = z;
    }

    public void setOnChildScrollUpCallback(C1EV4 c1ev4) {
        this.f8662J = c1ev4;
    }

    @Override // X.InterfaceC1017880cUB
    public void setOnRefreshListener(OnRefreshListener onRefreshListener) {
        this.b = onRefreshListener;
    }

    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.i.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return this.i.startNestedScroll(i);
    }

    private void setColorViewAlpha(int i) {
        this.u.getBackground().setAlpha(i);
        this.A.b.LJIJJ = i;
    }

    public void setAnimationProgress(float f) {
        ViewCompat.setScaleX(this.u, f);
        ViewCompat.setScaleY(this.u, f);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            LJFF();
        }
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.u.setBackgroundColor(i);
        this.A.b.LJIL = i;
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void LJ(float f) {
        LJII((this.w + ((int) ((this.y - r1) * f))) - this.u.getTop());
    }

    public final void LJII(int i) {
        this.u.bringToFront();
        ViewCompat.offsetTopAndBottom(this.u, i);
        this.n = this.u.getTop();
    }

    public final void LJIIIZ(float f) {
        float f2 = this.p;
        float f3 = f - f2;
        int i = this.d;
        if (f3 > i && !this.q) {
            this.o = f2 + i;
            this.q = true;
            this.A.b.LJIJJ = 76;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1EV0, android.view.animation.Animation] */
    public final void LJIIJ(Animation.AnimationListener animationListener) {
        ?? r2 = new Animation() { // from class: X.1EV0
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                this.a.setAnimationProgress(1.0f - f);
            }
        };
        this.C = r2;
        r2.setDuration(150L);
        this.u.setAnimationListener(animationListener);
        this.u.clearAnimation();
        this.u.startAnimation(this.C);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        this.h.onStopNestedScroll(view);
        this.l = false;
        float f = this.g;
        if (f > 0.0f) {
            LIZJ(f);
            this.g = 0.0f;
        }
        stopNestedScroll();
    }

    public void setColorSchemeColors(int... iArr) {
        LIZIZ();
        MaterialProgressDrawable materialProgressDrawable = this.A;
        C1EV5 c1ev5 = materialProgressDrawable.b;
        c1ev5.LJIIIZ = iArr;
        c1ev5.LIZIZ(0);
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
        this.u.setImageDrawable(null);
        this.A.LIZJ(i);
        this.u.setImageDrawable(this.A);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1EV2, android.view.animation.Animation] */
    @Override // X.InterfaceC1017880cUB
    public void setRefreshing(boolean z) {
        int i;
        if (z && this.c != z) {
            this.c = z;
            if (!this.I) {
                i = this.z + this.y;
            } else {
                i = this.z;
            }
            LJII(i - this.n);
            this.G = false;
            AnimationAnimationListenerC2286471EUw animationAnimationListenerC2286471EUw = this.K;
            this.u.setVisibility(0);
            this.A.b.LJIJJ = 255;
            ?? r2 = new Animation() { // from class: X.1EV2
                @Override // android.view.animation.Animation
                public final void applyTransformation(float f, Transformation transformation) {
                    this.a.setAnimationProgress(f);
                }
            };
            this.B = r2;
            r2.setDuration(this.f8663m);
            if (animationAnimationListenerC2286471EUw != null) {
                this.u.setAnimationListener(animationAnimationListenerC2286471EUw);
            }
            this.u.clearAnimation();
            this.u.startAnimation(this.B);
            return;
        }
        LJI(z, false);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.1EUz, android.view.animation.Animation] */
    public final void LIZJ(float f) {
        Animation.AnimationListener animationListener;
        if (f > this.e) {
            LJI(true, true);
            return;
        }
        this.c = false;
        MaterialProgressDrawable materialProgressDrawable = this.A;
        C1EV5 c1ev5 = materialProgressDrawable.b;
        c1ev5.LJ = 0.0f;
        c1ev5.LIZ();
        C1EV5 c1ev52 = materialProgressDrawable.b;
        c1ev52.LJFF = 0.0f;
        c1ev52.LIZ();
        if (!this.s) {
            animationListener = new Animation.AnimationListener() { // from class: X.1EV3
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    SwipeRefreshLayout swipeRefreshLayout = this.a;
                    if (!swipeRefreshLayout.s) {
                        swipeRefreshLayout.LJIIJ(null);
                    }
                }
            };
        } else {
            animationListener = null;
        }
        int i = this.n;
        C2286421EUr c2286421EUr = this.N;
        c2286421EUr.getClass();
        AnimationAnimationListenerC2286361EUl animationAnimationListenerC2286361EUl = new AnimationAnimationListenerC2286361EUl(c2286421EUr, animationListener);
        LIZIZ(false);
        if (this.s) {
            this.w = i;
            this.x = ViewCompat.getScaleX(this.u);
            ?? r2 = new Animation() { // from class: X.1EUz
                @Override // android.view.animation.Animation
                public final void applyTransformation(float f2, Transformation transformation) {
                    SwipeRefreshLayout swipeRefreshLayout = this.a;
                    float f3 = swipeRefreshLayout.x;
                    swipeRefreshLayout.setAnimationProgress(f3 + ((-f3) * f2));
                    this.a.LJ(f2);
                }
            };
            this.F = r2;
            r2.setDuration(150L);
            this.u.setAnimationListener(animationAnimationListenerC2286361EUl);
            this.u.clearAnimation();
            this.u.startAnimation(this.F);
        } else {
            this.w = i;
            reset();
            setDuration(200L);
            setInterpolator(this.f8664t);
            this.u.setAnimationListener(animationAnimationListenerC2286361EUl);
            this.u.clearAnimation();
            this.u.startAnimation(this.M);
        }
        C1EV5 c1ev53 = this.A.b;
        if (!c1ev53.LJIILJJIL) {
            return;
        }
        c1ev53.LJIILJJIL = false;
        c1ev53.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r6.LIZIZ()
            int r2 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.isEnabled()
            r3 = 0
            if (r0 == 0) goto L42
            boolean r0 = r6.LIZ()
            if (r0 != 0) goto L42
            boolean r0 = r6.c
            if (r0 != 0) goto L42
            boolean r0 = r6.l
            if (r0 != 0) goto L42
            if (r2 == 0) goto L64
            r0 = 1
            r1 = -1
            if (r2 == r0) goto L5f
            r0 = 2
            if (r2 == r0) goto L4d
            r0 = 3
            if (r2 == r0) goto L5f
            r0 = 6
            if (r2 != r0) goto L40
            int r2 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            int r1 = r7.getPointerId(r2)
            int r0 = r6.r
            if (r1 != r0) goto L40
            if (r2 != 0) goto L3a
            r3 = 1
        L3a:
            int r0 = r7.getPointerId(r3)
            r6.r = r0
        L40:
            boolean r3 = r6.q
        L42:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto La4
            boolean r5 = r0.booleanValue()
            goto L85
        L4d:
            int r0 = r6.r
            if (r0 == r1) goto L42
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L42
            float r0 = r7.getY(r0)
            r6.LJIIIZ(r0)
            goto L40
        L5f:
            r6.q = r3
            r6.r = r1
            goto L40
        L64:
            int r1 = r6.y
            X.0Wqy r0 = r6.u
            int r0 = r0.getTop()
            int r1 = r1 - r0
            r6.LJII(r1)
            int r0 = r7.getPointerId(r3)
            r6.r = r0
            r6.q = r3
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L42
            float r0 = r7.getY(r0)
            r6.p = r0
            goto L40
        L85:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L97
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L97
            if (r0 == 0) goto La3
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L97
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L97
            if (r0 == 0) goto La3
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L97
            return r5
        L97:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ba.ope100.a.sup.v4.w.swi3"
            java.lang.String r0 = "com_ss_android_ugc_aweme_base_opensourcemodified_android_support_v4_widget_SwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La3:
            return r5
        La4:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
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
            if (r0 == 0) goto L42
            boolean r0 = r6.LIZ()
            if (r0 != 0) goto L42
            boolean r0 = r6.c
            if (r0 != 0) goto L42
            boolean r0 = r6.l
            if (r0 != 0) goto L42
            r0 = 1
            if (r1 == 0) goto L9b
            r4 = 1056964608(0x3f000000, float:0.5)
            if (r1 == r0) goto L7e
            r0 = 2
            if (r1 == r0) goto L5a
            r0 = 3
            if (r1 == r0) goto L7e
            r0 = 5
            if (r1 == r0) goto L4d
            r0 = 6
            if (r1 != r0) goto L41
            int r2 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            int r1 = r7.getPointerId(r2)
            int r0 = r6.r
            if (r1 != r0) goto L41
            if (r2 != 0) goto L3b
            r3 = 1
        L3b:
            int r0 = r7.getPointerId(r3)
            r6.r = r0
        L41:
            r3 = 1
        L42:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Lc3
            boolean r5 = r0.booleanValue()
            goto La4
        L4d:
            int r0 = androidx.core.view.MotionEventCompat.getActionIndex(r7)
            if (r0 < 0) goto L42
            int r0 = r7.getPointerId(r0)
            r6.r = r0
            goto L41
        L5a:
            int r0 = r6.r
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L42
            float r2 = r7.getY(r0)
            r6.LJIIIZ(r2)
            boolean r0 = r6.q
            if (r0 == 0) goto L41
            float r0 = r6.o
            float r2 = r2 - r0
            float r2 = r2 * r4
            r1 = 0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L7a
            r6.LIZLLL(r2)
            goto L41
        L7a:
            r6.LIZLLL(r1)
            goto L42
        L7e:
            int r0 = r6.r
            int r1 = r7.findPointerIndex(r0)
            if (r1 < 0) goto L42
            boolean r0 = r6.q
            if (r0 == 0) goto L97
            float r1 = r7.getY(r1)
            float r0 = r6.o
            float r1 = r1 - r0
            float r1 = r1 * r4
            r6.q = r3
            r6.LIZJ(r1)
        L97:
            r0 = -1
            r6.r = r0
            goto L42
        L9b:
            int r0 = r7.getPointerId(r3)
            r6.r = r0
            r6.q = r3
            goto L41
        La4:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb6
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto Lc2
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb6
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto Lc2
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lb6
            return r5
        Lb6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ba.ope100.a.sup.v4.w.swi3"
            java.lang.String r0 = "com_ss_android_ugc_aweme_base_opensourcemodified_android_support_v4_widget_SwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lc2:
            return r5
        Lc3:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZLLL(float f) {
        int i;
        C2286491EUy c2286491EUy;
        C2286491EUy c2286491EUy2;
        C1EV5 c1ev5 = this.A.b;
        if (!c1ev5.LJIILJJIL) {
            c1ev5.LJIILJJIL = true;
            c1ev5.LIZ();
        }
        float fMin = Math.min(1.0f, Math.abs(f / this.e));
        float fMax = (((float) Math.max(fMin - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f) - this.e;
        if (this.I) {
            i = this.z - this.y;
        } else {
            i = this.z;
        }
        float f2 = i;
        double dMax = Math.max(0.0f, Math.min(fAbs, f2 * 2.0f) / f2) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i2 = this.y + ((int) ((f2 * fMin) + (f2 * fPow * 2.0f)));
        if (this.u.getVisibility() != 0) {
            this.u.setVisibility(0);
        }
        if (!this.s) {
            ViewCompat.setScaleX(this.u, 1.0f);
            ViewCompat.setScaleY(this.u, 1.0f);
        }
        if (this.s) {
            setAnimationProgress(Math.min(1.0f, f / this.e));
        }
        if (f < this.e) {
            if (this.A.b.LJIJJ > 76 && ((c2286491EUy2 = this.D) == null || !c2286491EUy2.hasStarted() || c2286491EUy2.hasEnded())) {
                this.D = (C2286491EUy) LJIIIIZZ(this.A.b.LJIJJ, 76);
            }
        } else if (this.A.b.LJIJJ < 255 && ((c2286491EUy = this.E) == null || !c2286491EUy.hasStarted() || c2286491EUy.hasEnded())) {
            this.E = (C2286491EUy) LJIIIIZZ(this.A.b.LJIJJ, 255);
        }
        MaterialProgressDrawable materialProgressDrawable = this.A;
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        C1EV5 c1ev52 = materialProgressDrawable.b;
        c1ev52.LJ = 0.0f;
        c1ev52.LIZ();
        C1EV5 c1ev53 = materialProgressDrawable.b;
        c1ev53.LJFF = fMin2;
        c1ev53.LIZ();
        MaterialProgressDrawable materialProgressDrawable2 = this.A;
        float fMin3 = Math.min(1.0f, fMax);
        C1EV5 c1ev54 = materialProgressDrawable2.b;
        if (fMin3 != c1ev54.LJIILLIIL) {
            c1ev54.LJIILLIIL = fMin3;
            c1ev54.LIZ();
        }
        C1EV5 c1ev55 = this.A.b;
        c1ev55.LJI = (((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f;
        c1ev55.LIZ();
        LJII(i2 - this.n);
        LIZIZ(false);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.i.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int i3 = this.v;
        if (i3 < 0) {
            return i2;
        }
        if (i2 == i - 1) {
            return i3;
        }
        if (i2 >= i3) {
            return i2 + 1;
        }
        return i2;
    }

    public final Animation LJIIIIZZ(final int i, final int i2) {
        Animation animation = new Animation() { // from class: X.1EUy
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                MaterialProgressDrawable materialProgressDrawable = this.c.A;
                materialProgressDrawable.b.LJIJJ = (int) (i + ((i2 - r2) * f));
            }
        };
        animation.setDuration(300L);
        this.u.setAnimationListener(null);
        this.u.clearAnimation();
        this.u.startAnimation(animation);
        return animation;
    }

    public final void LJI(boolean z, boolean z2) {
        getClass();
        if (this.c != z) {
            this.G = z2;
            LIZIZ();
            this.c = z;
            if (z) {
                int i = this.n;
                AnimationAnimationListenerC2286471EUw animationAnimationListenerC2286471EUw = this.K;
                LIZIZ(false);
                this.w = i;
                reset();
                setDuration(200L);
                setInterpolator(this.f8664t);
                if (animationAnimationListenerC2286471EUw != null) {
                    this.u.setAnimationListener(animationAnimationListenerC2286471EUw);
                }
                this.u.clearAnimation();
                this.u.startAnimation(this.L);
                return;
            }
            LJIIJ(this.K);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a == null) {
            LIZIZ();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ope100.a.sup.v4.w.swi3", "omea", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            ExceptionMonitor.ensureNotReachHere(e, "SwipeRefreshLayout");
            if (this.f) {
                throw e;
            }
        }
        this.u.measure(View.MeasureSpec.makeMeasureSpec(this.H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.H, 1073741824));
        this.v = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3) == this.u) {
                this.v = i3;
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1EUw] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1EUx] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1EV1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1EUr] */
    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) throws SecurityException {
        super(context, attributeSet);
        this.e = -1.0f;
        this.j = new int[2];
        this.k = new int[2];
        this.r = -1;
        this.v = -1;
        this.K = new Animation.AnimationListener() { // from class: X.1EUw
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                SwipeRefreshLayout.OnRefreshListener onRefreshListener;
                SwipeRefreshLayout swipeRefreshLayout = this.a;
                if (swipeRefreshLayout.c) {
                    swipeRefreshLayout.N.LIZIZ(false);
                    MaterialProgressDrawable materialProgressDrawable = this.a.A;
                    materialProgressDrawable.b.LJIJJ = 255;
                    materialProgressDrawable.start();
                    SwipeRefreshLayout swipeRefreshLayout2 = this.a;
                    if (swipeRefreshLayout2.G && (onRefreshListener = swipeRefreshLayout2.b) != null) {
                        onRefreshListener.onRefresh();
                    }
                    SwipeRefreshLayout swipeRefreshLayout3 = this.a;
                    swipeRefreshLayout3.n = swipeRefreshLayout3.u.getTop();
                    return;
                }
                swipeRefreshLayout.LJFF();
            }
        };
        this.L = new Animation() { // from class: X.1EUx
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                int iAbs;
                SwipeRefreshLayout swipeRefreshLayout = this.a;
                if (!swipeRefreshLayout.I) {
                    iAbs = swipeRefreshLayout.z - Math.abs(swipeRefreshLayout.y);
                } else {
                    iAbs = swipeRefreshLayout.z;
                }
                SwipeRefreshLayout swipeRefreshLayout2 = this.a;
                this.a.LJII((swipeRefreshLayout2.w + ((int) ((iAbs - r1) * f))) - swipeRefreshLayout2.u.getTop());
                float f2 = 1.0f - f;
                C1EV5 c1ev5 = this.a.A.b;
                if (f2 != c1ev5.LJIILLIIL) {
                    c1ev5.LJIILLIIL = f2;
                    c1ev5.LIZ();
                }
            }
        };
        this.M = new Animation() { // from class: X.1EV1
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                this.a.LJ(f);
            }
        };
        this.N = new AbstractC2286411EUq() { // from class: X.1EUr
            @Override // X.AbstractC2286411EUq
            public final void LIZ() {
            }
        };
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f8663m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f8664t = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.H = (int) (displayMetrics.density * 40.0f);
        this.u = new C840250Wqy(getContext());
        MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable(getContext(), this);
        this.A = materialProgressDrawable;
        materialProgressDrawable.b.LJIL = -328966;
        this.u.setImageDrawable(materialProgressDrawable);
        this.u.setVisibility(8);
        addView(this.u);
        ViewCompat.setChildrenDrawingOrderEnabled(this, true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.z = i;
        this.e = i;
        this.h = new NestedScrollingParentHelper(this);
        this.i = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.H;
        this.n = i2;
        this.y = i2;
        LJ(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8661O);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.i.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.h.onNestedScrollAccepted(view, view2, i);
        startNestedScroll(i & 2);
        this.g = 0.0f;
        this.l = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if (isEnabled() && !this.c && (i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.i.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.g;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.g = 0.0f;
                } else {
                    this.g = f - f2;
                    iArr[1] = i2;
                }
                LIZLLL(this.g);
            }
        }
        if (this.I && i2 > 0 && this.g == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.u.setVisibility(8);
        }
        int[] iArr2 = this.j;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.i.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.k);
        if (i4 + this.k[1] < 0 && !LIZ()) {
            float fAbs = this.g + Math.abs(r6);
            this.g = fAbs;
            LIZLLL(fAbs);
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
            LIZIZ();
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ope100.a.sup.v4.w.swi3", "olay", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            ExceptionMonitor.ensureNotReachHere(e, "SwipeRefreshLayout");
            if (this.f) {
                throw e;
            }
        }
        int measuredWidth2 = this.u.getMeasuredWidth();
        int measuredHeight2 = this.u.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.n;
        this.u.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }
}
