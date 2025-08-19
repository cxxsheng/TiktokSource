package com.bytedance.android.xr.business.floatwindow;

import X.C0XNL;
import X.InterfaceC1823720xRv;
import X.InterpolatorC836960Wlf;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.TouchDelegate;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.floatwindow.VideoWindowLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VideoWindowLayout extends RoundKornerLinearLayout {
    public static final InterpolatorC836960Wlf q;
    public int b;
    public int c;
    public final int d;
    public VelocityTracker e;
    public float f;
    public boolean g;
    public Function0<Boolean> h;
    public boolean i;
    public boolean j;
    public final CopyOnWriteArrayList<InterfaceC1823720xRv> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7366m;
    public final Lazy n;
    public volatile boolean o;
    public ViewPropertyAnimator p;

    public final int getCurrentTouchX() {
        return this.b;
    }

    private final float getMaximumFlingVelocity() {
        return ((Number) this.f7366m.getValue()).floatValue();
    }

    private final float getMinimumFlingVelocity() {
        return ((Number) this.l.getValue()).floatValue();
    }

    public final float getDensity() {
        return ((Number) this.n.getValue()).floatValue();
    }

    static {
        new Object() { // from class: X.0xFI
        };
        q = new InterpolatorC836960Wlf(0.32d, 0.94d, 0.6d);
    }

    public final void LIZLLL() {
        this.i = false;
        Iterator<InterfaceC1823720xRv> it = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJ(null);
        }
        this.b = 0;
        this.c = 0;
    }

    public final void LJ() {
        if (getWidth() != 0 && getHeight() != 0) {
            this.j = false;
            Iterator<InterfaceC1823720xRv> it = this.k.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().LJFF(new ALambdaS867S0100000_36(this, 53));
            }
            this.b = 0;
            this.c = 0;
        }
    }

    public final void setOnTouchChecker(Function0<Boolean> function0) {
        this.h = function0;
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    public final void LIZJ(InterfaceC1823720xRv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.k.contains(listener)) {
            this.k.add(listener);
        }
    }

    @Override // com.bytedance.android.xr.business.floatwindow.RoundKornerLinearLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        boolean z;
        if (this.k.isEmpty()) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            Function0<Boolean> function0 = this.h;
            final boolean z2 = false;
            if ((function0 == null || function0.invoke().booleanValue()) && motionEvent != null) {
                if (this.e == null) {
                    this.e = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = this.e;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action == 3) {
                                if (this.i) {
                                    LIZLLL();
                                }
                                if (this.j) {
                                    LJ();
                                }
                            }
                        } else {
                            if (motionEvent.getPointerCount() <= 1) {
                                if (!this.i) {
                                    int i = rawX - this.b;
                                    int i2 = rawY - this.c;
                                    if (Math.abs(i) >= this.d || Math.abs(i2) >= this.d) {
                                        this.i = true;
                                        Iterator<InterfaceC1823720xRv> it = this.k.iterator();
                                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                        while (it.hasNext()) {
                                            it.next().LJI(rawX, rawY);
                                        }
                                    }
                                } else {
                                    Iterator<InterfaceC1823720xRv> it2 = this.k.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                    while (it2.hasNext()) {
                                        it2.next().LIZIZ(rawX, rawY);
                                    }
                                }
                            }
                            zOnTouchEvent = false;
                        }
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    } else {
                        VelocityTracker velocityTracker2 = this.e;
                        if (velocityTracker2 != null) {
                            velocityTracker2.computeCurrentVelocity(1000, getMaximumFlingVelocity());
                            velocityTracker2.getXVelocity();
                            velocityTracker2.getYVelocity();
                            velocityTracker2.recycle();
                            this.e = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ACTION_UP >> currentScaleSize = ");
                        sb.append(this.f);
                        sb.append(" canstart? ");
                        if (motionEvent.getPointerCount() == 1 && this.g) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        StringBuilderCache.release(sb);
                        if (motionEvent.getPointerCount() == 1 && this.g) {
                            ViewPropertyAnimator viewPropertyAnimatorScaleY = animate().scaleX(this.f * 1.0f).scaleY(this.f * 1.0f);
                            this.p = viewPropertyAnimatorScaleY;
                            if (viewPropertyAnimatorScaleY != null) {
                                viewPropertyAnimatorScaleY.setInterpolator(q);
                            }
                            ViewPropertyAnimator viewPropertyAnimator = this.p;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.setDuration(240L);
                            }
                            ViewPropertyAnimator viewPropertyAnimator2 = this.p;
                            if (viewPropertyAnimator2 != null) {
                                viewPropertyAnimator2.start();
                            }
                            this.g = false;
                        }
                        if (this.i) {
                            LIZLLL();
                        } else if (this.j) {
                            LJ();
                        } else {
                            if (motionEvent.getX() > getWidth() / 2) {
                                z2 = true;
                            }
                            Iterator<InterfaceC1823720xRv> it3 = this.k.iterator();
                            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                            while (it3.hasNext()) {
                                final InterfaceC1823720xRv next = it3.next();
                                getHandler().post(new Runnable() { // from class: X.0xRz
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        next.LIZ(z2);
                                    }
                                });
                            }
                        }
                    }
                    zOnTouchEvent = true;
                } else {
                    if (!this.i) {
                        if (!this.j) {
                            this.i = false;
                            this.j = false;
                            if (motionEvent.getPointerCount() == 1 && !this.g) {
                                ViewPropertyAnimator viewPropertyAnimatorScaleY2 = animate().scaleX(this.f * 0.92f).scaleY(this.f * 0.92f);
                                this.p = viewPropertyAnimatorScaleY2;
                                if (viewPropertyAnimatorScaleY2 != null) {
                                    viewPropertyAnimatorScaleY2.setInterpolator(q);
                                }
                                ViewPropertyAnimator viewPropertyAnimator3 = this.p;
                                if (viewPropertyAnimator3 != null) {
                                    viewPropertyAnimator3.setDuration(240L);
                                }
                                ViewPropertyAnimator viewPropertyAnimator4 = this.p;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.start();
                                }
                                this.g = true;
                            }
                            this.b = rawX;
                            this.c = rawY;
                            this.f = getScaleX();
                            zOnTouchEvent = true;
                        }
                    } else {
                        LIZLLL();
                    }
                    if (this.j) {
                        LJ();
                    }
                    zOnTouchEvent = false;
                }
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.VideoWindowLayout", "com_bytedance_android_xr_business_floatwindow_VideoWindowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoWindowLayout(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 10;
        this.f = 1.0f;
        this.k = new CopyOnWriteArrayList<>();
        this.l = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.bytedance.android.xr.business.floatwindow.VideoWindowLayout$minimumFlingVelocity$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(ViewConfiguration.get(context).getScaledMinimumFlingVelocity());
            }
        });
        this.f7366m = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.bytedance.android.xr.business.floatwindow.VideoWindowLayout$maximumFlingVelocity$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(ViewConfiguration.get(context).getScaledMaximumFlingVelocity());
            }
        });
        this.n = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.bytedance.android.xr.business.floatwindow.VideoWindowLayout$density$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(context.getResources().getDisplayMetrics().density);
            }
        });
        this.d = (int) (10 * getDensity());
        this.f = 1.0f;
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this, rect);
        rect.top += 20;
        rect.bottom += 20;
        rect.left += 20;
        rect.right += 20;
        setTouchDelegate(new TouchDelegate(rect, this));
        ViewCompat.setZ(this, -1.0f);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.o) {
            this.o = true;
            ViewParent parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.bytedance.android.xr.business.floatwindow.ScaleGestureFrameLayout");
            ScaleGestureFrameLayout scaleGestureFrameLayout = (ScaleGestureFrameLayout) parent;
            ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener = new ScaleGestureDetector.OnScaleGestureListener() { // from class: X.0xRw
                @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
                public final void onScaleEnd(ScaleGestureDetector detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                }

                @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
                public final boolean onScaleBegin(ScaleGestureDetector detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    VideoWindowLayout videoWindowLayout = this.a;
                    videoWindowLayout.j = true;
                    videoWindowLayout.f = videoWindowLayout.getScaleX();
                    Iterator<InterfaceC1823720xRv> it = videoWindowLayout.k.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().LIZJ();
                    }
                    return true;
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
                @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onScale(android.view.ScaleGestureDetector r8) {
                    /*
                        r7 = this;
                        java.lang.String r0 = "detector"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        float r6 = r8.getScaleFactor()
                        com.bytedance.android.xr.business.floatwindow.VideoWindowLayout r5 = r7.a
                        float r0 = r5.getScaleX()
                        r5.f = r0
                        r0 = 1065353216(0x3f800000, float:1.0)
                        int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                        if (r0 >= 0) goto L42
                        double r3 = (double) r6
                        r1 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 > 0) goto L50
                        r6 = 1063675494(0x3f666666, float:0.9)
                    L24:
                        java.util.concurrent.CopyOnWriteArrayList<X.0xRv> r0 = r5.k
                        java.util.Iterator r2 = r0.iterator()
                        java.lang.String r0 = "iterator(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    L2f:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L52
                        java.lang.Object r1 = r2.next()
                        X.0xRv r1 = (X.InterfaceC1823720xRv) r1
                        float r0 = r5.f
                        float r0 = r0 * r6
                        r1.LIZLLL(r0)
                        goto L2f
                    L42:
                        double r3 = (double) r6
                        r1 = 4607632778762754458(0x3ff199999999999a, double:1.1)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L50
                        r6 = 1066192077(0x3f8ccccd, float:1.1)
                        goto L24
                    L50:
                        float r6 = r6 * r6
                        goto L24
                    L52:
                        r0 = 1
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ScaleGestureDetectorOnScaleGestureListenerC1823730xRw.onScale(android.view.ScaleGestureDetector):boolean");
                }
            };
            scaleGestureFrameLayout.getClass();
            scaleGestureFrameLayout.b = this;
            scaleGestureFrameLayout.a = new ScaleGestureDetector(scaleGestureFrameLayout.getContext(), onScaleGestureListener);
        }
    }
}
