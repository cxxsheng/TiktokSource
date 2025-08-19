package com.ss.ugc.android.editor.track.widget;

import X.C0SSA;
import X.C0XNL;
import X.C2312451FWu;
import X.InterfaceC727780SZx;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class HorizontalScrollContainer extends ConstraintLayout implements C0SSA {
    public final Lazy a;
    public final int b;
    public final float c;
    public final float d;
    public boolean e;
    public C2312451FWu f;
    public float g;
    public float h;
    public float i;
    public ScrollState j;
    public InterfaceC727780SZx k;
    public VelocityTracker l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14162m;
    public View.OnClickListener n;
    public boolean o;
    public Function1<? super Integer, Unit> p;
    public final Lazy q;
    public float r;

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    private final Runnable getFingerStopRunner() {
        return (Runnable) this.q.getValue();
    }

    private final OverScroller getScrollerX() {
        return (OverScroller) this.a.getValue();
    }

    public final int getChildScrollX() {
        int childCount = getChildCount();
        int iMax = 0;
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                iMax = Math.max(iMax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getScrollX());
            }
        }
        return iMax;
    }

    public final int getRealScrollX() {
        int childCount = getChildCount();
        int iMax = 0;
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                iMax = Math.max(iMax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getScrollX());
            }
        }
        return iMax;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (!getScrollerX().isFinished() && getScrollerX().computeScrollOffset()) {
            D1(getScrollerX().getCurrX(), this.o);
            postInvalidateOnAnimation();
        } else {
            if (this.j != ScrollState.SETTLING) {
                return;
            }
            setScrollState(ScrollState.IDLE);
        }
    }

    @Override // X.C0SSA
    public void setOnScrollStateChangeListener(InterfaceC727780SZx interfaceC727780SZx) {
        this.k = interfaceC727780SZx;
    }

    @Override // X.C0SSA
    public void setSacleGestureDetector(C2312451FWu c2312451FWu) {
        this.f = c2312451FWu;
    }

    @Override // X.C0SSA
    public void setFingerStopListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.p = listener;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            VelocityTracker velocityTracker = this.l;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.l = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    private final void setScrollState(ScrollState scrollState) {
        if (this.j == scrollState) {
            return;
        }
        this.j = scrollState;
        int childScrollX = getChildScrollX();
        InterfaceC727780SZx interfaceC727780SZx = this.k;
        if (interfaceC727780SZx != null) {
            interfaceC727780SZx.LIZ(scrollState, childScrollX);
        }
    }

    @Override // X.C0SSA
    public void setOnBlankClickListener(View.OnClickListener onClickListener) {
        EditScroller editScroller;
        this.n = onClickListener;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                editScroller.setOnBlankClickListener$davinci_editor_trackpanel_release(onClickListener);
            }
        }
    }

    @Override // X.C0SSA
    public void setTimelineScale(float f) {
        EditScroller editScroller;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                editScroller.setTimelineScale(f);
            }
        }
    }

    @Override // X.C0SSA
    public final void w(int i) {
        EditScroller editScroller;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null && editScroller.g != i) {
                editScroller.g = i;
            }
        }
    }

    @Override // X.C0SSA
    public final void H(int i) {
        EditScroller editScroller;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                editScroller.LIZJ(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(editScroller), false, false, false);
            }
        }
    }

    @Override // X.C0SSA
    public final void LJJJLIIL(long j) {
        EditScroller editScroller;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                editScroller.e = j;
                editScroller.f = (int) (j * editScroller.h);
                editScroller.g = 0;
            }
        }
    }

    @Override // X.C0SSA
    public final void LJLL(int i) {
        if (i == 0) {
            return;
        }
        this.o = false;
        int childCount = getChildCount();
        int iMax = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                iMax = Math.max(iMax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getScrollX());
            }
        }
        setScrollState(ScrollState.SETTLING);
        getScrollerX().startScroll(iMax, 0, i, 0);
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean zOnInterceptTouchEvent;
        if (motionEvent == null) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            if (motionEvent.getPointerCount() >= 2) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
            if (motionEvent.getActionMasked() == 5) {
                C2312451FWu c2312451FWu = this.f;
                if (c2312451FWu != null) {
                    c2312451FWu.LIZJ(motionEvent, this);
                }
            } else if (!this.e && ((motionEvent.getAction() != 2 || this.j != ScrollState.DRAGGING) && !super.onInterceptTouchEvent(motionEvent))) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 2) {
                        float x = motionEvent.getX() - this.h;
                        if (Math.abs(x) >= Math.abs(motionEvent.getY() - this.i) && this.b <= Math.abs(x)) {
                            setScrollState(ScrollState.DRAGGING);
                        }
                    }
                } else {
                    this.h = motionEvent.getX();
                    this.i = motionEvent.getY();
                    this.g = motionEvent.getX();
                    if (!getScrollerX().isFinished()) {
                        getScrollerX().abortAnimation();
                    }
                }
                if (this.j != ScrollState.DRAGGING) {
                    zOnInterceptTouchEvent = false;
                }
            }
            zOnInterceptTouchEvent = true;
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.HorizontalScrollContainer", "com_ss_ugc_android_editor_track_widget_HorizontalScrollContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ScrollState scrollState;
        EditScroller editScroller;
        boolean zOnTouchEvent;
        if (motionEvent == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            if (motionEvent.getPointerCount() >= 2) {
                C2312451FWu c2312451FWu = this.f;
                if (c2312451FWu != null) {
                    c2312451FWu.LIZJ(motionEvent, this);
                }
            } else {
                VelocityTracker velocityTrackerObtain = this.l;
                if (velocityTrackerObtain == null) {
                    velocityTrackerObtain = VelocityTracker.obtain();
                    this.l = velocityTrackerObtain;
                }
                velocityTrackerObtain.addMovement(motionEvent);
                int action = motionEvent.getAction();
                if (action != 0) {
                    boolean z = false;
                    if (action != 1) {
                        if (action != 2) {
                            if (action == 3) {
                                VelocityTracker velocityTracker = this.l;
                                if (velocityTracker != null) {
                                    velocityTracker.recycle();
                                }
                                this.l = null;
                                setScrollState(ScrollState.IDLE);
                            }
                        } else {
                            ScrollState scrollState2 = this.j;
                            ScrollState scrollState3 = ScrollState.DRAGGING;
                            if (scrollState2 == scrollState3) {
                                LJJJ((int) (this.g - motionEvent.getX()), 0, true, false, false);
                            } else {
                                float x = motionEvent.getX() - this.h;
                                if (Math.abs(x) >= Math.abs(motionEvent.getY() - this.i) && this.b <= Math.abs(x)) {
                                    setScrollState(scrollState3);
                                }
                            }
                            float x2 = motionEvent.getX();
                            this.g = x2;
                            if (Math.abs(this.r - x2) >= 1.0f) {
                                this.r = this.g;
                                if (getHandler() != null) {
                                    TimonTransmit.android_view_View_removeCallbacks(this, getFingerStopRunner());
                                    TimonTransmit.android_view_View_postDelayed(this, getFingerStopRunner(), 96L);
                                }
                            }
                            if (this.j != scrollState3) {
                                z = true;
                            }
                            this.f14162m = z;
                        }
                    } else {
                        if (this.j == ScrollState.DRAGGING) {
                            velocityTrackerObtain.computeCurrentVelocity(1000, this.d);
                            float xVelocity = velocityTrackerObtain.getXVelocity();
                            if (Math.abs(xVelocity) < this.c) {
                                xVelocity = 0.0f;
                            } else {
                                float fAbs = Math.abs(xVelocity);
                                float f = this.d;
                                if (fAbs > f) {
                                    if (xVelocity > 0.0f) {
                                        xVelocity = f;
                                    } else {
                                        xVelocity = -f;
                                    }
                                }
                            }
                            float f2 = -xVelocity;
                            if (f2 == 0.0f) {
                                scrollState = ScrollState.IDLE;
                            } else {
                                int i = (int) f2;
                                int childCount = getChildCount();
                                int iMax = 0;
                                int iMax2 = 0;
                                for (int i2 = 0; i2 < childCount; i2++) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                                        iMax = Math.max(iMax, editScroller.getMaxScrollX());
                                        iMax2 = Math.max(iMax2, editScroller.getScrollX());
                                    }
                                }
                                getScrollerX().fling(iMax2, 0, i, 0, 0, iMax, 0, 0);
                                postInvalidateOnAnimation();
                                scrollState = ScrollState.SETTLING;
                            }
                            setScrollState(scrollState);
                        } else if (this.f14162m) {
                            View.OnClickListener onClickListener = this.n;
                            if (onClickListener != null) {
                                onClickListener.onClick(this);
                            }
                            setScrollState(ScrollState.IDLE);
                        }
                        VelocityTracker velocityTracker2 = this.l;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                        }
                        this.l = null;
                    }
                } else {
                    this.f14162m = true;
                }
            }
            zOnTouchEvent = true;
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.HorizontalScrollContainer", "com_ss_ugc_android_editor_track_widget_HorizontalScrollContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        D1(i, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalScrollContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        LJJJ(i, i2, false, false, false);
    }

    public final void D1(int i, boolean z) {
        EditScroller editScroller;
        this.o = z;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                editScroller.LIZJ(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(editScroller), z, false, false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalScrollContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setFocusable(true);
        setDescendantFocusability(262144);
        setVerticalScrollBarEnabled(false);
        setVerticalFadingEdgeEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setHorizontalFadingEdgeEnabled(false);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(context, 1402));
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.c = r1.getScaledMinimumFlingVelocity();
        this.d = r1.getScaledMaximumFlingVelocity();
        this.j = ScrollState.IDLE;
        this.o = true;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1401));
        this.r = -1.0f;
    }

    @Override // X.C0SSA
    public final void LJJJ(int i, int i2, boolean z, boolean z2, boolean z3) {
        EditScroller editScroller;
        this.o = z;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                editScroller.LIZIZ(i, i2, z, z2, z3);
            }
        }
    }
}
