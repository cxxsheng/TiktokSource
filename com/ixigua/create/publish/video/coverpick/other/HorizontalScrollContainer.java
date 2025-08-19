package com.ixigua.create.publish.video.coverpick.other;

import X.C0LX0;
import X.C0XNL;
import X.C727800SZz;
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
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class HorizontalScrollContainer extends ConstraintLayout implements C0LX0 {
    public final int a;
    public final float b;
    public final float c;
    public float d;
    public float e;
    public float f;
    public double g;
    public boolean h;
    public TouchState i;
    public VelocityTracker j;
    public boolean k;
    public final Lazy l;

    public final C727800SZz getScaleGestureDetector() {
        return null;
    }

    public final void setScaleGestureDetector(C727800SZz c727800SZz) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final boolean getForbidScroll() {
        return this.h;
    }

    public final double getScale() {
        return this.g;
    }

    public final OverScroller getScrollerX() {
        return (OverScroller) this.l.getValue();
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (getScrollerX().computeScrollOffset()) {
            D1(getScrollerX().getCurrX(), this.k);
            postInvalidateOnAnimation();
        }
    }

    public final void setForbidScroll(boolean z) {
        this.h = z;
    }

    public final void setScale(double d) {
        this.g = d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.h) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            VelocityTracker velocityTracker = this.j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.j = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L11
            boolean r0 = super.onInterceptTouchEvent(r5)
        L6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto La1
            boolean r1 = r0.booleanValue()
            goto L8a
        L11:
            int r0 = r5.getAction()
            r2 = 2
            if (r0 != r2) goto L20
            com.ixigua.create.publish.video.coverpick.other.TouchState r1 = r4.i
            com.ixigua.create.publish.video.coverpick.other.TouchState r0 = com.ixigua.create.publish.video.coverpick.other.TouchState.SCROLLING
            if (r1 != r0) goto L20
        L1e:
            r0 = 1
            goto L6
        L20:
            int r1 = r5.getActionMasked()
            r0 = 5
            if (r1 == r0) goto L1e
            boolean r0 = super.onInterceptTouchEvent(r5)
            if (r0 != 0) goto L1e
            int r0 = r5.getAction()
            if (r0 == 0) goto L66
            if (r0 != r2) goto L5e
            float r3 = r5.getX()
            float r0 = r4.e
            float r3 = r3 - r0
            float r2 = r5.getY()
            float r0 = r4.f
            float r2 = r2 - r0
            float r1 = java.lang.Math.abs(r3)
            float r0 = java.lang.Math.abs(r2)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L5e
            int r0 = r4.a
            float r1 = (float) r0
            float r0 = java.lang.Math.abs(r3)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L5e
            com.ixigua.create.publish.video.coverpick.other.TouchState r0 = com.ixigua.create.publish.video.coverpick.other.TouchState.SCROLLING
            r4.i = r0
        L5e:
            com.ixigua.create.publish.video.coverpick.other.TouchState r1 = r4.i
            com.ixigua.create.publish.video.coverpick.other.TouchState r0 = com.ixigua.create.publish.video.coverpick.other.TouchState.SCROLLING
            if (r1 == r0) goto L1e
            r0 = 0
            goto L6
        L66:
            float r0 = r5.getX()
            r4.e = r0
            float r0 = r5.getY()
            r4.f = r0
            float r0 = r5.getX()
            r4.d = r0
            android.widget.OverScroller r0 = r4.getScrollerX()
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L5e
            android.widget.OverScroller r0 = r4.getScrollerX()
            r0.abortAnimation()
            goto L5e
        L8a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La0
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La0
            if (r0 == 0) goto La0
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La0
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La0
            if (r0 == 0) goto La0
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> La0
            defpackage.v2.LIZIZ(r1, r5, r4)     // Catch: java.lang.Exception -> La0
        La0:
            return r1
        La1:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.create.publish.video.coverpick.other.HorizontalScrollContainer.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        EditScroller editScroller;
        boolean zOnTouchEvent = false;
        if (!this.h) {
            if (motionEvent == null) {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                VelocityTracker velocityTrackerObtain = this.j;
                if (velocityTrackerObtain == null) {
                    velocityTrackerObtain = VelocityTracker.obtain();
                }
                velocityTrackerObtain.addMovement(motionEvent);
                if (this.j == null) {
                    this.j = velocityTrackerObtain;
                }
                if (motionEvent.getPointerCount() < 2 && (action = motionEvent.getAction()) != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action == 3) {
                                VelocityTracker velocityTracker = this.j;
                                if (velocityTracker != null) {
                                    velocityTracker.recycle();
                                }
                                this.j = null;
                                this.i = TouchState.REST;
                            }
                        } else {
                            TouchState touchState = this.i;
                            TouchState touchState2 = TouchState.SCROLLING;
                            if (touchState == touchState2) {
                                LJJJ((int) (this.d - motionEvent.getX()), 0, true, false, false);
                            } else {
                                float x = motionEvent.getX() - this.e;
                                if (Math.abs(x) >= Math.abs(motionEvent.getY() - this.f) && this.a <= Math.abs(x)) {
                                    this.i = touchState2;
                                }
                            }
                            this.d = motionEvent.getX();
                        }
                    } else {
                        if (this.i == TouchState.SCROLLING) {
                            velocityTrackerObtain.computeCurrentVelocity(1000, this.c);
                            float xVelocity = velocityTrackerObtain.getXVelocity();
                            if (Math.abs(xVelocity) < this.b) {
                                xVelocity = 0.0f;
                            } else {
                                float fAbs = Math.abs(xVelocity);
                                float f = this.c;
                                if (fAbs > f) {
                                    if (xVelocity > 0.0f) {
                                        xVelocity = f;
                                    } else {
                                        xVelocity = -f;
                                    }
                                }
                            }
                            float f2 = -xVelocity;
                            if (f2 != 0.0f) {
                                int i = (int) f2;
                                int childCount = getChildCount();
                                int iMax = 0;
                                int iMax2 = 0;
                                for (int i2 = 0; i2 < childCount; i2++) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                                        iMax2 = Math.max(iMax2, editScroller.getMaxScrollX());
                                        iMax = Math.max(iMax, editScroller.getScrollX());
                                    }
                                }
                                getScrollerX().fling(iMax, 0, i, 0, 0, iMax2, 0, 0);
                                postInvalidateOnAnimation();
                            }
                        }
                        VelocityTracker velocityTracker2 = this.j;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                        }
                        this.j = null;
                        this.i = TouchState.REST;
                    }
                }
                zOnTouchEvent = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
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
        int scrollX;
        this.k = z;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                if (i == -1) {
                    scrollX = editScroller.getScrollX();
                } else {
                    scrollX = i;
                }
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(editScroller);
                editScroller.b = z;
                int maxScrollX = editScroller.getMaxScrollX();
                if (scrollX < 0) {
                    scrollX = 0;
                } else if (scrollX > maxScrollX) {
                    scrollX = maxScrollX;
                }
                int maxScrollY = editScroller.getMaxScrollY();
                if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < 0) {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
                } else if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > maxScrollY) {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = maxScrollY;
                }
                editScroller.scrollTo(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalScrollContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.b = r1.getScaledMinimumFlingVelocity();
        this.c = r1.getScaledMaximumFlingVelocity();
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        this.g = 1.0d;
        this.i = TouchState.REST;
        this.k = true;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(context, 2));
    }

    @Override // X.C0LX0
    public final void LJJJ(int i, int i2, boolean z, boolean z2, boolean z3) {
        EditScroller editScroller;
        this.k = z;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                editScroller.b = z;
                int scrollX = editScroller.getScrollX() + i;
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(editScroller) + i2;
                editScroller.b = z;
                if (!z2) {
                    int maxScrollX = editScroller.getMaxScrollX();
                    if (scrollX < 0) {
                        scrollX = 0;
                    } else if (scrollX > maxScrollX) {
                        scrollX = maxScrollX;
                    }
                }
                if (!z3) {
                    int maxScrollY = editScroller.getMaxScrollY();
                    if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < 0) {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
                    } else if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > maxScrollY) {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = maxScrollY;
                    }
                }
                editScroller.scrollTo(scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            }
        }
    }
}
