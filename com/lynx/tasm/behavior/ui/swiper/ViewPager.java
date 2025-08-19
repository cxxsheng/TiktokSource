package com.lynx.tasm.behavior.ui.swiper;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes46.dex */
public class ViewPager extends ViewGroup {
    public boolean isRTL;
    public int mActivePointerId;
    public Adapter mAdapter;
    public int mAnimDuration;
    public float mBounceBeginThreshold;
    public int mBounceDuration;
    public float mBounceEndThreshold;
    public int mCloseEnough;
    public int mCurrentIndex;
    public final GestureDetector mDetector;
    public int mDragDistance;
    public boolean mEnableBounce;
    public boolean mEnableNestedChild;
    public boolean mEnableViceLoop;
    public int mExpectChildSize;
    public int mExpectOffset;
    public int mExpectSize;
    public int mFinalPosition;
    public boolean mFling;
    public boolean mForceCanScroll;
    public boolean mHLayoutUpdated;
    public boolean mHandleGesture;
    public boolean mIgnoreLayoutUpdate;
    public float mInitialMotionX;
    public float mInitialMotionY;
    public boolean mIsBeingDragged;
    public boolean mIsInit;
    public boolean mIsUnableToDrag;
    public boolean mKeepItemView;
    public float mLastX;
    public float mLastY;
    public boolean mLoop;
    public boolean mLoopChanged;
    public int mMaxScrollBoundary;
    public final int mMaxVelocityX;
    public final int mMaxVelocityY;
    public int mMinScrollBoundary;
    public int mOffset;
    public int mOldCurrentIndex;
    public int mOrientation;
    public int mPageMargin;
    public final List<OnPageScrollListener> mPageScrollListeners;
    public int mPageSize;
    public int mPendingCurrentIndex;
    public boolean mPendingSmoothScroll;
    public boolean mPropsUpdated;
    public boolean mReadyToScroll;
    public boolean mScrollInToBeginBounce;
    public boolean mScrollInToEndBounce;
    public int mScrollState;
    public final Scroller mScroller;
    public int mTotalCount;
    public final float mTouchSlop;
    public boolean mTouchable;
    public PageTransformer mTransformer;
    public boolean mTriggerBounceEvent;
    public boolean mTriggerEvent;
    public boolean mVLayoutUpdated;

    public interface Adapter {
        View get(ViewGroup viewGroup, int i);

        int getCount();

        void recycle(ViewGroup viewGroup, int i, View view);
    }

    public interface OnPageScrollListener {
        void onPageChange(int i, int i2, boolean z);

        void onPageScrollEnd(int i);

        void onPageScrollStart(int i, boolean z);

        void onPageScrollStateChanged(int i, int i2);

        void onPageScrolling(int i, boolean z, float f, float f2);

        void onScrollToBounce(boolean z, boolean z2);
    }

    public interface PageTransformer {
        void reset(View view);

        void transformPage(ViewPager viewPager, View view, boolean z, int i);
    }

    private String getStateName(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "" : "STATE_SETTLING" : "STATE_DRAGGING" : "STATE_IDLE";
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_swiper_ViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_swiper_ViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public Adapter getAdapter() {
        return this.mAdapter;
    }

    public int getCurrentIndex() {
        return this.mCurrentIndex;
    }

    public int getOffset() {
        return this.mOffset;
    }

    public int getTotalCount() {
        return this.mTotalCount;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int position;

        public LayoutParams() {
            super(-1, -1);
        }
    }

    public boolean isVertical() {
        if (this.mOrientation == 1) {
            return true;
        }
        return false;
    }

    private int getContentHeight() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int getContentSize() {
        if (isVertical()) {
            return getContentHeight();
        }
        return getContentWidth();
    }

    private int getContentWidth() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int getScrollDistance() {
        if (isVertical()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        }
        return getScrollX();
    }

    private boolean isRTL() {
        if (this.isRTL && this.mOrientation == 0) {
            return true;
        }
        return false;
    }

    public int getChildExpectSize() {
        int i = this.mPageSize;
        if (i > 0) {
            return i;
        }
        return getContentSize();
    }

    private List<View> getAllChildren() {
        int childCount = getChildCount();
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < childCount; i++) {
            linkedList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i));
        }
        return linkedList;
    }

    private int getPageGap() {
        int width;
        int i;
        if (isVertical()) {
            width = getHeight() - getPaddingBottom();
            i = this.mPageMargin;
        } else {
            width = getWidth() - getPaddingRight();
            i = this.mPageMargin;
        }
        return width - i;
    }

    private void reMeasureChildren() {
        for (int childCount = getChildCount() - 1; childCount > -1; childCount--) {
            measureChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        setScrollState(0);
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    private View getCurrentView() {
        int pile = getPile() + (getChildExpectSize() / 2);
        int scrollDistance = getScrollDistance();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            int begin = getBegin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) - scrollDistance;
            int end = getEnd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) - scrollDistance;
            int i2 = this.mDragDistance;
            if (i2 > 0) {
                end += this.mPageMargin;
            } else if (i2 < 0) {
                begin -= this.mPageMargin;
            }
            if (begin <= pile && end >= pile) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
    }

    private int getPile() {
        if (isVertical()) {
            return getPaddingTop() + getOffset();
        }
        if (isRTL()) {
            return ((getPaddingLeft() + getOffset()) + getWidth()) - getChildExpectSize();
        }
        return getPaddingLeft() + getOffset();
    }

    private boolean scrollRangeChanged() {
        boolean z;
        int childExpectSize = getChildExpectSize() + this.mPageMargin;
        int i = this.mTotalCount * childExpectSize;
        int paddingLeft = getPaddingLeft() + this.mOffset;
        if ((this.mMinScrollBoundary != Integer.MIN_VALUE || this.mMaxScrollBoundary != Integer.MAX_VALUE) && this.mExpectChildSize == childExpectSize && this.mExpectSize == i && this.mExpectOffset == paddingLeft) {
            z = false;
        } else {
            z = true;
        }
        this.mExpectChildSize = childExpectSize;
        this.mExpectSize = i;
        this.mExpectOffset = paddingLeft;
        return z;
    }

    private void transformIfNeeded() {
        if (this.mTransformer != null) {
            for (int childCount = getChildCount() - 1; childCount > -1; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount);
                if (!isBounceBeginView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) && !isBounceEndView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                    transformChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        }
    }

    private void triggerPageChangeEvent() {
        if (this.mOldCurrentIndex != this.mCurrentIndex) {
            Iterator<OnPageScrollListener> it = this.mPageScrollListeners.iterator();
            while (it.hasNext()) {
                it.next().onPageChange(this.mOldCurrentIndex, this.mCurrentIndex, this.mIsInit);
            }
        }
    }

    private void triggerScrollEndEvent() {
        if (!this.mIsInit && this.mTriggerEvent) {
            Iterator<OnPageScrollListener> it = this.mPageScrollListeners.iterator();
            while (it.hasNext()) {
                it.next().onPageScrollEnd(this.mCurrentIndex);
            }
            this.mTriggerEvent = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void triggerTransitionEvent() {
        /*
            r6 = this;
            boolean r0 = r6.mIsInit
            if (r0 != 0) goto L35
            boolean r0 = r6.mTriggerEvent
            if (r0 == 0) goto L35
            boolean r0 = r6.mTouchable
            if (r0 == 0) goto L33
            int r0 = r6.mScrollState
            r5 = 1
            if (r0 != r5) goto L33
        L11:
            java.util.List<com.lynx.tasm.behavior.ui.swiper.ViewPager$OnPageScrollListener> r0 = r6.mPageScrollListeners
            java.util.Iterator r4 = r0.iterator()
        L17:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r3 = r4.next()
            com.lynx.tasm.behavior.ui.swiper.ViewPager$OnPageScrollListener r3 = (com.lynx.tasm.behavior.ui.swiper.ViewPager.OnPageScrollListener) r3
            int r2 = r6.mCurrentIndex
            int r0 = r6.getScrollX()
            float r1 = (float) r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r6)
            float r0 = (float) r0
            r3.onPageScrolling(r2, r5, r1, r0)
            goto L17
        L33:
            r5 = 0
            goto L11
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.swiper.ViewPager.triggerTransitionEvent():void");
    }

    public void computeScrollPosition() {
        boolean z;
        if (this.mAdapter != null && this.mTotalCount > 0) {
            boolean z2 = false;
            if (!this.mHLayoutUpdated && !this.mVLayoutUpdated && !this.mPropsUpdated) {
                z = false;
            } else {
                z = true;
            }
            if (this.mIgnoreLayoutUpdate && !z) {
                return;
            }
            setOffset(this.mOffset, z);
            int i = this.mPendingCurrentIndex;
            if (i != -1 && i != this.mCurrentIndex) {
                z2 = this.mPendingSmoothScroll;
            } else {
                i = this.mCurrentIndex;
                if (i == -1) {
                    return;
                }
            }
            if (i >= 0 && i < this.mTotalCount) {
                setCurrentIndex(i, z2, 1);
            }
        }
    }

    public boolean enableBounceBegin() {
        if (this.mEnableBounce && !this.mLoop && !this.mIsInit) {
            float f = this.mBounceBeginThreshold;
            if (f > 0.0f && f < 1.0f && this.mAdapter != null) {
                if (this.mBounceEndThreshold < 0.0f) {
                    if (this.mTotalCount < 2) {
                        return false;
                    }
                } else if (this.mTotalCount < 3) {
                    return false;
                }
                if (!this.mPropsUpdated && !this.mHLayoutUpdated && !this.mVLayoutUpdated) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public boolean enableBounceEnd() {
        if (this.mEnableBounce && !this.mLoop && !this.mIsInit) {
            float f = this.mBounceEndThreshold;
            if (f > 0.0f && f < 1.0f && this.mAdapter != null) {
                if (this.mBounceBeginThreshold < 0.0f) {
                    if (this.mTotalCount < 2) {
                        return false;
                    }
                } else if (this.mTotalCount < 3) {
                    return false;
                }
                if (!this.mPropsUpdated && !this.mHLayoutUpdated && !this.mVLayoutUpdated) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public void scrollToFinalPositionDirectly() {
        if (this.mFinalPosition != Integer.MIN_VALUE) {
            if (isVertical()) {
                scrollTo(this.mScroller.getCurrX(), this.mFinalPosition);
            } else {
                scrollTo(this.mFinalPosition, this.mScroller.getCurrY());
            }
        }
        this.mFinalPosition = Integer.MIN_VALUE;
    }

    public void triggerScrollStartEvent() {
        boolean z;
        if (!this.mIsInit && !this.mTriggerEvent) {
            if (this.mTouchable && this.mScrollState == 1) {
                z = true;
            } else {
                z = false;
            }
            Iterator<OnPageScrollListener> it = this.mPageScrollListeners.iterator();
            while (it.hasNext()) {
                it.next().onPageScrollStart(this.mCurrentIndex, z);
            }
            this.mTriggerEvent = true;
        }
    }

    private void resetScrollRange() {
        int paddingLeft;
        if (scrollRangeChanged()) {
            if (isRTL()) {
                int paddingRight = getPaddingRight() - this.mOffset;
                this.mMinScrollBoundary = ((-(this.mTotalCount - 1)) * (getChildExpectSize() + this.mPageMargin)) + paddingRight;
                this.mMaxScrollBoundary = paddingRight;
            } else {
                if (isVertical()) {
                    paddingLeft = getPaddingTop();
                } else {
                    paddingLeft = getPaddingLeft();
                }
                int i = paddingLeft + this.mOffset;
                this.mMinScrollBoundary = -i;
                this.mMaxScrollBoundary = ((this.mTotalCount - 1) * (getChildExpectSize() + this.mPageMargin)) - i;
            }
        }
    }

    private void scrollToFinalPosition() {
        if (getChildCount() < 1) {
            return;
        }
        View currentView = getCurrentView();
        int scrollDistance = getScrollDistance();
        int begin = getBegin(currentView) - scrollDistance;
        int end = getEnd(currentView) - scrollDistance;
        if (isBounceBeginView(currentView)) {
            int pile = getPile();
            if (isVertical()) {
                this.mScroller.startScroll(0, scrollDistance, 0, (end + this.mPageMargin) - pile, this.mBounceDuration);
            } else if (this.isRTL) {
                this.mScroller.startScroll(scrollDistance, 0, (begin - this.mPageMargin) - (getPile() + getChildExpectSize()), 0, this.mBounceDuration);
            } else {
                this.mScroller.startScroll(scrollDistance, 0, (end + this.mPageMargin) - pile, 0, this.mBounceDuration);
            }
        } else if (isBounceEndView(currentView)) {
            int pile2 = getPile() + getChildExpectSize();
            if (isVertical()) {
                this.mScroller.startScroll(0, scrollDistance, 0, (begin - this.mPageMargin) - pile2, this.mBounceDuration);
            } else if (this.isRTL) {
                this.mScroller.startScroll(scrollDistance, 0, (end + this.mPageMargin) - getPile(), 0, this.mBounceDuration);
            } else {
                this.mScroller.startScroll(scrollDistance, 0, (begin - this.mPageMargin) - pile2, 0, this.mBounceDuration);
            }
        } else {
            int pile3 = getPile() + (getChildExpectSize() / 2);
            int i = (begin + end) / 2;
            if (isVertical()) {
                this.mScroller.startScroll(0, scrollDistance, 0, i - pile3, this.mAnimDuration);
            } else {
                this.mScroller.startScroll(scrollDistance, 0, i - pile3, 0, this.mAnimDuration);
            }
        }
        setScrollState(2);
        invalidate();
    }

    private void updateScrollRange() {
        int paddingLeft;
        int childExpectSize = getChildExpectSize() + this.mPageMargin;
        int i = this.mTotalCount * childExpectSize;
        if (this.mLoop && i > 0 && childExpectSize > 0) {
            int scrollDistance = getScrollDistance();
            if (isRTL()) {
                int paddingRight = getPaddingRight() - this.mOffset;
                int i2 = scrollDistance - (childExpectSize / 2);
                if (i2 >= 0) {
                    int i3 = i2 / i;
                    this.mMinScrollBoundary = (i3 * i) + childExpectSize + paddingRight;
                    this.mMaxScrollBoundary = ((i3 + 1) * i) + paddingRight;
                    return;
                } else {
                    this.mMinScrollBoundary = ((-((Math.abs(i2) / i) + 1)) * i) + childExpectSize + paddingRight;
                    this.mMaxScrollBoundary = ((-(Math.abs(i2) / i)) * i) + paddingRight;
                    return;
                }
            }
            if (isVertical()) {
                paddingLeft = getPaddingTop();
            } else {
                paddingLeft = getPaddingLeft();
            }
            int i4 = paddingLeft + this.mOffset;
            int i5 = scrollDistance + (childExpectSize / 2);
            if (i5 >= 0) {
                int i6 = i5 / i;
                this.mMinScrollBoundary = (i6 * i) - i4;
                this.mMaxScrollBoundary = (((i6 + 1) * i) - childExpectSize) - i4;
            } else {
                this.mMinScrollBoundary = ((-((Math.abs(i5) / i) + 1)) * i) - i4;
                this.mMaxScrollBoundary = (((-(Math.abs(i5) / i)) * i) - childExpectSize) - i4;
            }
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        int finalX;
        if (this.mScroller.computeScrollOffset()) {
            if (isVertical()) {
                finalX = this.mScroller.getFinalY();
            } else {
                finalX = this.mScroller.getFinalX();
            }
            this.mFinalPosition = finalX;
            int scrollX = getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            if (isVertical() && iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != currY) {
                scrollTo(scrollX, currY);
            } else if (!isVertical() && scrollX != currX) {
                scrollTo(currX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            }
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        if (getChildCount() <= 0 || this.mScrollState == 1) {
            return;
        }
        this.mCurrentIndex = ((LayoutParams) getCurrentView().getLayoutParams()).position;
        triggerPageChangeEvent();
        if (this.mEnableViceLoop && this.mLoopChanged) {
            this.mLoop = false;
            this.mLoopChanged = false;
            requestLayout();
        }
        triggerScrollEndEvent();
        if (this.mOldCurrentIndex == -1 && this.mCurrentIndex != -1) {
            this.mIsInit = false;
        }
        this.mOldCurrentIndex = this.mCurrentIndex;
        setScrollState(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    private void relayoutChildren() {
        int childExpectSize;
        int i;
        int i2;
        int width;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (this.mTotalCount < 1 || (childExpectSize = getChildExpectSize()) <= 0) {
            return;
        }
        int scrollDistance = getScrollDistance();
        int i9 = this.mPageMargin + childExpectSize;
        if (i9 <= 0) {
            return;
        }
        int i10 = scrollDistance / i9;
        int i11 = scrollDistance % i9;
        if (isRTL()) {
            if (this.mLoop) {
                if (scrollDistance > 0) {
                    if (i11 != 0) {
                        i10++;
                    } else {
                        i10 %= this.mTotalCount;
                    }
                    int width2 = (getWidth() + scrollDistance) - i11;
                    if (i11 == 0) {
                        i8 = 0;
                    } else {
                        i8 = this.mPageMargin + childExpectSize;
                    }
                    width = width2 + i8;
                } else {
                    width = (getWidth() + scrollDistance) - i11;
                }
                int i12 = this.mTotalCount;
                i = (i12 - i10) % i12;
                if (i < 0) {
                    i += i12;
                }
            } else {
                int paddingRight = getPaddingRight() - this.mOffset;
                i = 0;
                while (true) {
                    if (i < this.mTotalCount - 1) {
                        int i13 = i + 1;
                        if (scrollDistance < ((this.mMaxScrollBoundary - paddingRight) + getWidth()) - (i13 * i9)) {
                            break;
                        } else {
                            i = i13;
                        }
                    } else {
                        i = 0;
                        break;
                    }
                }
                width = ((this.mMaxScrollBoundary - paddingRight) + getWidth()) - (i9 * i);
            }
            i2 = 0;
        } else {
            if (this.mLoop) {
                if (scrollDistance < 0) {
                    if (i11 != 0) {
                        i10--;
                    }
                    int i14 = this.mTotalCount;
                    i = ((i10 % i14) + i14) % i14;
                    if (i11 == 0) {
                        i3 = -this.mPageMargin;
                    } else {
                        i3 = childExpectSize;
                    }
                    i2 = ((scrollDistance - i3) - i11) - this.mPageMargin;
                } else {
                    i = i10 % this.mTotalCount;
                    i2 = scrollDistance - i11;
                }
            } else {
                int paddingLeft = getPaddingLeft() + this.mOffset;
                i = 0;
                while (true) {
                    if (i < this.mTotalCount) {
                        int i15 = i + 1;
                        if (scrollDistance < this.mMinScrollBoundary + paddingLeft + (i15 * i9)) {
                            break;
                        } else {
                            i = i15;
                        }
                    } else {
                        i = 0;
                        break;
                    }
                }
                i2 = this.mMinScrollBoundary + paddingLeft + (i9 * i);
            }
            width = 0;
        }
        int iMax = Math.max(0, getPageGap()) + scrollDistance;
        ?? arrayList = new ArrayList();
        if (!this.mKeepItemView) {
            arrayList = getAllChildren();
            while (true) {
                View childByPosition = getChildByPosition(i);
                arrayList.remove(childByPosition);
                if (isRTL()) {
                    i2 = width - childExpectSize;
                } else {
                    width = i2 + childExpectSize;
                }
                relayoutChild(childByPosition, i, i2, width);
                transformIfNeeded();
                if (isRTL()) {
                    if (i2 <= scrollDistance) {
                        break;
                    }
                    width = i2 - this.mPageMargin;
                    i6 = i + 1;
                    i7 = this.mTotalCount;
                    if (i6 < i7 && !this.mLoop) {
                        break;
                    } else {
                        i = i6 % i7;
                    }
                } else {
                    if (width >= iMax) {
                        break;
                    }
                    i2 = this.mPageMargin + width;
                    i6 = i + 1;
                    i7 = this.mTotalCount;
                    if (i6 < i7) {
                    }
                    i = i6 % i7;
                }
            }
        } else {
            if (!this.mLoop) {
                int i16 = i2;
                int i17 = width;
                for (int i18 = i - 1; i18 >= 0; i18--) {
                    View childByPosition2 = getChildByPosition(i18);
                    if (isRTL()) {
                        i5 = i17 + this.mPageMargin;
                        i4 = i5 + childExpectSize;
                    } else {
                        i4 = i16 - this.mPageMargin;
                        i5 = i4 - childExpectSize;
                    }
                    i16 = i5;
                    i17 = i4;
                    if ((isRTL() && i16 - this.mPageMargin >= iMax) || (!isRTL() && this.mPageMargin + i17 <= scrollDistance)) {
                        arrayList.add(childByPosition2);
                    }
                    relayoutChild(childByPosition2, i18, i16, i17);
                }
                while (i < this.mTotalCount) {
                    View childByPosition3 = getChildByPosition(i);
                    if (isRTL()) {
                        i2 = width - childExpectSize;
                    } else {
                        width = i2 + childExpectSize;
                    }
                    if ((isRTL() && width <= scrollDistance) || (!isRTL() && i2 >= iMax)) {
                        arrayList.add(childByPosition3);
                    }
                    relayoutChild(childByPosition3, i, i2, width);
                    if (isRTL()) {
                        width = i2 - this.mPageMargin;
                    } else {
                        i2 = this.mPageMargin + width;
                    }
                    i++;
                }
            } else {
                int i19 = i;
                do {
                    View childByPosition4 = getChildByPosition(i19);
                    if (isRTL()) {
                        i2 = width - childExpectSize;
                    } else {
                        width = i2 + childExpectSize;
                    }
                    if ((isRTL() && width <= scrollDistance) || (!isRTL() && i2 >= iMax)) {
                        arrayList.add(childByPosition4);
                    }
                    relayoutChild(childByPosition4, i19, i2, width);
                    if (isRTL()) {
                        width = i2 - this.mPageMargin;
                    } else {
                        i2 = this.mPageMargin + width;
                    }
                    i19 = (i19 + 1) % this.mTotalCount;
                } while (i19 != i);
            }
            transformIfNeeded();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            recycleView((View) it.next(), this.mKeepItemView);
        }
    }

    public void setAnimDuration(int i) {
        this.mAnimDuration = i;
    }

    public void setBounceDuration(int i) {
        this.mBounceDuration = i;
    }

    public void setEnableBounce(boolean z) {
        this.mEnableBounce = z;
    }

    public void setEnableNestedChild(boolean z) {
        this.mEnableNestedChild = z;
    }

    public void setEnableViceLoop(boolean z) {
        this.mEnableViceLoop = z;
    }

    public void setForceCanScroll(boolean z) {
        this.mForceCanScroll = z;
    }

    public void setHandleGesture(boolean z) {
        this.mHandleGesture = z;
    }

    public void setIgnoreLayoutUpdate(boolean z) {
        this.mIgnoreLayoutUpdate = z;
    }

    public void setIsRTL(boolean z) {
        this.isRTL = z;
    }

    public void setKeepItemView(boolean z) {
        this.mKeepItemView = z;
    }

    public void setOrientation(int i) {
        this.mOrientation = i;
    }

    public void setPageSize(int i) {
        this.mPageSize = i;
    }

    public void setTouchable(boolean z) {
        this.mTouchable = z;
    }

    public ViewPager(Context context) {
        this(context, null);
    }

    public void addPageScrollListener(OnPageScrollListener onPageScrollListener) {
        this.mPageScrollListeners.add(onPageScrollListener);
    }

    public void removePageScrollListener(OnPageScrollListener onPageScrollListener) {
        this.mPageScrollListeners.remove(onPageScrollListener);
    }

    public void setHLayoutUpdated(boolean z) {
        if (this.mHLayoutUpdated) {
            return;
        }
        this.mHLayoutUpdated = z;
    }

    public void setPageMargin(int i) {
        if (i < 0) {
            i = 0;
        }
        this.mPageMargin = i;
    }

    public void setPropsUpdated(boolean z) {
        if (this.mPropsUpdated) {
            return;
        }
        this.mPropsUpdated = z;
    }

    public void setVLayoutUpdated(boolean z) {
        if (this.mVLayoutUpdated) {
            return;
        }
        this.mVLayoutUpdated = z;
    }

    private int getBegin(View view) {
        if (isVertical()) {
            return view.getTop();
        }
        return view.getLeft();
    }

    private int getEnd(View view) {
        if (isVertical()) {
            return view.getBottom();
        }
        return view.getRight();
    }

    public void requestParentDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean isBounceBeginView(View view) {
        if (enableBounceBegin() && ((LayoutParams) view.getLayoutParams()).position == 0) {
            return true;
        }
        return false;
    }

    private boolean isBounceEndView(View view) {
        if (enableBounceEnd() && ((LayoutParams) view.getLayoutParams()).position == this.mTotalCount - 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if ((!this.mTouchable || !canScrollHorizontallyInternal(i)) && !this.mForceCanScroll) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if ((!this.mTouchable || !canScrollVerticallyInternal(i)) && !this.mForceCanScroll) {
            return false;
        }
        return true;
    }

    public void setBounceBeginThreshold(float f) {
        if (f > 0.0f && f < 1.0f) {
            this.mBounceBeginThreshold = 1.0f - f;
        } else {
            this.mBounceBeginThreshold = -1.0f;
        }
    }

    public void setBounceEndThreshold(float f) {
        if (f > 0.0f && f < 1.0f) {
            this.mBounceEndThreshold = 1.0f - f;
        } else {
            this.mBounceEndThreshold = -1.0f;
        }
    }

    public void setLoop(boolean z) {
        this.mLoop = z;
        if (this.mEnableViceLoop && this.mAdapter != null && this.mTotalCount > 1 && this.mCurrentIndex != -1) {
            requestLayout();
        }
    }

    public void setScrollState(int i) {
        if (this.mScrollState == i) {
            return;
        }
        Iterator<OnPageScrollListener> it = this.mPageScrollListeners.iterator();
        while (it.hasNext()) {
            it.next().onPageScrollStateChanged(this.mScrollState, i);
        }
        this.mScrollState = i;
    }

    public void setTransformer(PageTransformer pageTransformer) {
        if (this.mTransformer != null) {
            for (int childCount = getChildCount() - 1; childCount > -1; childCount--) {
                this.mTransformer.reset(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount));
            }
        }
        this.mTransformer = pageTransformer;
        transformIfNeeded();
    }

    private View getChildByPosition(int i) {
        for (int childCount = getChildCount() - 1; childCount > -1; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount);
            if (((LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).position == i) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        View view = this.mAdapter.get(this, i);
        LayoutParams layoutParams = new LayoutParams();
        layoutParams.position = i;
        addViewInLayout(view, 0, layoutParams, true);
        measureChild(view);
        return view;
    }

    private int getChildHeightMeasureSpec(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = layoutParams.height;
        if (i >= 0) {
            return View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        }
        int iMax = Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom());
        int i2 = layoutParams.height;
        if (i2 == -1) {
            return View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        }
        if (i2 == -2) {
            return View.MeasureSpec.makeMeasureSpec(iMax, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(0, 1073741824);
    }

    private int getChildWidthMeasureSpec(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = layoutParams.width;
        if (i >= 0) {
            return View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        }
        int iMax = Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight());
        int i2 = layoutParams.width;
        if (i2 == -1) {
            return View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        }
        if (i2 == -2) {
            return View.MeasureSpec.makeMeasureSpec(iMax, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(0, 1073741824);
    }

    private void measureChild(View view) {
        int iMakeMeasureSpec;
        int childHeightMeasureSpec;
        if (isVertical()) {
            iMakeMeasureSpec = getChildWidthMeasureSpec(view);
            childHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(getChildExpectSize(), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getChildExpectSize(), 1073741824);
            childHeightMeasureSpec = getChildHeightMeasureSpec(view);
        }
        view.measure(iMakeMeasureSpec, childHeightMeasureSpec);
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.mLastX = motionEvent.getX(i);
            this.mLastY = motionEvent.getY(i);
            this.mActivePointerId = motionEvent.getPointerId(i);
        }
    }

    public boolean canScrollHorizontallyInternal(int i) {
        int i2;
        int i3;
        if (isVertical() || this.mAdapter == null || (i2 = this.mTotalCount) <= 1 || (i3 = this.mCurrentIndex) == -1) {
            return false;
        }
        if (!this.mLoop) {
            if (i > 0) {
                if (this.isRTL) {
                    if (i3 <= 0) {
                        return false;
                    }
                } else if (i3 >= i2 - 1) {
                    return false;
                }
            } else {
                if (i >= 0) {
                    return false;
                }
                if (this.isRTL) {
                    if (i3 >= i2 - 1) {
                        return false;
                    }
                } else if (i3 <= 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean canScrollVerticallyInternal(int i) {
        int i2;
        int i3;
        if (isVertical() && this.mAdapter != null && (i2 = this.mTotalCount) > 1 && (i3 = this.mCurrentIndex) != -1) {
            if (!this.mLoop) {
                if (i > 0) {
                    if (i3 < i2 - 1) {
                        return true;
                    }
                } else if (i < 0 && i3 > 0) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public void setAdapter(Adapter adapter) {
        if (this.mAdapter != null) {
            for (int childCount = getChildCount() - 1; childCount > -1; childCount--) {
                recycleView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount), false);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        this.mAdapter = adapter;
        if (adapter == null) {
            return;
        }
        this.mTotalCount = adapter.getCount();
    }

    private void transformChild(View view) {
        int left;
        int paddingLeft;
        if (view != null) {
            if (isRTL()) {
                left = (view.getLeft() - getScrollX()) + getOffset();
                paddingLeft = getPaddingLeft();
            } else if (isVertical()) {
                left = (view.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) - getOffset();
                paddingLeft = getPaddingTop();
            } else {
                left = (view.getLeft() - getScrollX()) - getOffset();
                paddingLeft = getPaddingLeft();
            }
            this.mTransformer.transformPage(this, view, isVertical(), left - paddingLeft);
        }
    }

    public boolean com_lynx_tasm_behavior_ui_swiper_ViewPager__onTouchEvent$___twin___(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            if (actionMasked != 5) {
                if (actionMasked == 6) {
                    onSecondaryPointerUp(motionEvent);
                }
            } else {
                this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                this.mLastX = motionEvent.getX(actionIndex);
                this.mLastY = motionEvent.getY(actionIndex);
            }
        } else {
            this.mActivePointerId = -1;
            if (!this.mFling) {
                scrollToFinalPosition();
            }
        }
        if (this.mTouchable) {
            return this.mDetector.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean com_lynx_tasm_behavior_ui_swiper_ViewPager__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        int finalX;
        int currX;
        float f;
        float f2;
        float f3;
        if (!this.mTouchable) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked != 3 && actionMasked != 1) {
            if (actionMasked != 0) {
                if (this.mIsBeingDragged) {
                    return true;
                }
                if (this.mIsUnableToDrag) {
                    return false;
                }
            }
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked != 5) {
                        if (actionMasked == 6) {
                            onSecondaryPointerUp(motionEvent);
                        }
                    } else {
                        this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                    }
                } else {
                    int i = this.mActivePointerId;
                    if (i != -1) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f4 = x - this.mLastX;
                        float f5 = y - this.mLastY;
                        float f6 = x - this.mInitialMotionX;
                        float f7 = y - this.mInitialMotionY;
                        if (isVertical()) {
                            f = f5;
                        } else {
                            f = f4;
                        }
                        int i2 = (int) f;
                        if (this.mEnableNestedChild && i2 != 0 && canScroll(this, isVertical(), false, i2, (int) x, (int) y)) {
                            this.mLastX = x;
                            this.mLastY = y;
                            this.mIsUnableToDrag = true;
                            return false;
                        }
                        if (isVertical()) {
                            if (Math.abs(f5) > this.mTouchSlop && Math.abs(f5) > Math.abs(f6) * 0.5f) {
                                requestParentDisallowInterceptTouchEvent(true);
                                setScrollState(1);
                                this.mIsBeingDragged = true;
                                this.mReadyToScroll = true;
                                if (f5 > 0.0f) {
                                    f3 = this.mInitialMotionY + this.mTouchSlop;
                                } else {
                                    f3 = this.mInitialMotionY - this.mTouchSlop;
                                }
                                this.mLastY = f3;
                                this.mLastX = x;
                            } else if (f6 > this.mTouchSlop) {
                                this.mIsUnableToDrag = true;
                            }
                        } else if (Math.abs(f4) > this.mTouchSlop && Math.abs(f4) > Math.abs(f7) * 0.5f) {
                            requestParentDisallowInterceptTouchEvent(true);
                            setScrollState(1);
                            this.mIsBeingDragged = true;
                            this.mReadyToScroll = true;
                            if (f4 > 0.0f) {
                                f2 = this.mInitialMotionX + this.mTouchSlop;
                            } else {
                                f2 = this.mInitialMotionX - this.mTouchSlop;
                            }
                            this.mLastX = f2;
                            this.mLastY = y;
                        } else if (f7 > this.mTouchSlop) {
                            this.mIsUnableToDrag = true;
                        }
                    }
                }
            } else {
                float x2 = motionEvent.getX();
                this.mInitialMotionX = x2;
                this.mLastX = x2;
                float y2 = motionEvent.getY();
                this.mInitialMotionY = y2;
                this.mLastY = y2;
                this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                this.mIsBeingDragged = false;
                this.mIsUnableToDrag = false;
                this.mReadyToScroll = false;
                this.mFling = false;
                this.mDragDistance = 0;
                this.mScroller.computeScrollOffset();
                if (isVertical()) {
                    finalX = this.mScroller.getFinalY();
                    currX = this.mScroller.getCurrY();
                } else {
                    finalX = this.mScroller.getFinalX();
                    currX = this.mScroller.getCurrX();
                }
                int i3 = finalX - currX;
                if (this.mHandleGesture) {
                    requestParentDisallowInterceptTouchEvent(true);
                }
                if (this.mScrollState == 2 && Math.abs(i3) > this.mCloseEnough) {
                    this.mScroller.abortAnimation();
                    requestParentDisallowInterceptTouchEvent(true);
                    setScrollState(1);
                    this.mIsBeingDragged = true;
                }
            }
            return this.mIsBeingDragged;
        }
        this.mActivePointerId = -1;
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        this.mFling = false;
        this.mReadyToScroll = false;
        this.mDragDistance = 0;
        return false;
    }

    public void setPendingCurrentIndex(int i, boolean z) {
        this.mPendingCurrentIndex = i;
        this.mPendingSmoothScroll = z;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
    }

    private void recycleView(View view, boolean z) {
        PageTransformer pageTransformer = this.mTransformer;
        if (pageTransformer != null) {
            pageTransformer.reset(view);
        }
        if (!z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
            this.mAdapter.recycle(this, ((LayoutParams) view.getLayoutParams()).position, view);
        }
    }

    private void triggerScrollToBounce(boolean z, boolean z2) {
        if (!this.mIsInit && this.mTriggerEvent) {
            Iterator<OnPageScrollListener> it = this.mPageScrollListeners.iterator();
            while (it.hasNext()) {
                it.next().onScrollToBounce(z, z2);
            }
        }
    }

    public void setOffset(int i, boolean z) {
        this.mOffset = i;
        if (z) {
            if (isVertical()) {
                scrollTo(0, -i);
            } else {
                scrollTo(-i, 0);
            }
        }
    }

    public static boolean com_lynx_tasm_behavior_ui_swiper_ViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(ViewPager viewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewPager.com_lynx_tasm_behavior_ui_swiper_ViewPager__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, viewPager);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_lynx_tasm_behavior_ui_swiper_ViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewPager viewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewPager.com_lynx_tasm_behavior_ui_swiper_ViewPager__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewPager);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void flingToPositionInner(int i, boolean z) {
        int i2;
        int i3 = 0;
        if (z) {
            if (isRTL()) {
                if (this.mLoop && i - 1 < 0) {
                    i = this.mTotalCount;
                }
                i2 = i - 1;
            } else {
                if (!this.mLoop || i + 1 < this.mTotalCount) {
                    i3 = i + 1;
                }
                i2 = i3;
            }
            setCurrentIndex(i2, true, !isRTL() ? 1 : 0);
            return;
        }
        if (isRTL()) {
            if (!this.mLoop || i + 1 < this.mTotalCount) {
                i3 = i + 1;
            }
        } else {
            if (this.mLoop && i - 1 < 0) {
                i = this.mTotalCount;
            }
            i3 = i - 1;
        }
        setCurrentIndex(i3, true, isRTL() ? 1 : 0);
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrentIndex = -1;
        this.mOldCurrentIndex = -1;
        this.mPendingCurrentIndex = -1;
        this.mIsInit = true;
        this.mTouchable = true;
        this.mAnimDuration = 300;
        this.mActivePointerId = -1;
        this.mPageSize = -1;
        this.mExpectChildSize = -1;
        this.mExpectSize = -1;
        this.mExpectOffset = -1;
        this.mMinScrollBoundary = Integer.MIN_VALUE;
        this.mMaxScrollBoundary = UserPublishActiveness.INVALID_VALUE;
        this.mHandleGesture = true;
        this.mBounceDuration = 300;
        this.mBounceBeginThreshold = -1.0f;
        this.mBounceEndThreshold = -1.0f;
        this.mFinalPosition = Integer.MIN_VALUE;
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.lynx.tasm.behavior.ui.swiper.ViewPager.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                ViewPager.this.mScroller.abortAnimation();
                ViewPager viewPager = ViewPager.this;
                viewPager.mDragDistance = 0;
                viewPager.mReadyToScroll = true;
                viewPager.mFling = false;
                float x = motionEvent.getX();
                viewPager.mInitialMotionX = x;
                viewPager.mLastX = x;
                ViewPager viewPager2 = ViewPager.this;
                float y = motionEvent.getY();
                viewPager2.mInitialMotionY = y;
                viewPager2.mLastY = y;
                ViewPager.this.mActivePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                return true;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
            
                if (r6 <= r1) goto L14;
             */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public boolean onFling(android.view.MotionEvent r4, android.view.MotionEvent r5, float r6, float r7) {
                /*
                    r3 = this;
                    boolean r2 = super.onFling(r4, r5, r6, r7)
                    com.lynx.tasm.behavior.ui.swiper.ViewPager r0 = com.lynx.tasm.behavior.ui.swiper.ViewPager.this
                    boolean r0 = r0.isVertical()
                    if (r0 == 0) goto L1b
                    com.lynx.tasm.behavior.ui.swiper.ViewPager r0 = com.lynx.tasm.behavior.ui.swiper.ViewPager.this
                    int r1 = r0.mMaxVelocityY
                    int r0 = -r1
                    float r0 = (float) r0
                    int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                    if (r0 < 0) goto L1b
                    float r0 = (float) r1
                    int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                    if (r0 <= 0) goto L32
                L1b:
                    com.lynx.tasm.behavior.ui.swiper.ViewPager r0 = com.lynx.tasm.behavior.ui.swiper.ViewPager.this
                    boolean r0 = r0.isVertical()
                    if (r0 != 0) goto L33
                    com.lynx.tasm.behavior.ui.swiper.ViewPager r0 = com.lynx.tasm.behavior.ui.swiper.ViewPager.this
                    int r1 = r0.mMaxVelocityX
                    int r0 = -r1
                    float r0 = (float) r0
                    int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                    if (r0 < 0) goto L33
                    float r0 = (float) r1
                    int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                    if (r0 > 0) goto L33
                L32:
                    return r2
                L33:
                    com.lynx.tasm.behavior.ui.swiper.ViewPager r1 = com.lynx.tasm.behavior.ui.swiper.ViewPager.this
                    r0 = 1
                    r1.mFling = r0
                    android.widget.Scroller r0 = r1.mScroller
                    r0.abortAnimation()
                    com.lynx.tasm.behavior.ui.swiper.ViewPager r0 = com.lynx.tasm.behavior.ui.swiper.ViewPager.this
                    r0.flingToPosition(r6, r7)
                    boolean r0 = super.onFling(r4, r5, r6, r7)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.swiper.ViewPager.AnonymousClass1.onFling(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                float f3;
                ViewPager viewPager = ViewPager.this;
                if (!viewPager.mIsBeingDragged) {
                    if (motionEvent2.findPointerIndex(viewPager.mActivePointerId) == -1) {
                        return super.onScroll(motionEvent, motionEvent2, f, f2);
                    }
                    float fAbs = Math.abs(f);
                    float fAbs2 = Math.abs(f2);
                    if ((ViewPager.this.isVertical() && fAbs2 > fAbs && ViewPager.this.canScrollVerticallyInternal((int) f2)) || (!ViewPager.this.isVertical() && fAbs > fAbs2 && ViewPager.this.canScrollHorizontallyInternal((int) f))) {
                        ViewPager viewPager2 = ViewPager.this;
                        viewPager2.mIsBeingDragged = true;
                        viewPager2.setScrollState(1);
                        ViewPager.this.requestParentDisallowInterceptTouchEvent(true);
                    } else {
                        ViewPager.this.requestParentDisallowInterceptTouchEvent(false);
                    }
                }
                ViewPager viewPager3 = ViewPager.this;
                if (viewPager3.mIsBeingDragged) {
                    int iFindPointerIndex = motionEvent2.findPointerIndex(viewPager3.mActivePointerId);
                    float x = motionEvent2.getX(iFindPointerIndex);
                    float y = motionEvent2.getY(iFindPointerIndex);
                    ViewPager viewPager4 = ViewPager.this;
                    float f4 = viewPager4.mLastX - x;
                    float f5 = viewPager4.mLastY - y;
                    float f6 = viewPager4.mDragDistance;
                    if (viewPager4.isVertical()) {
                        f3 = f5;
                    } else {
                        f3 = f4;
                    }
                    viewPager4.mDragDistance = (int) (f6 + f3);
                    ViewPager viewPager5 = ViewPager.this;
                    viewPager5.mLastX = x;
                    viewPager5.mLastY = y;
                    if (viewPager5.mReadyToScroll) {
                        viewPager5.triggerScrollStartEvent();
                        ViewPager.this.mReadyToScroll = false;
                    }
                    if (ViewPager.this.isVertical()) {
                        ViewPager.this.scrollBy(0, (int) (f5 + 0.5d));
                    } else {
                        ViewPager.this.scrollBy((int) (f4 + 0.5d), 0);
                    }
                }
                return ViewPager.this.mIsBeingDragged;
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ViewPager_<init>");
        this.mDetector = new GestureDetector(simpleOnGestureListener, transmitHandler);
        float f = getResources().getDisplayMetrics().density;
        this.mScroller = new Scroller(context, new LinearInterpolator());
        int i = (int) (600.0f * f);
        this.mMaxVelocityY = i;
        this.mMaxVelocityX = i;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mCloseEnough = (int) (f * 2.0f);
        this.mPageScrollListeners = new ArrayList();
    }

    public void flingToPosition(float f, float f2) {
        if (getChildCount() < 1) {
            return;
        }
        if (isVertical()) {
            f = f2;
        }
        int pile = getPile();
        int scrollDistance = getScrollDistance();
        int i = ((LayoutParams) getCurrentView().getLayoutParams()).position;
        if (f < 0.0f) {
            int childCount = getChildCount();
            int i2 = UserPublishActiveness.INVALID_VALUE;
            for (int i3 = 0; i3 < childCount; i3++) {
                int begin = getBegin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3)) - scrollDistance;
                if (begin > pile && begin < i2) {
                    i2 = begin;
                }
            }
            if (i2 == Integer.MAX_VALUE) {
                flingToPositionInner(i, true);
                return;
            }
            if (isVertical()) {
                this.mScroller.startScroll(0, scrollDistance, 0, i2 - pile, this.mAnimDuration);
            } else {
                this.mScroller.startScroll(scrollDistance, 0, i2 - pile, 0, this.mAnimDuration);
            }
            setScrollState(2);
        } else {
            int childCount2 = getChildCount();
            int i4 = Integer.MIN_VALUE;
            for (int i5 = 0; i5 < childCount2; i5++) {
                int begin2 = getBegin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5)) - scrollDistance;
                if (begin2 < pile && begin2 > i4) {
                    i4 = begin2;
                }
            }
            if (i4 == Integer.MIN_VALUE) {
                flingToPositionInner(i, false);
                return;
            }
            if (isVertical()) {
                this.mScroller.startScroll(0, scrollDistance, 0, i4 - pile, this.mAnimDuration);
            } else {
                this.mScroller.startScroll(scrollDistance, 0, i4 - pile, 0, this.mAnimDuration);
            }
            setScrollState(2);
        }
        invalidate();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        boolean z;
        boolean z2;
        int childExpectSize;
        int childExpectSize2;
        boolean z3;
        boolean z4;
        resetScrollRange();
        boolean z5 = true;
        if (!this.mLoop) {
            if (isVertical()) {
                if (enableBounceBegin()) {
                    childExpectSize = (int) (this.mMinScrollBoundary + (this.mBounceBeginThreshold * (getChildExpectSize() + this.mPageMargin)));
                } else {
                    childExpectSize = this.mMinScrollBoundary;
                }
                if (enableBounceEnd()) {
                    childExpectSize2 = (int) (this.mMaxScrollBoundary - (this.mBounceEndThreshold * (getChildExpectSize() + this.mPageMargin)));
                } else {
                    childExpectSize2 = this.mMaxScrollBoundary;
                }
                if (enableBounceBegin() && i2 <= childExpectSize) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.mScrollInToBeginBounce = z3;
                if (enableBounceEnd() && i2 >= childExpectSize2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.mScrollInToEndBounce = z4;
                i2 = Math.min(Math.max(i2, childExpectSize), childExpectSize2);
            } else {
                int childExpectSize3 = this.mMinScrollBoundary;
                int childExpectSize4 = this.mMaxScrollBoundary;
                if (enableBounceBegin()) {
                    if (this.isRTL) {
                        childExpectSize4 = (int) (this.mMaxScrollBoundary - (this.mBounceBeginThreshold * (getChildExpectSize() + this.mPageMargin)));
                    } else {
                        childExpectSize3 = (int) (this.mMinScrollBoundary + (this.mBounceBeginThreshold * (getChildExpectSize() + this.mPageMargin)));
                    }
                }
                if (enableBounceEnd()) {
                    if (this.isRTL) {
                        childExpectSize3 = (int) (this.mMinScrollBoundary + (this.mBounceEndThreshold * (getChildExpectSize() + this.mPageMargin)));
                    } else {
                        childExpectSize4 = (int) (this.mMaxScrollBoundary - (this.mBounceEndThreshold * (getChildExpectSize() + this.mPageMargin)));
                    }
                }
                if (enableBounceBegin() && (!this.isRTL ? i <= childExpectSize3 : i >= childExpectSize4)) {
                    z = true;
                } else {
                    z = false;
                }
                this.mScrollInToBeginBounce = z;
                if (enableBounceEnd() && (!this.isRTL ? i >= childExpectSize4 : i <= childExpectSize3)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.mScrollInToEndBounce = z2;
                i = Math.min(Math.max(i, childExpectSize3), childExpectSize4);
            }
        }
        super.scrollTo(i, i2);
        updateScrollRange();
        relayoutChildren();
        triggerTransitionEvent();
        if (!this.mLoop) {
            if (this.mScrollInToBeginBounce || this.mScrollInToEndBounce) {
                scrollToFinalPosition();
                if (!this.mTriggerBounceEvent) {
                    triggerScrollToBounce(this.mScrollInToBeginBounce, this.mScrollInToEndBounce);
                }
            }
            if (!this.mScrollInToBeginBounce && !this.mScrollInToEndBounce) {
                z5 = false;
            }
            this.mTriggerBounceEvent = z5;
            this.mScrollInToBeginBounce = false;
            this.mScrollInToEndBounce = false;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalStateException();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentIndex(int r19, boolean r20, int r21) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.swiper.ViewPager.setCurrentIndex(int, boolean, int):void");
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.mHLayoutUpdated || this.mVLayoutUpdated) {
            computeScrollPosition();
            this.mHLayoutUpdated = false;
            this.mVLayoutUpdated = false;
        }
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        super.setPadding(i, i2, i3, i4);
        if (isVertical()) {
            scrollBy(0, paddingLeft - i);
        } else {
            scrollBy(paddingLeft - i, 0);
        }
    }

    private void relayoutChild(View view, int i, int i2, int i3) {
        int paddingTop;
        int measuredHeight;
        if (isVertical()) {
            int paddingLeft = getPaddingLeft();
            int measuredWidth = view.getMeasuredWidth() + paddingLeft;
            paddingTop = i2;
            i2 = paddingLeft;
            measuredHeight = i3;
            i3 = measuredWidth;
        } else {
            paddingTop = getPaddingTop();
            measuredHeight = view.getMeasuredHeight() + paddingTop;
        }
        view.layout(i2, paddingTop, i3, measuredHeight);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        reMeasureChildren();
        if (!this.mPropsUpdated && !this.mHLayoutUpdated && !this.mVLayoutUpdated) {
            relayoutChildren();
            return;
        }
        computeScrollPosition();
        this.mPropsUpdated = false;
        this.mHLayoutUpdated = false;
        this.mVLayoutUpdated = false;
    }

    public boolean canScroll(View view, boolean z, boolean z2, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int i5 = i2 + scrollX;
                if (i5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i4 = i3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() && canScroll(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, z, true, i, i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                    return true;
                }
            }
        }
        if (z2) {
            if (z) {
                if (view.canScrollVertically(-i)) {
                    return true;
                }
                return false;
            }
            if (view.canScrollHorizontally(-i)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
