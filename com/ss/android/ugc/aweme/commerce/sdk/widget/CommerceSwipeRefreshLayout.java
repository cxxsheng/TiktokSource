package com.ss.android.ugc.aweme.commerce.sdk.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.widget.FixedHeadView;
import com.ss.android.ugc.aweme.commerce.sdk.widget.CommerceSwipeRefreshLayout;
import com.ss.android.ugc.aweme.commerce.sdk.widget.FixedRecyclerView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CommerceSwipeRefreshLayout extends ViewGroup {
    public final ViewDragHelper a;
    public FixedRecyclerView b;
    public FixedHeadView c;
    public int d;
    public boolean e;
    public Function0<Unit> f;
    public int g;

    @Override // android.view.View
    public final void computeScroll() {
        ViewDragHelper viewDragHelper = this.a;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public Integer getRefreshState() {
        FixedHeadView fixedHeadView = this.c;
        if (fixedHeadView != null) {
            return Integer.valueOf(fixedHeadView.getAnimState());
        }
        return null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.widget.FixedHeadView");
        this.c = (FixedHeadView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.widget.FixedRecyclerView");
        this.b = (FixedRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
    }

    public final void LIZ() {
        Integer refreshState = getRefreshState();
        if (refreshState == null || refreshState.intValue() != 0) {
            FixedHeadView fixedHeadView = this.c;
            if (fixedHeadView != null) {
                fixedHeadView.setRefreshStatus(0);
            }
            ViewDragHelper viewDragHelper = this.a;
            if (viewDragHelper != null) {
                FixedHeadView fixedHeadView2 = this.c;
                Intrinsics.checkNotNull(fixedHeadView2, "null cannot be cast to non-null type android.view.View");
                viewDragHelper.smoothSlideViewTo(fixedHeadView2, 0, -this.d);
            }
            ViewDragHelper viewDragHelper2 = this.a;
            if (viewDragHelper2 != null) {
                FixedRecyclerView fixedRecyclerView = this.b;
                Intrinsics.checkNotNull(fixedRecyclerView, "null cannot be cast to non-null type android.view.View");
                viewDragHelper2.smoothSlideViewTo(fixedRecyclerView, 0, 0);
            }
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public final void setOnRefreshListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ViewDragHelper viewDragHelper = this.a;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(event);
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.CommerceSwipeRefreshLayout", "com_ss_android_ugc_aweme_commerce_sdk_widget_CommerceSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zShouldInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewDragHelper viewDragHelper = this.a;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.CommerceSwipeRefreshLayout", "com_ss_android_ugc_aweme_commerce_sdk_widget_CommerceSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        addView(new FixedHeadView(context, null, 0), 0);
        this.a = ViewDragHelper.create(this, new ViewDragHelper.Callback() { // from class: X.0hxk
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return 0;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                super.onViewDragStateChanged(i);
                this.LIZ.g = i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getTop() + 1;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewCaptured(View capturedChild, int i) {
                Intrinsics.checkNotNullParameter(capturedChild, "capturedChild");
                super.onViewCaptured(capturedChild, i);
                this.LIZ.e = false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                Intrinsics.checkNotNullParameter(child, "child");
                return Intrinsics.areEqual(this.LIZ.b, child);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                RecyclerView.LayoutManager layoutManager;
                Intrinsics.checkNotNullParameter(child, "child");
                FixedRecyclerView fixedRecyclerView = this.LIZ.b;
                if (fixedRecyclerView != null) {
                    layoutManager = fixedRecyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                if (((StaggeredGridLayoutManager) layoutManager).findFirstCompletelyVisibleItemPositions(new int[]{0, 0})[0] == 0) {
                    int i3 = this.LIZ.d;
                    if (i > i3 * 2) {
                        return i3 * 2;
                    }
                    if (i > 0) {
                        return i;
                    }
                }
                return 0;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                int top;
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                super.onViewReleased(releasedChild, f, f2);
                CommerceSwipeRefreshLayout commerceSwipeRefreshLayout = this.LIZ;
                commerceSwipeRefreshLayout.e = true;
                FixedRecyclerView fixedRecyclerView = commerceSwipeRefreshLayout.b;
                if (fixedRecyclerView != null) {
                    top = fixedRecyclerView.getTop();
                } else {
                    top = 0;
                }
                CommerceSwipeRefreshLayout commerceSwipeRefreshLayout2 = this.LIZ;
                int i = commerceSwipeRefreshLayout2.d;
                if (top < i) {
                    ViewDragHelper viewDragHelper = commerceSwipeRefreshLayout2.a;
                    if (viewDragHelper != null) {
                        viewDragHelper.smoothSlideViewTo(releasedChild, 0, 0);
                    }
                    this.LIZ.LIZ();
                } else {
                    ViewDragHelper viewDragHelper2 = commerceSwipeRefreshLayout2.a;
                    if (viewDragHelper2 != null) {
                        viewDragHelper2.smoothSlideViewTo(releasedChild, 0, i);
                    }
                }
                ViewCompat.postInvalidateOnAnimation(this.LIZ);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
                Function0<Unit> function0;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onViewPositionChanged(changedView, i, i2, i3, i4);
                CommerceSwipeRefreshLayout commerceSwipeRefreshLayout = this.LIZ;
                FixedHeadView fixedHeadView = commerceSwipeRefreshLayout.c;
                if (fixedHeadView != null) {
                    fixedHeadView.layout(i, i2 - commerceSwipeRefreshLayout.d, fixedHeadView.getMeasuredWidth(), i2);
                }
                if (i2 == 0) {
                    FixedHeadView fixedHeadView2 = this.LIZ.c;
                    if (fixedHeadView2 != null) {
                        fixedHeadView2.setRefreshStatus(0);
                        return;
                    }
                    return;
                }
                CommerceSwipeRefreshLayout commerceSwipeRefreshLayout2 = this.LIZ;
                int i5 = commerceSwipeRefreshLayout2.d;
                if (i2 < i5 && i4 > 0 && !commerceSwipeRefreshLayout2.e) {
                    FixedHeadView fixedHeadView3 = commerceSwipeRefreshLayout2.c;
                    if (fixedHeadView3 == null) {
                        return;
                    }
                    fixedHeadView3.setRefreshStatus(1);
                    return;
                }
                if (i2 > i5 && i4 > 0 && !commerceSwipeRefreshLayout2.e) {
                    FixedHeadView fixedHeadView4 = commerceSwipeRefreshLayout2.c;
                    if (fixedHeadView4 == null) {
                        return;
                    }
                    fixedHeadView4.setRefreshStatus(2);
                    return;
                }
                if (i2 > i5 && i4 < 0 && commerceSwipeRefreshLayout2.e) {
                    FixedHeadView fixedHeadView5 = commerceSwipeRefreshLayout2.c;
                    if (fixedHeadView5 == null) {
                        return;
                    }
                    fixedHeadView5.setRefreshStatus(3);
                    return;
                }
                if (i2 != i5 || !commerceSwipeRefreshLayout2.e) {
                    return;
                }
                FixedHeadView fixedHeadView6 = commerceSwipeRefreshLayout2.c;
                if (fixedHeadView6 != null) {
                    fixedHeadView6.setRefreshStatus(4);
                }
                CommerceSwipeRefreshLayout commerceSwipeRefreshLayout3 = this.LIZ;
                if (!commerceSwipeRefreshLayout3.e || (function0 = commerceSwipeRefreshLayout3.f) == null) {
                    return;
                }
                function0.invoke();
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        int measuredHeight2;
        FixedHeadView fixedHeadView = this.c;
        if (fixedHeadView != null) {
            measuredHeight = fixedHeadView.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        this.d = measuredHeight;
        FixedRecyclerView fixedRecyclerView = this.b;
        if (fixedRecyclerView != null) {
            measuredHeight2 = fixedRecyclerView.getMeasuredHeight();
        } else {
            measuredHeight2 = 0;
        }
        if (this.g == 0) {
            FixedRecyclerView fixedRecyclerView2 = this.b;
            if (fixedRecyclerView2 != null) {
                fixedRecyclerView2.layout(i, 0, i3, measuredHeight2);
            }
            FixedHeadView fixedHeadView2 = this.c;
            if (fixedHeadView2 != null) {
                fixedHeadView2.layout(i, -this.d, i3, 0);
            }
        }
    }
}
