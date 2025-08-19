package com.ss.android.ugc.aweme.common.widget;

import X.C0XNL;
import X.C1700910uFq;
import X.C1CSL;
import X.C1CSN;
import X.C1CSO;
import X.C1CSP;
import X.C2231971CHg;
import X.InterfaceC1698150uBO;
import X.InterfaceC21624819dL;
import X.ViewOnAttachStateChangeListenerC2217261BjV;
import Y.AObjectS524S0100000_47;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.util.ReplayReflectable;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.RTViewPager;
import com.ss.android.ugc.aweme.experiment.RTViewPagerSlideDurationAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

@ReplayReflectable
/* loaded from: classes43.dex */
public class RTViewPager extends VerticalViewPager {
    public static final /* synthetic */ int e5 = 0;
    public boolean T4;
    public boolean U4;
    public int V4;
    public int W4;
    public int X4;
    public boolean Y4;
    public final HashSet<C2231971CHg> Z4;
    public final HashSet<Integer> a5;
    public final Interpolator b5;
    public final C1CSL c5;
    public final ViewOnAttachStateChangeListenerC2217261BjV d5;

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager, android.view.View
    public final void computeScroll() {
        if (!this.T4) {
            super.computeScroll();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager, X.InterfaceC821940W6b
    public int getFakeScrollY() {
        if (this.T4) {
            return this.W4;
        }
        return super.getScrollY();
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a5.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ() throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r7 = this;
            boolean r0 = r7.U4
            if (r0 == 0) goto L5
            return
        L5:
            r4 = 1
            r7.U4 = r4
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.RTViewPagerOpt.LIZ
            java.lang.String r6 = r7.C2
            r5 = 0
            if (r6 == 0) goto L61
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.experiment.RTViewPagerOpt.LIZIZ
            java.lang.Object r2 = r3.getValue()
            java.util.Set r2 = (java.util.Set) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 45
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L61
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.RTViewPagerOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L56
            r0 = 1
        L3c:
            r7.T4 = r0
            if (r0 == 0) goto La1
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.FixMatrixCrash.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L54
            r6 = 1
        L4f:
            X.1CHh r0 = X.C2231971CHg.LIZIZ
            if (r0 == 0) goto L8a
            goto L63
        L54:
            r6 = 0
            goto L4f
        L56:
            java.lang.Object r0 = r3.getValue()
            java.util.Set r0 = (java.util.Set) r0
            boolean r0 = r0.contains(r6)
            goto L3c
        L61:
            r0 = 0
            goto L3c
        L63:
            java.lang.reflect.Constructor<android.animation.Animator> r2 = r0.LIZ     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7c java.lang.InstantiationException -> L7e
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7c java.lang.InstantiationException -> L7e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7c java.lang.InstantiationException -> L7e
            r1[r5] = r0     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7c java.lang.InstantiationException -> L7e
            r0 = 1120403456(0x42c80000, float:100.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7c java.lang.InstantiationException -> L7e
            r1[r4] = r0     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7c java.lang.InstantiationException -> L7e
            r2.newInstance(r1)     // Catch: java.lang.IllegalAccessException -> L7a java.lang.reflect.InvocationTargetException -> L7c java.lang.InstantiationException -> L7e
            goto L8c
        L7a:
            r5 = move-exception
            goto L7f
        L7c:
            r5 = move-exception
            goto L7f
        L7e:
            r5 = move-exception
        L7f:
            java.lang.String r3 = "java/lang/reflect/InvocationTargetException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ani.RenderNodeAnimator"
            java.lang.String r0 = "isSupported"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
        L8a:
            r0 = 0
            goto L8d
        L8c:
            r0 = 1
        L8d:
            if (r6 == 0) goto La2
            if (r0 == 0) goto La2
        L91:
            r7.T4 = r4
            if (r0 == 0) goto L97
            if (r6 != 0) goto La1
        L97:
            X.1Ban r2 = new X.1Ban
            r2.<init>()
            r0 = 20000(0x4e20, double:9.8813E-320)
            t.TimonTransmit.android_view_View_postDelayed(r7, r2, r0)
        La1:
            return
        La2:
            r4 = 0
            goto L91
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.widget.RTViewPager.LJJJJJ():void");
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager
    public final void LJJIII(int i) {
        this.X4 = i;
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager
    public final void LJIILL(boolean z) {
        super.LJIILL(z);
        if (this.T4) {
            LJJJJJL(-this.V4);
            this.Y4 = false;
        }
    }

    public final void LJJJJJL(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2).setTranslationY(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        boolean zOnInterceptTouchEvent;
        if (this.T4 && this.X4 == 2) {
            zOnInterceptTouchEvent = false;
            if (!this.B4 && !this.v1) {
                int action = motionEvent.getAction() & 255;
                if (action != 3 && action != 1) {
                    if (action == 0) {
                        this.V = motionEvent.getX();
                        this.H0 = motionEvent.getX();
                        this.W = motionEvent.getY();
                        this.L0 = motionEvent.getY();
                        this.P0 = motionEvent.getPointerId(0);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        this.B = false;
                        LJJIIZI();
                        this.E = true;
                    }
                    if (this.V0 == null) {
                        this.V0 = VelocityTracker.obtain();
                    }
                    this.V0.addMovement(motionEvent);
                    zOnInterceptTouchEvent = true;
                } else {
                    LJJIJL();
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RTViewPager intercept mDisableScroll:");
                sb.append(this.B4);
                sb.append(" mFakeDragging:");
                sb.append(this.c5);
                CrashlyticsWrapper.log(5, "RTViewPager", StringBuilderCache.release(sb));
            }
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.RTViewPager", "com_ss_android_ugc_aweme_common_widget_RTViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager, X.AbstractC2139508Jq, X.AbstractC2139608Jr, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        boolean zOnTouchEvent;
        InterfaceC1698150uBO interfaceC1698150uBO;
        if (this.T4 && this.X4 == 2) {
            int action = motionEvent.getAction() & 255;
            zOnTouchEvent = false;
            if (this.B4) {
                CrashlyticsWrapper.log(5, "RTViewPager", "RT onTouch by mDisableScroll");
            } else {
                if (this.v1) {
                    CrashlyticsWrapper.log(5, "RTViewPager", "RT onTouch by mFakeDragging");
                } else {
                    if (this.V0 == null) {
                        this.V0 = VelocityTracker.obtain();
                    }
                    this.V0.addMovement(motionEvent);
                    try {
                        if (action != 0) {
                            if (action != 1) {
                                if (action != 2) {
                                    if (action != 3) {
                                        if (action != 5) {
                                            if (action == 6) {
                                                LJJIIJ(motionEvent);
                                                this.W = motionEvent.getY(motionEvent.findPointerIndex(this.P0));
                                            }
                                        } else {
                                            int actionIndex = motionEvent.getActionIndex();
                                            this.W = motionEvent.getY(actionIndex);
                                            this.P0 = motionEvent.getPointerId(actionIndex);
                                        }
                                    } else {
                                        if (this.E) {
                                            LJJIJLIJ(this.g, 0, true, false, false);
                                            zOnTouchEvent = LJJIJL();
                                        }
                                        this.y2 = 1.0f;
                                    }
                                } else if (this.E) {
                                    this.W = motionEvent.getY(motionEvent.findPointerIndex(this.P0));
                                }
                            } else {
                                if (this.E) {
                                    VelocityTracker velocityTracker = this.V0;
                                    velocityTracker.computeCurrentVelocity(1000, this.g1);
                                    int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.P0);
                                    this.B = true;
                                    int clientHeight = getClientHeight();
                                    int fakeScrollY = getFakeScrollY();
                                    C1CSO c1csoLJIL = LJIL();
                                    if (c1csoLJIL != null) {
                                        float f = clientHeight;
                                        int i = c1csoLJIL.LIZIZ;
                                        int iLJIJI = LJIJI(i, ((fakeScrollY / f) - c1csoLJIL.LJ) / (c1csoLJIL.LIZLLL + (this.o / f)), yVelocity, (int) (motionEvent.getY(motionEvent.findPointerIndex(this.P0)) - this.L0));
                                        if (iLJIJI > i && (interfaceC1698150uBO = this.p4) != null) {
                                            interfaceC1698150uBO.LIZ();
                                        }
                                        List<InterfaceC21624819dL> list = this.u2;
                                        if (list != null && !((ArrayList) list).isEmpty()) {
                                            Iterator it = ((ArrayList) this.u2).iterator();
                                            while (it.hasNext()) {
                                                ((InterfaceC21624819dL) it.next()).LIZ(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()), Integer.valueOf(action));
                                            }
                                        }
                                        LJJIZ(iLJIJI, true, true, yVelocity);
                                    }
                                    zOnTouchEvent = LJJIJL();
                                }
                                this.y2 = 1.0f;
                            }
                            if (zOnTouchEvent) {
                                ViewCompat.postInvalidateOnAnimation(this);
                            }
                        } else {
                            this.V = motionEvent.getX();
                            this.H0 = motionEvent.getX();
                            this.W = motionEvent.getY();
                            this.L0 = motionEvent.getY();
                            this.P0 = motionEvent.getPointerId(0);
                        }
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.RTViewPager", "com_ss_android_ugc_aweme_common_widget_RTViewPager__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        C1700910uFq c1700910uFq = C1700910uFq.LIZ;
                        AObjectS524S0100000_47 aObjectS524S0100000_47 = new AObjectS524S0100000_47(e, 1);
                        c1700910uFq.getClass();
                        C1700910uFq.LIZ(aObjectS524S0100000_47);
                        ExceptionMonitor.ensureNotReachHere(e);
                        CrashlyticsWrapper.catchException(e);
                    }
                }
                zOnTouchEvent = true;
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com.w.RTViewPager", "com_ss_android_ugc_aweme_common_widget_RTViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager, android.view.View
    public final void scrollTo(int i, int i2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        LJJJJJ();
        if (!this.T4) {
            super.scrollTo(i, i2);
            return;
        }
        int i3 = this.W4;
        this.W4 = i2;
        if (this.X4 != 2 || this.Y4) {
            this.V4 = i2;
            LJJJJJL(-i2);
        }
        onScrollChanged(getScrollX(), this.W4, getScrollX(), i3);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1BjV] */
    public RTViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z4 = new HashSet<>();
        this.a5 = new HashSet<>();
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(3.0f);
        this.b5 = decelerateInterpolator;
        C1CSL c1csl = new C1CSL();
        this.c5 = c1csl;
        C1CSP c1csp = new C1CSP() { // from class: X.1CSM
            @Override // X.C1CSN
            public final void onScrollStart() {
            }

            @Override // X.C1CSN
            public final void onScrollEnd() {
                RTViewPager rTViewPager = this.LIZ;
                if (rTViewPager.a5.isEmpty() && rTViewPager.c5.d) {
                    rTViewPager.LJIILL(true);
                }
                this.LIZ.Y4 = false;
            }

            @Override // X.C1CSN
            public final void LIZ(C1CSL c1csl2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                int i = c1csl2.h;
                this.LIZ.scrollTo(0, i);
                this.LIZ.LJJIIJZLJL(i);
            }
        };
        this.d5 = new View.OnAttachStateChangeListener() { // from class: X.1BjV
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                this.a.a5.remove(Integer.valueOf(view.hashCode()));
            }
        };
        c1csl.b = Math.max(34L, 16L);
        c1csl.k = decelerateInterpolator;
        if (c1csl.j == null) {
            c1csl.j = new ArrayList<>();
        }
        c1csl.j.add(c1csp);
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager
    public final void LJJIJIIJI(int i, int i2, int i3, int i4) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        float fMin;
        C1CSO c1csoLJJI;
        C1CSO c1csoLJJI2;
        if (!this.T4) {
            super.LJJIJIIJI(i, i2, i3, i4);
            return;
        }
        boolean z = false;
        if (i2 > 0 && !this.c.isEmpty()) {
            if (!this.c5.d) {
                this.Y4 = true;
                int clientHeight = getClientHeight();
                if (SettingsManager.getInstance().getDoubleValue("recommend_fix_splash_bug", 1.5d) > 0.0d) {
                    z = true;
                }
                if (z) {
                    int i5 = this.c5.g / i2;
                    int i6 = i5 * clientHeight;
                    if (SettingsManager.getInstance().getBooleanValue("fix_viewpager_bug_by_item_info_offset", true) && (c1csoLJJI2 = LJJI(this.g)) != null) {
                        int i7 = (int) (c1csoLJJI2.LJ * clientHeight);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("use itemInfo to calculate finalY after = ");
                        sb.append(i7);
                        sb.append(" before= ");
                        sb.append(i6);
                        CrashlyticsWrapper.log(4, "RTViewPager", StringBuilderCache.release(sb));
                        i6 = i7;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getCurItem = ");
                    sb2.append(getCurrentItem());
                    sb2.append(" scrollY = ");
                    sb2.append(getScrollY());
                    sb2.append(" fakeScrollY = ");
                    sb2.append(getFakeScrollY());
                    sb2.append(" finalY = ");
                    sb2.append(getClientHeight() * getCurrentItem());
                    sb2.append(" trueCount = ");
                    sb2.append(i5);
                    sb2.append(" newY = ");
                    sb2.append(i6);
                    CrashlyticsWrapper.log(4, "RTViewPager", StringBuilderCache.release(sb2));
                    this.c5.g = i6;
                } else {
                    CrashlyticsWrapper.log(4, "RTViewPager", "use origin logic");
                    this.c5.g = getCurrentItem() * clientHeight;
                }
                Iterator<C2231971CHg> it = this.Z4.iterator();
                while (it.hasNext()) {
                    Animator animator = it.next().LIZ;
                    if (animator != null) {
                        animator.cancel();
                    }
                }
                this.Z4.clear();
                return;
            }
            int fakeScrollY = (int) ((getFakeScrollY() / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3));
            if (this.X4 == 0 && (c1csoLJJI = LJJI(this.g)) != null) {
                fakeScrollY = (int) (c1csoLJJI.LJ * getClientHeight());
            }
            scrollTo(getScrollX(), fakeScrollY);
            return;
        }
        C1CSO c1csoLJJI3 = LJJI(this.g);
        if (c1csoLJJI3 != null) {
            fMin = Math.min(c1csoLJJI3.LJ, this.f9223t);
        } else {
            fMin = 0.0f;
        }
        int paddingTop = (int) (fMin * ((i - getPaddingTop()) - getPaddingBottom()));
        if (paddingTop != getFakeScrollY()) {
            LJIILL(false);
            scrollTo(getScrollX(), paddingTop);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        if (this.T4 && this.X4 != 2) {
            LJJJJJL(-this.W4);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.widget.VerticalViewPager
    public final void LJJJJ(int i, int i2, int i3, int i4, int i5) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        LJJJJJ();
        if (!this.T4) {
            super.LJJJJ(i, i2, i3, i4, i5);
            return;
        }
        int i6 = i4 + i2;
        if (i6 == this.V4) {
            return;
        }
        int iFloatValue = (int) (i5 * ((Number) RTViewPagerSlideDurationAB.LIZ.getValue()).floatValue());
        this.V4 = i6;
        C1CSL c1csl = this.c5;
        if (!c1csl.d) {
            Choreographer.getInstance().removeFrameCallback(c1csl);
            c1csl.c = -1L;
            c1csl.d = true;
            ArrayList<C1CSN> arrayList = c1csl.j;
            if (arrayList != null && c1csl.i) {
                Iterator<C1CSN> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onScrollCancel();
                }
            }
            this.c5.LIZ(this.W4, i6, iFloatValue);
        } else {
            c1csl.LIZ(i2, i6, iFloatValue);
        }
        Trace.beginSection("startFakeScroll");
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i7);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.removeOnAttachStateChangeListener(this.d5);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.addOnAttachStateChangeListener(this.d5);
            final C2231971CHg c2231971CHgLIZ = C2231971CHg.LIZ(-this.V4, 1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            c2231971CHgLIZ.LIZJ(this.b5);
            c2231971CHgLIZ.LIZIZ(iFloatValue);
            final int iHashCode = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.hashCode();
            AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.1CSK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("animator start ");
                    sb.append(iHashCode);
                    Trace.beginSection(StringBuilderCache.release(sb));
                    this.d.a5.add(Integer.valueOf(iHashCode));
                    Trace.endSection();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("animator end ");
                    sb.append(iHashCode);
                    Trace.beginSection(StringBuilderCache.release(sb));
                    this.d.a5.remove(Integer.valueOf(iHashCode));
                    this.d.Z4.remove(c2231971CHgLIZ);
                    RTViewPager rTViewPager = this.d;
                    if (rTViewPager.a5.isEmpty() && rTViewPager.c5.d) {
                        rTViewPager.LJIILL(true);
                    }
                    Trace.endSection();
                }
            };
            Animator animator = c2231971CHgLIZ.LIZ;
            if (animator != null) {
                TimonTransmit.android_animation_Animator_addListener(animator, animatorListenerAdapter);
            }
            c2231971CHgLIZ.LIZLLL();
            this.Z4.add(c2231971CHgLIZ);
        }
        Trace.endSection();
    }
}
