package com.lynx.tasm.behavior.ui.list.container;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.list.LynxSnapHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class NestedScrollContainerView extends FrameLayout implements NestedScrollingParent2, NestedScrollingChild2 {
    public static final Interpolator sQuinticInterpolator = new Interpolator() { // from class: com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public int mActivePointerId;
    public final NestedScrollingChildHelper mChildHelper;
    public int mInitialMotionX;
    public int mInitialMotionY;
    public boolean mIsDuringAutoScroll;
    public boolean mIsVertical;
    public int mLastMotionX;
    public int mLastMotionY;
    public float mMaxFlingDistanceRatio;
    public int mMaxFlingVelocity;
    public int mMinFlingVelocity;
    public final int[] mNestedOffsets;
    public OnScrollStateChangeListener mOnScrollStateChangeListener;
    public final NestedScrollingParentHelper mParentHelper;
    public final int[] mScrollConsumed;
    public ScrollHelper mScrollHelper;
    public final int[] mScrollOffset;
    public int mScrollState;
    public final int[] mScrollStepConsumed;
    public LynxSnapHelper mSnapHelper;
    public final int[] mTargetScrollOffset;
    public int mTouchSlop;
    public VelocityTracker mVelocityTracker;

    public interface OnScrollStateChangeListener {
        void onScrollStateChange(NestedScrollContainerView nestedScrollContainerView, int i);
    }

    private int clampScrollDelta(int i, int i2, int i3) {
        int i4 = i2 + i;
        return i4 < 0 ? -i2 : i4 > i3 ? i3 - i2 : i;
    }

    public boolean isRtl() {
        return false;
    }

    public void onGestureRecognizedDuringNestedScroll(boolean z) {
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_list_container_NestedScrollContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_list_container_NestedScrollContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private int getNestedScrollAxis() {
        if (this.mIsVertical) {
            return 2;
        }
        return 1;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.mParentHelper.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.mChildHelper.isNestedScrollingEnabled();
    }

    public void stopFling() {
        this.mScrollHelper.stopFling();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    public class ScrollHelper implements Runnable {
        public CallbackRunnable _d_p;
        public CustomScrollHook mCustomScrollHook;
        public int mLastScrollX;
        public int mLastScrollY;
        public ListCustomScroller mScroller;
        public int mTotalDeltaX;
        public int mTotalDeltaY;

        private void postOnAnimationCompat() {
            TimonTransmit.android_view_View_removeCallbacks(NestedScrollContainerView.this, this);
            ViewCompat.postOnAnimation(NestedScrollContainerView.this, this);
        }

        public void stop() {
            TimonTransmit.android_view_View_removeCallbacks(NestedScrollContainerView.this, this);
            this.mScroller.abortAnimation();
            CustomScrollHook customScrollHook = this.mCustomScrollHook;
            if (customScrollHook != null) {
                customScrollHook.onSmoothScrollEnd();
                this.mCustomScrollHook = null;
            }
        }

        public void stopFling() {
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
            }
            this.mLastScrollX = 0;
            this.mLastScrollY = 0;
            this.mTotalDeltaX = 0;
            this.mTotalDeltaY = 0;
        }

        public boolean paging() {
            NestedScrollContainerView nestedScrollContainerView = NestedScrollContainerView.this;
            if (nestedScrollContainerView.mSnapHelper == null) {
                return false;
            }
            nestedScrollContainerView.setScrollState(3);
            this.mCustomScrollHook = null;
            this.mLastScrollX = NestedScrollContainerView.this.getScrollX();
            this.mLastScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(NestedScrollContainerView.this);
            this.mTotalDeltaX = 0;
            this.mTotalDeltaY = 0;
            pagingInternal(0, 0);
            postOnAnimationCompat();
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            ListCustomScroller listCustomScroller = this.mScroller;
            if (listCustomScroller.computeScrollOffset()) {
                int[] iArr = NestedScrollContainerView.this.mScrollConsumed;
                int currX = listCustomScroller.getCurrX();
                int currY = listCustomScroller.getCurrY();
                CustomScrollHook customScrollHook = this.mCustomScrollHook;
                if (customScrollHook != null) {
                    int[] iArr2 = NestedScrollContainerView.this.mTargetScrollOffset;
                    customScrollHook.onSmoothScroll(currX, currY, iArr2);
                    i = iArr2[0];
                    i2 = iArr2[1];
                } else {
                    i = currX - this.mTotalDeltaX;
                    i2 = currY - this.mTotalDeltaY;
                }
                int i3 = i - this.mLastScrollX;
                int i4 = i2 - this.mLastScrollY;
                if (NestedScrollContainerView.this.dispatchNestedPreScroll(i3, i4, iArr, null, 1)) {
                    i3 -= iArr[0];
                    i4 -= iArr[1];
                }
                NestedScrollContainerView nestedScrollContainerView = NestedScrollContainerView.this;
                int[] iArr3 = nestedScrollContainerView.mScrollStepConsumed;
                iArr3[0] = 0;
                iArr3[1] = 0;
                nestedScrollContainerView.scrollStep(i3, i4, iArr3);
                NestedScrollContainerView nestedScrollContainerView2 = NestedScrollContainerView.this;
                int[] iArr4 = nestedScrollContainerView2.mScrollStepConsumed;
                int i5 = iArr4[0];
                int i6 = iArr4[1];
                int i7 = i3 - i5;
                int i8 = i4 - i6;
                nestedScrollContainerView2.dispatchNestedScroll(i5, i6, i7, i8, null, 1);
                NestedScrollContainerView nestedScrollContainerView3 = NestedScrollContainerView.this;
                boolean z = nestedScrollContainerView3.mIsVertical;
                if (!z ? (z || (i3 != 0 && i7 != 0)) && 0 == 0 : i4 != 0 && i8 != 0) {
                    if (!nestedScrollContainerView3.hasNestedScrollingParent(1)) {
                        NestedScrollContainerView.this.setScrollState(1);
                    }
                }
                this.mLastScrollX = NestedScrollContainerView.this.getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(NestedScrollContainerView.this);
                this.mLastScrollY = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                this.mTotalDeltaX += i - this.mLastScrollX;
                this.mTotalDeltaY += i2 - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                postOnAnimationCompat();
                return;
            }
            NestedScrollContainerView.this.setScrollState(1);
            if (NestedScrollContainerView.this.hasNestedScrollingParent(1)) {
                NestedScrollContainerView.this.stopNestedScroll(1);
            }
            this.mLastScrollX = 0;
            this.mLastScrollY = 0;
            this.mTotalDeltaX = 0;
            this.mTotalDeltaY = 0;
            CustomScrollHook customScrollHook2 = this.mCustomScrollHook;
            if (customScrollHook2 == null) {
                return;
            }
            customScrollHook2.onSmoothScrollEnd();
        }

        public ScrollHelper() {
            this.mScroller = new ListCustomScroller(NestedScrollContainerView.this.getContext(), NestedScrollContainerView.sQuinticInterpolator);
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private float getAvailableScrollOffsetFromSubviews(boolean r8) {
            /*
                r7 = this;
                com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView r0 = com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.this
                boolean r3 = r0.mIsVertical
                int r0 = r0.getChildCount()
                r6 = 2139095039(0x7f7fffff, float:3.4028235E38)
                r5 = 1
                if (r0 <= 0) goto L77
                com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView r0 = com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.this
                r4 = 0
                android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r0, r4)
                boolean r0 = r0 instanceof android.view.ViewGroup
                if (r0 == 0) goto L77
                com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView r0 = com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.this
                android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r0, r4)
                android.view.ViewGroup r2 = (android.view.ViewGroup) r2
                if (r8 == 0) goto L5a
            L23:
                int r0 = r2.getChildCount()
                if (r4 >= r0) goto L4a
                android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r2, r4)
                if (r3 == 0) goto L41
                float r1 = r0.getY()
                int r0 = r0.getHeight()
            L37:
                float r0 = (float) r0
                float r1 = r1 + r0
                int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r0 >= 0) goto L3e
                r5 = r1
            L3e:
                int r4 = r4 + 1
                goto L23
            L41:
                float r1 = r0.getX()
                int r0 = r0.getWidth()
                goto L37
            L4a:
                com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView r0 = com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.this
                if (r3 == 0) goto L55
                int r0 = r0.getHeight()
            L52:
                float r0 = (float) r0
                float r5 = r5 - r0
                return r5
            L55:
                int r0 = r0.getWidth()
                goto L52
            L5a:
                int r0 = r2.getChildCount()
                if (r4 >= r0) goto L7a
                android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r2, r4)
                if (r3 == 0) goto L72
                float r1 = r0.getY()
            L6a:
                int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r0 <= 0) goto L6f
                r6 = r1
            L6f:
                int r4 = r4 + 1
                goto L5a
            L72:
                float r1 = r0.getX()
                goto L6a
            L77:
                if (r8 == 0) goto L7a
                return r5
            L7a:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.ScrollHelper.getAvailableScrollOffsetFromSubviews(boolean):float");
        }

        public void smoothScrollTo(int i, int i2) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
            }
            NestedScrollContainerView.this.setScrollState(4);
            this.mLastScrollX = NestedScrollContainerView.this.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(NestedScrollContainerView.this);
            this.mLastScrollY = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            CustomScrollHook customScrollHook = this.mCustomScrollHook;
            if (customScrollHook != null) {
                customScrollHook.onSmoothScrollStart(this.mLastScrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i, i2);
            }
            ListCustomScroller listCustomScroller = this.mScroller;
            int i3 = this.mLastScrollX;
            int i4 = this.mLastScrollY;
            listCustomScroller.startScroll(i3, i4, i - i3, i2 - i4);
            postOnAnimationCompat();
        }

        private void pagingInternal(int i, int i2) {
            int i3;
            NestedScrollContainerView nestedScrollContainerView = NestedScrollContainerView.this;
            int[] iArrFindTargetSnapOffset = nestedScrollContainerView.mSnapHelper.findTargetSnapOffset(i, i2, nestedScrollContainerView.mIsVertical, nestedScrollContainerView.isRtl());
            int i4 = iArrFindTargetSnapOffset[0] - this.mLastScrollX;
            int i5 = iArrFindTargetSnapOffset[1] - this.mLastScrollY;
            if (NestedScrollContainerView.this.mIsVertical) {
                i3 = i5;
            } else {
                i3 = i4;
            }
            int iCeil = (int) (Math.ceil(Math.ceil(Math.abs(i3) * NestedScrollContainerView.this.mSnapHelper.mSnapAlignmentMillisecondsPerPx)) / 0.3356d);
            if (iCeil < 100) {
                iCeil = 100;
            }
            this.mScroller.startScroll(this.mLastScrollX, this.mLastScrollY, i4, i5, iCeil);
        }

        public void fling(int i, int i2) {
            int width;
            float availableScrollOffsetFromSubviews;
            float availableScrollOffsetFromSubviews2;
            NestedScrollContainerView.this.setScrollState(3);
            this.mCustomScrollHook = null;
            this.mLastScrollX = NestedScrollContainerView.this.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(NestedScrollContainerView.this);
            this.mLastScrollY = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            this.mTotalDeltaX = 0;
            this.mTotalDeltaY = 0;
            NestedScrollContainerView nestedScrollContainerView = NestedScrollContainerView.this;
            if (nestedScrollContainerView.mSnapHelper == null) {
                float f = nestedScrollContainerView.mMaxFlingDistanceRatio;
                if (f > 0.0f) {
                    boolean z = nestedScrollContainerView.mIsVertical;
                    if (!z) {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = this.mLastScrollX;
                    }
                    float f2 = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    if (f == Float.MAX_VALUE) {
                        availableScrollOffsetFromSubviews = getAvailableScrollOffsetFromSubviews(true) - f2;
                        availableScrollOffsetFromSubviews2 = f2 - getAvailableScrollOffsetFromSubviews(false);
                    } else {
                        if (z) {
                            width = nestedScrollContainerView.getHeight();
                        } else {
                            width = nestedScrollContainerView.getWidth();
                        }
                        availableScrollOffsetFromSubviews = f * width;
                        availableScrollOffsetFromSubviews2 = availableScrollOffsetFromSubviews;
                    }
                    this.mScroller.fling(this.mLastScrollX, this.mLastScrollY, i, i2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, 0, 0, (int) availableScrollOffsetFromSubviews, (int) availableScrollOffsetFromSubviews2);
                } else {
                    this.mScroller.fling(this.mLastScrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i, i2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
                }
            } else {
                pagingInternal(i, i2);
            }
            postOnAnimationCompat();
        }
    }

    private void resetTouch() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        if (this.mIsVertical) {
            return 0;
        }
        return Math.max(0, super.computeHorizontalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        if (!this.mIsVertical) {
            return 0;
        }
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    public CustomScrollHook getCustomScrollHook() {
        ScrollHelper scrollHelper = this.mScrollHelper;
        if (scrollHelper != null) {
            return scrollHelper.mCustomScrollHook;
        }
        return null;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    private void initScrollView() {
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        if (this.mIsVertical) {
            return 0;
        }
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        if (getChildCount() > 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin;
            }
            return width;
        }
        return width;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        if (!this.mIsVertical) {
            return 0;
        }
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (getChildCount() > 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
            }
            return height;
        }
        return height;
    }

    public int getScrollRange() {
        int width;
        int width2;
        int paddingRight;
        if (getChildCount() <= 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0) == null) {
            return 0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
        if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
            return 0;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (this.mIsVertical) {
            width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
            width2 = getHeight() - getPaddingTop();
            paddingRight = getPaddingBottom();
        } else {
            width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin;
            width2 = getWidth() - getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        return Math.max(0, width - (width2 - paddingRight));
    }

    public void setIsVertical(boolean z) {
        this.mIsVertical = z;
    }

    public void setMaxFlingDistanceRatio(float f) {
        this.mMaxFlingDistanceRatio = f;
    }

    public void setOnScrollStateChangeListener(OnScrollStateChangeListener onScrollStateChangeListener) {
        this.mOnScrollStateChangeListener = onScrollStateChangeListener;
    }

    private void dispatchOnScrollStateChanged(int i) {
        OnScrollStateChangeListener onScrollStateChangeListener = this.mOnScrollStateChangeListener;
        if (onScrollStateChangeListener != null) {
            onScrollStateChangeListener.onScrollStateChange(this, i);
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int i) {
        return this.mChildHelper.hasNestedScrollingParent(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    public void setCustomScrollHook(CustomScrollHook customScrollHook) {
        ScrollHelper scrollHelper = this.mScrollHelper;
        if (scrollHelper != null) {
            scrollHelper.mCustomScrollHook = customScrollHook;
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.mChildHelper.setNestedScrollingEnabled(z);
    }

    public NestedScrollContainerView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (!this.mIsVertical && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (this.mIsVertical && super.canScrollVertically(i)) {
            return true;
        }
        return false;
    }

    public void setEnableScroll(final boolean z) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new View.OnTouchListener() { // from class: com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return !z;
            }
        });
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return startNestedScroll(i, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int i) {
        this.mChildHelper.stopNestedScroll(i);
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.mActivePointerId = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.mLastMotionX = x;
            this.mInitialMotionX = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.mLastMotionY = y;
            this.mInitialMotionY = y;
        }
    }

    public boolean canScrollBy(int i) {
        int i2;
        int scrollX = getScrollX();
        if (this.mIsVertical) {
            i2 = 0;
        } else {
            i2 = i;
        }
        int i3 = scrollX + i2;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (!this.mIsVertical) {
            i = 0;
        }
        int i4 = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + i;
        int scrollRange = getScrollRange();
        if (this.mIsVertical) {
            if (i4 <= 0 || i4 >= scrollRange) {
                return false;
            }
        } else if (i3 <= 0 || i3 >= scrollRange) {
            return false;
        }
        return true;
    }

    public void setScrollState(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScrollState: ");
        sb.append(this.mScrollState);
        sb.append(" -> ");
        sb.append(i);
        LLog.i("UIListContainer.NestedScrollContainerView", StringBuilderCache.release(sb));
        if (i == this.mScrollState) {
            return;
        }
        if (this.mIsDuringAutoScroll && i == 1) {
            return;
        }
        this.mScrollState = i;
        if (i != 3 && i != 4) {
            this.mScrollHelper.stop();
        }
        dispatchOnScrollStateChanged(i);
    }

    public boolean com_lynx_tasm_behavior_ui_list_container_NestedScrollContainerView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                onPointerUp(motionEvent);
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                            int x = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.mLastMotionX = x;
                            this.mInitialMotionX = x;
                            int y = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.mLastMotionY = y;
                            this.mInitialMotionY = y;
                        }
                    } else {
                        resetTouch();
                        setScrollState(1);
                    }
                } else {
                    int i = this.mActivePointerId;
                    if (i != -1) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(i);
                        if (iFindPointerIndex < 0) {
                            return false;
                        }
                        int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        if (this.mScrollState != 2) {
                            int i2 = x2 - this.mInitialMotionX;
                            int i3 = y2 - this.mInitialMotionY;
                            if (this.mIsVertical && Math.abs(i3) > this.mTouchSlop && (getNestedScrollAxes() & 2) == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!this.mIsVertical && Math.abs(i2) > this.mTouchSlop && (getNestedScrollAxes() & 1) == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z || z2) {
                                this.mLastMotionX = x2;
                                this.mLastMotionY = y2;
                                setScrollState(2);
                            }
                        }
                    }
                }
            } else {
                this.mVelocityTracker.clear();
                stopNestedScroll(0);
            }
        } else {
            this.mActivePointerId = motionEvent.getPointerId(0);
            int x3 = (int) (motionEvent.getX() + 0.5f);
            this.mLastMotionX = x3;
            this.mInitialMotionX = x3;
            int y3 = (int) (motionEvent.getY() + 0.5f);
            this.mLastMotionY = y3;
            this.mInitialMotionY = y3;
            int i4 = this.mScrollState;
            if (i4 == 3 || i4 == 4) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(2);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            startNestedScroll(getNestedScrollAxis(), 0);
        }
        if (this.mScrollState == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean com_lynx_tasm_behavior_ui_list_container_NestedScrollContainerView__onTouchEvent$___twin___(android.view.MotionEvent r16) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.container.NestedScrollContainerView.com_lynx_tasm_behavior_ui_list_container_NestedScrollContainerView__onTouchEvent$___twin___(android.view.MotionEvent):boolean");
    }

    public NestedScrollContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.mChildHelper.dispatchNestedPreFling(f, f2);
    }

    public void smoothScrollTo(int i, int i2) {
        this.mScrollHelper.smoothScrollTo(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int i, int i2) {
        return this.mChildHelper.startNestedScroll(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View view, int i) {
        this.mParentHelper.onStopNestedScroll(view, i);
        stopNestedScroll(i);
    }

    public static boolean com_lynx_tasm_behavior_ui_list_container_NestedScrollContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(NestedScrollContainerView nestedScrollContainerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nestedScrollContainerView.com_lynx_tasm_behavior_ui_list_container_NestedScrollContainerView__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, nestedScrollContainerView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_lynx_tasm_behavior_ui_list_container_NestedScrollContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NestedScrollContainerView nestedScrollContainerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nestedScrollContainerView.com_lynx_tasm_behavior_ui_list_container_NestedScrollContainerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nestedScrollContainerView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private boolean flingWithNestedDispatch(int i, int i2) {
        if (this.mIsVertical || Math.abs(i) < this.mMinFlingVelocity) {
            i = 0;
        }
        if (!this.mIsVertical || Math.abs(i2) < this.mMinFlingVelocity) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        float f = i;
        float f2 = i2;
        if (dispatchNestedPreFling(f, f2)) {
            return false;
        }
        dispatchNestedFling(f, f2, true);
        startNestedScroll(getNestedScrollAxis(), 1);
        int i3 = this.mMaxFlingVelocity;
        int iMax = Math.max(-i3, Math.min(i, i3));
        int i4 = this.mMaxFlingVelocity;
        this.mScrollHelper.fling(iMax, Math.max(-i4, Math.min(i2, i4)));
        return true;
    }

    public static abstract class CustomScrollHook {
        public void onSmoothScrollEnd() {
        }

        public void onSmoothScrollStart(int i, int i2, int i3, int i4) {
        }

        public void onSmoothScroll(int i, int i2, int[] iArr) {
            iArr[0] = i;
            iArr[1] = i2;
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.mChildHelper.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    public NestedScrollContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsVertical = true;
        this.mScrollState = 1;
        this.mActivePointerId = -1;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mNestedOffsets = new int[2];
        this.mScrollStepConsumed = new int[2];
        this.mTargetScrollOffset = new int[2];
        this.mMaxFlingDistanceRatio = -1.0f;
        this.mParentHelper = new NestedScrollingParentHelper(this);
        this.mChildHelper = new NestedScrollingChildHelper(this);
        this.mScrollHelper = new ScrollHelper();
        setNestedScrollingEnabled(true);
        initScrollView();
    }

    public void scrollStep(int i, int i2, int[] iArr) {
        int i3;
        int scrollX = getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        int scrollRange = getScrollRange();
        if (this.mIsVertical) {
            i3 = 0;
        } else {
            i3 = scrollRange;
        }
        int iClampScrollDelta = clampScrollDelta(i, scrollX, i3);
        if (!this.mIsVertical) {
            scrollRange = 0;
        }
        int iClampScrollDelta2 = clampScrollDelta(i2, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, scrollRange);
        if (Math.abs(iClampScrollDelta) > 0 || Math.abs(iClampScrollDelta2) > 0) {
            super.scrollTo(scrollX + iClampScrollDelta, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + iClampScrollDelta2);
        }
        if (iArr != null) {
            iArr[0] = iClampScrollDelta;
            iArr[1] = iClampScrollDelta2;
        }
    }

    private boolean scrollByInternal(int i, int i2, MotionEvent motionEvent) {
        int[] iArr = this.mScrollStepConsumed;
        iArr[0] = 0;
        iArr[1] = 0;
        scrollStep(i, i2, iArr);
        int[] iArr2 = this.mScrollStepConsumed;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        if (dispatchNestedScroll(i3, i4, i - i3, i2 - i4, this.mScrollOffset, 0)) {
            int i5 = this.mLastMotionX;
            int[] iArr3 = this.mScrollOffset;
            int i6 = iArr3[0];
            this.mLastMotionX = i5 - i6;
            int i7 = this.mLastMotionY;
            int i8 = iArr3[1];
            this.mLastMotionY = i7 - i8;
            if (motionEvent != null) {
                motionEvent.offsetLocation(i6, i8);
            }
            int[] iArr4 = this.mNestedOffsets;
            int i9 = iArr4[0];
            int[] iArr5 = this.mScrollOffset;
            iArr4[0] = i9 + iArr5[0];
            iArr4[1] = iArr4[1] + iArr5[1];
        }
        int[] iArr6 = this.mScrollStepConsumed;
        if (iArr6[0] == 0 && iArr6[1] == 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!z) {
            return flingWithNestedDispatch((int) f, (int) f2);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        onNestedPreScroll(view, i, i2, iArr, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.mParentHelper.onNestedScrollAccepted(view, view2, i, i2);
        if (this.mIsVertical) {
            startNestedScroll(2, i2);
        } else {
            startNestedScroll(1, i2);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        if (this.mIsVertical) {
            if ((i & 2) == 0) {
                return false;
            }
            return true;
        }
        if ((i & 1) == 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return dispatchNestedScroll(i, i2, i3, i4, iArr, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        dispatchNestedPreScroll(i, i2, iArr, null, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        onNestedScroll(view, i, i2, i3, i4, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        boolean zDispatchNestedPreScroll = this.mChildHelper.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
        onGestureRecognizedDuringNestedScroll(zDispatchNestedPreScroll);
        return zDispatchNestedPreScroll;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.mChildHelper.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        if (this.mIsVertical) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            scrollBy(0, i4);
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            dispatchNestedScroll(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, 0, i4 - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, null, i5);
            return;
        }
        int scrollX = getScrollX();
        scrollBy(i3, 0);
        int scrollX2 = getScrollX() - scrollX;
        dispatchNestedScroll(scrollX2, 0, i3 - scrollX2, 0, null, i5);
    }
}
