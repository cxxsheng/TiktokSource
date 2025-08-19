package com.ss.android.ugc.aweme.swipe;

import X.C0XNL;
import X.C1212030hXK;
import X.C1227580hwP;
import X.C1227650hwW;
import X.C1AS4;
import X.InterfaceC1227600hwR;
import X.InterfaceC1227810hwm;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import com.ss.android.ugc.aweme.swipe.SlideSwipeBackLayout;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SlideSwipeBackLayout extends FrameLayout implements InterfaceC1227810hwm {
    public final float a;
    public final C1227580hwP b;
    public String c;
    public float d;
    public float e;
    public FragmentActivity f;
    public WeakReference<Activity> g;
    public String h;
    public boolean i;
    public View j;
    public final int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12881m;
    public boolean n;
    public int o;
    public int p;
    public final float q;
    public Pair<Float, Float> r;
    public final List<ISwipeBackListener> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12882t;

    @Override // X.InterfaceC1227810hwm
    public void setAnimModelGroupId(String str) {
    }

    public final String getEnterFrom() {
        return this.c;
    }

    @Override // X.InterfaceC1227810hwm
    public Pair<Float, Float> getTouchPair() {
        return this.r;
    }

    @Override // X.InterfaceC1227810hwm
    public final boolean DZ0() {
        return this.b.LJIJJLI.LIZIZ;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (!this.n) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        float f = 1 - this.d;
        this.e = f;
        if (f >= 0.0f) {
            C1227580hwP c1227580hwP = this.b;
            if (c1227580hwP.LIZ == 2) {
                boolean zComputeScrollOffset = c1227580hwP.LJIILL.computeScrollOffset();
                int currX = c1227580hwP.LJIILL.getCurrX();
                int currY = c1227580hwP.LJIILL.getCurrY();
                int left = currX - c1227580hwP.LJIIZILJ.getLeft();
                int top = currY - c1227580hwP.LJIIZILJ.getTop();
                if (left != 0) {
                    ViewCompat.offsetLeftAndRight(c1227580hwP.LJIIZILJ, left);
                }
                if (top != 0) {
                    ViewCompat.offsetTopAndBottom(c1227580hwP.LJIIZILJ, top);
                }
                if (left != 0 || top != 0) {
                    c1227580hwP.LJIILLIIL.onViewPositionChanged(c1227580hwP.LJIIZILJ, currX, currY, left, top);
                }
                if (zComputeScrollOffset) {
                    if (currX == c1227580hwP.LJIILL.getFinalX() && currY == c1227580hwP.LJIILL.getFinalY()) {
                        c1227580hwP.LJIILL.abortAnimation();
                        TimonTransmit.android_view_View_post(c1227580hwP.LJIJJ, c1227580hwP.LJJII);
                    }
                } else {
                    TimonTransmit.android_view_View_post(c1227580hwP.LJIJJ, c1227580hwP.LJJII);
                }
            }
            if (c1227580hwP.LIZ == 2) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }
    }

    @Override // X.InterfaceC1227810hwm
    public final void s5(boolean z) {
        this.l = z;
    }

    @Override // X.InterfaceC1227810hwm
    public final void lD(ISwipeBackListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.s).add(listener);
    }

    public final void LIZIZ(boolean z) {
        int i;
        Iterator it = ((ArrayList) this.s).iterator();
        while (it.hasNext()) {
            ((ISwipeBackListener) it.next()).LIZ(ISwipeBackListener.SwipeState.FINISHED);
        }
        FragmentActivity fragmentActivity = this.f;
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
        FragmentActivity fragmentActivity2 = this.f;
        if (fragmentActivity2 != null) {
            if (z) {
                i = R.anim.__res_0x7f01047c;
            } else {
                i = 0;
            }
            fragmentActivity2.overridePendingTransition(0, i);
        }
    }

    @Override // X.InterfaceC1227810hwm
    public final void Ud1(boolean z) {
        C1AS4.LIZIZ.LIZLLL("SlideSwipeBackLayout", "tryDismiss");
        Float fValueOf = Float.valueOf(-1.0f);
        this.r = new Pair<>(fValueOf, fValueOf);
        this.b.LJJIFFI = true;
        Iterator it = ((ArrayList) this.s).iterator();
        while (it.hasNext()) {
            ((ISwipeBackListener) it.next()).LIZ(ISwipeBackListener.SwipeState.START);
        }
        LIZIZ(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0hwT] */
    public SlideSwipeBackLayout(FragmentActivity context) throws Resources.NotFoundException {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 0.4f;
        this.c = "default_slide";
        this.h = "";
        new Rect();
        this.l = true;
        this.f12881m = 1;
        this.q = 1.0f;
        Float fValueOf = Float.valueOf(-1.0f);
        this.r = new Pair<>(fValueOf, fValueOf);
        this.s = new ArrayList();
        C1227580hwP c1227580hwP = new C1227580hwP(getContext(), this, new ViewDragHelper.Callback() { // from class: X.0hwT
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewHorizontalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                return 1;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                ISwipeBackListener.SwipeState swipeState;
                super.onViewDragStateChanged(i);
                SlideSwipeBackLayout slideSwipeBackLayout = this.LIZ;
                boolean z = slideSwipeBackLayout.f12882t;
                slideSwipeBackLayout.getClass();
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                swipeState = ISwipeBackListener.SwipeState.IDLE;
                            } else {
                                swipeState = ISwipeBackListener.SwipeState.FINISHED;
                            }
                        } else if (z) {
                            swipeState = ISwipeBackListener.SwipeState.SETTLING_TO_FINISH;
                        } else {
                            swipeState = ISwipeBackListener.SwipeState.SETTLING_TO_CANCEL;
                        }
                    } else {
                        swipeState = ISwipeBackListener.SwipeState.DRAGGING;
                    }
                } else {
                    swipeState = ISwipeBackListener.SwipeState.IDLE;
                }
                if (swipeState == ISwipeBackListener.SwipeState.IDLE && this.LIZ.f12882t) {
                    return;
                }
                Iterator it = ((ArrayList) this.LIZ.s).iterator();
                while (it.hasNext()) {
                    ((ISwipeBackListener) it.next()).LIZ(swipeState);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onEdgeTouched(int i, int i2) {
                super.onEdgeTouched(i, i2);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                Intrinsics.checkNotNullParameter(child, "child");
                SlideSwipeBackLayout slideSwipeBackLayout = this.LIZ;
                C1227580hwP c1227580hwP2 = slideSwipeBackLayout.b;
                int i2 = slideSwipeBackLayout.k;
                if ((c1227580hwP2.LJIIJ & (1 << i)) != 0 && (i2 & c1227580hwP2.LJII[i]) != 0) {
                    return true;
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                int i3 = this.LIZ.f12881m;
                if ((i3 & 1) != 0) {
                    return Math.min(child.getWidth(), Math.max(i, 0));
                }
                if ((i3 & 2) == 0) {
                    return 0;
                }
                return Math.min(0, Math.max(i, -child.getWidth()));
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                int width = releasedChild.getWidth();
                SlideSwipeBackLayout slideSwipeBackLayout = this.LIZ;
                int i = 0;
                if ((slideSwipeBackLayout.f12881m & 1) != 0) {
                    if (f > 0.0f || (f == 0.0f && slideSwipeBackLayout.d > slideSwipeBackLayout.a)) {
                        slideSwipeBackLayout.f12882t = true;
                        i = width + 10;
                    } else {
                        slideSwipeBackLayout.f12882t = false;
                    }
                }
                C1227580hwP c1227580hwP2 = slideSwipeBackLayout.b;
                if (c1227580hwP2.LJIJI) {
                    c1227580hwP2.LJII(i, (int) c1227580hwP2.LJIIJJI.getXVelocity(c1227580hwP2.LIZJ), (int) c1227580hwP2.LJIIJJI.getYVelocity(c1227580hwP2.LIZJ));
                    this.LIZ.invalidate();
                    return;
                }
                throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onViewPositionChanged(changedView, i, i2, i3, i4);
                SlideSwipeBackLayout slideSwipeBackLayout = this.LIZ;
                View view = slideSwipeBackLayout.j;
                if (view != null) {
                    Intrinsics.checkNotNull(view);
                    slideSwipeBackLayout.d = Math.abs(i / view.getWidth());
                }
                SlideSwipeBackLayout slideSwipeBackLayout2 = this.LIZ;
                slideSwipeBackLayout2.o = i;
                slideSwipeBackLayout2.p = i2;
                slideSwipeBackLayout2.invalidate();
                SlideSwipeBackLayout slideSwipeBackLayout3 = this.LIZ;
                if (slideSwipeBackLayout3.b.LIZ == 1) {
                    float f = slideSwipeBackLayout3.d;
                    if (f <= 1.0f && f > 0.0f) {
                        Iterator it = ((ArrayList) slideSwipeBackLayout3.s).iterator();
                        while (it.hasNext()) {
                            ((ISwipeBackListener) it.next()).LIZJ(this.LIZ.d);
                        }
                    }
                }
                SlideSwipeBackLayout slideSwipeBackLayout4 = this.LIZ;
                if (slideSwipeBackLayout4.d >= 1.0f && (fragmentActivity = slideSwipeBackLayout4.f) != null && !fragmentActivity.isFinishing()) {
                    slideSwipeBackLayout4.LIZIZ(false);
                }
            }
        });
        this.b = c1227580hwP;
        c1227580hwP.LJJ = new InterfaceC1227600hwR() { // from class: X.0hwU
            @Override // X.InterfaceC1227600hwR
            public final void LIZ() {
                Iterator it = ((ArrayList) this.LIZ.s).iterator();
                while (it.hasNext()) {
                    ((ISwipeBackListener) it.next()).LIZ(ISwipeBackListener.SwipeState.START);
                }
            }

            @Override // X.InterfaceC1227600hwR
            public final boolean LIZIZ(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                Iterator it = ((ArrayList) this.LIZ.s).iterator();
                while (it.hasNext()) {
                    if (((ISwipeBackListener) it.next()).LIZIZ(ev)) {
                        C1AS4.LIZIZ.LIZLLL("SlideSwipeBackLayout", "interceptSwipeBack return true");
                        return true;
                    }
                }
                return false;
            }
        };
        this.k = 1;
        getResources().getDrawable(R.drawable.__res_0x7f0824cc);
        invalidate();
        c1227580hwP.LJIILJJIL = 1;
    }

    public final boolean LIZ(MotionEvent motionEvent) throws JSONException {
        Activity activity;
        boolean z;
        WeakReference<Activity> weakReference = this.g;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        if (activity != null && !activity.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !this.i) {
            this.i = true;
            C1227650hwW.LIZIZ(this.f, this.h, this.c);
            C1AS4.LIZIZ.LIZ("SlideSwipeBackLayout", "previousActivityExists: previousActivity is null or destroyed");
        }
        if (this.l && z) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            C1AS4 c1as4 = C1AS4.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preventTouchEvent: enableGesture=");
            sb.append(this.l);
            sb.append(", previousActivityExists = ");
            sb.append(z);
            c1as4.LIZ("SlideSwipeBackLayout", StringBuilderCache.release(sb));
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zLJIIL;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (LIZ(ev)) {
            zLJIIL = super.onInterceptTouchEvent(ev);
        } else {
            if (ev.getAction() == 0) {
                this.r = new Pair<>(Float.valueOf(ev.getRawX()), Float.valueOf(ev.getRawY()));
            }
            try {
                zLJIIL = this.b.LJIIL(ev);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.swi.SlideSwipeBackLayout", "com_ss_android_ugc_aweme_swipe_SlideSwipeBackLayout__onInterceptTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                C1AS4.LIZIZ.LIZIZ("SlideSwipeBackLayout", "onInterceptTouchEvent", th);
                zLJIIL = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zLJIIL);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.swi.SlideSwipeBackLayout", "com_ss_android_ugc_aweme_swipe_SlideSwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (LIZ(ev)) {
            zOnTouchEvent = super.onTouchEvent(ev);
        } else {
            try {
                this.b.LJIIIIZZ(ev);
                zOnTouchEvent = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.swi.SlideSwipeBackLayout", "com_ss_android_ugc_aweme_swipe_SlideSwipeBackLayout__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                C1AS4.LIZIZ.LIZIZ("SlideSwipeBackLayout", "onTouchEvent", th);
                zOnTouchEvent = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.swi.SlideSwipeBackLayout", "com_ss_android_ugc_aweme_swipe_SlideSwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child == this.j) {
            z = true;
        } else {
            z = false;
        }
        boolean zDrawChild = super.drawChild(canvas, child, j);
        C1227580hwP c1227580hwP = this.b;
        if (!c1227580hwP.LJJIFFI && z) {
            float f = this.e;
            if (f > 0.0f && c1227580hwP.LIZ != 0) {
                int i = ((int) ((153 * f) * this.q)) << 24;
                int i2 = this.f12881m;
                if ((i2 & 1) != 0) {
                    canvas.clipRect(0, 0, child.getLeft(), getHeight());
                } else if ((i2 & 2) != 0) {
                    canvas.clipRect(child.getRight(), 0, getRight(), getHeight());
                }
                canvas.drawColor(i);
            }
        }
        return zDrawChild;
    }

    @Override // X.InterfaceC1227810hwm
    public final View oD0(FragmentActivity activity, String enterFrom, View rootView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (getChildCount() > 0) {
            C1AS4.LIZIZ.LIZ("SlideSwipeBackLayout", "wrap activity: childCount > 0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        this.f = activity;
        this.c = enterFrom;
        WeakReference<Activity> weakReference = new WeakReference<>(C1212030hXK.LIZ(activity));
        this.g = weakReference;
        Activity activity2 = weakReference.get();
        if (activity2 != null) {
            String simpleName = activity2.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            this.h = simpleName;
        }
        addView(rootView);
        this.j = rootView;
        C1227580hwP c1227580hwP = this.b;
        c1227580hwP.LJIL = activity;
        c1227580hwP.LJIJ = rootView;
        c1227580hwP.LJJIII = enterFrom;
        return this;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.n = true;
        View view = this.j;
        if (view != null) {
            int i5 = this.o;
            view.layout(i5, this.p, view.getMeasuredWidth() + i5, this.p + view.getMeasuredHeight());
        }
        this.n = false;
    }
}
