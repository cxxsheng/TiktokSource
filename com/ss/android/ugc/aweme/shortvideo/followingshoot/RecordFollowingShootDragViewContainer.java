package com.ss.android.ugc.aweme.shortvideo.followingshoot;

import X.C0XNL;
import X.C1227280hvv;
import X.C695720RAp;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootDragViewContainer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class RecordFollowingShootDragViewContainer extends FrameLayout {
    public final Lazy a;
    public View b;
    public boolean c;
    public int d;
    public final C1227280hvv e;

    private final ViewDragHelper getViewDragHelper() {
        return (ViewDragHelper) this.a.getValue();
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        ViewDragHelper viewDragHelper = getViewDragHelper();
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public final void LIZIZ() {
        View view = this.b;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragView");
            view = null;
        }
        Object tag = view.getTag(R.id.gi1);
        if (tag != null && (tag instanceof C695720RAp)) {
            C695720RAp c695720RAp = (C695720RAp) tag;
            View view3 = this.b;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragView");
                view3 = null;
            }
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(c695720RAp.LIZ - getPaddingLeft(), c695720RAp.LIZIZ - getPaddingTop(), 0, 0);
            View view4 = this.b;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragView");
            } else {
                view2 = view4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            LIZIZ();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zShouldInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewDragHelper viewDragHelper = getViewDragHelper();
        if (viewDragHelper != null) {
            zShouldInterceptTouchEvent = viewDragHelper.shouldInterceptTouchEvent(ev);
        } else {
            zShouldInterceptTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zShouldInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.fol67.RecordFollowingShootDragViewContainer", "com_ss_android_ugc_aweme_shortvideo_followingshoot_RecordFollowingShootDragViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        ViewDragHelper viewDragHelper = getViewDragHelper();
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(event);
        }
        ViewDragHelper viewDragHelper2 = getViewDragHelper();
        if (viewDragHelper2 != null && viewDragHelper2.getCapturedView() != null) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.fol67.RecordFollowingShootDragViewContainer", "com_ss_android_ugc_aweme_shortvideo_followingshoot_RecordFollowingShootDragViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void settleToNearestSide(View view) {
        int top = view.getTop();
        boolean z = false;
        LIZ(top, view, false);
        int paddingLeft = getPaddingLeft();
        int width = (getWidth() - view.getWidth()) - getPaddingRight();
        int left = view.getLeft();
        if (Math.abs(left - paddingLeft) < Math.abs(left - width)) {
            ViewDragHelper viewDragHelper = getViewDragHelper();
            if (viewDragHelper != null) {
                viewDragHelper.settleCapturedViewAt(paddingLeft, top);
            }
            LIZ(paddingLeft, view, true);
            z = true;
        } else {
            ViewDragHelper viewDragHelper2 = getViewDragHelper();
            if (viewDragHelper2 != null) {
                viewDragHelper2.settleCapturedViewAt(width, top);
            }
            LIZ(width, view, true);
        }
        this.c = z;
        LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hvv] */
    public RecordFollowingShootDragViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1166));
        this.c = true;
        this.e = new ViewDragHelper.Callback() { // from class: X.0hvv
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewHorizontalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getWidth();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getHeight();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                Intrinsics.checkNotNullParameter(child, "child");
                View view = this.LIZ.b;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragView");
                    view = null;
                }
                return Intrinsics.areEqual(view, child);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                super.onViewReleased(releasedChild, f, f2);
                this.LIZ.settleToNearestSide(releasedChild);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i, this.LIZ.getPaddingLeft());
                if (i > (this.LIZ.getWidth() - this.LIZ.getPaddingRight()) - child.getMeasuredWidth()) {
                    return (this.LIZ.getWidth() - this.LIZ.getPaddingRight()) - child.getMeasuredWidth();
                }
                return iCoerceAtLeast;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                RecordFollowingShootDragViewContainer recordFollowingShootDragViewContainer = this.LIZ;
                recordFollowingShootDragViewContainer.d = i;
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i, recordFollowingShootDragViewContainer.getPaddingTop());
                if (i > (this.LIZ.getHeight() - this.LIZ.getPaddingBottom()) - child.getMeasuredHeight()) {
                    return (this.LIZ.getHeight() - this.LIZ.getPaddingBottom()) - child.getMeasuredHeight();
                }
                return iCoerceAtLeast;
            }
        };
    }

    public static void LIZ(int i, View view, boolean z) {
        Object tag = view.getTag(R.id.gi1);
        if (tag != null && (tag instanceof C695720RAp)) {
            C695720RAp c695720RAp = (C695720RAp) tag;
            if (z) {
                c695720RAp.LIZ = i;
            } else {
                c695720RAp.LIZIZ = i;
            }
        }
    }
}
