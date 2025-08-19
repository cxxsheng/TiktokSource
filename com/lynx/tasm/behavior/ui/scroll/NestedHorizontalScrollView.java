package com.lynx.tasm.behavior.ui.scroll;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import androidx.core.math.MathUtils;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.lang.reflect.Field;

/* loaded from: classes46.dex */
public class NestedHorizontalScrollView extends HorizontalScrollView implements NestedScrollingParent2, NestedScrollingChild2 {
    public int mActivePointerId;
    public BounceGestureHelper mBounceGestureHelper;
    public NestedScrollingChildHelper mChildHelper;
    public boolean mEnableNewBounce;
    public boolean mEnableNewNested;
    public OverScroller mHScroller;
    public boolean mIsBeingDragged;
    public int mLastFlingScrollX;
    public int mLastMotionX;
    public int mMaximumVelocity;
    public int mMinimumVelocity;
    public int mNestedXOffset;
    public NestedScrollingParentHelper mParentHelper;
    public final int[] mScrollConsumed;
    public final int[] mScrollOffset;
    public int mTouchSlop;
    public UIScrollView mUIScrollView;
    public VelocityTracker mVelocityTracker;

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_scroll_NestedHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_scroll_NestedHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.mParentHelper.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.mChildHelper.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    private void endDrag() {
        this.mIsBeingDragged = false;
        this.mActivePointerId = -1;
        recycleVelocityTracker();
        stopNestedScroll(0);
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    private void initHorizontalScrollView() {
        this.mParentHelper = new NestedScrollingParentHelper(this);
        this.mChildHelper = new NestedScrollingChildHelper(this);
        this.mBounceGestureHelper = new BounceGestureHelper(this, false, this.mParentHelper);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setNestedScrollingEnabled(false);
    }

    public OverScroller getHScroller() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        OverScroller overScroller = this.mHScroller;
        if (overScroller != null) {
            return overScroller;
        }
        try {
            Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                if (obj instanceof OverScroller) {
                    this.mHScroller = (OverScroller) obj;
                }
            }
        } catch (IllegalAccessException unused) {
            LLog.e("LynxNestedHorizontalScrollView", "Failed to get mScroller of HorizontalScrollView!");
        } catch (NoSuchFieldException unused2) {
            LLog.e("LynxNestedHorizontalScrollView", "Failed to get mScroller field of HorizontalScrollView!");
        }
        return this.mHScroller;
    }

    public void setPagingTouchSlopIfNeeded() {
        try {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            Field declaredField = HorizontalScrollView.class.getDeclaredField("mTouchSlop");
            if (viewConfiguration != null && declaredField != null) {
                int scaledPagingTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                declaredField.setAccessible(true);
                declaredField.set(this, Integer.valueOf(scaledPagingTouchSlop));
                this.mTouchSlop = scaledPagingTouchSlop;
            }
        } catch (IllegalAccessException unused) {
            LLog.e("LynxNestedHorizontalScrollView", "Failed to get mTouchSlop field of HorizontalScrollView!");
        } catch (NoSuchFieldException unused2) {
            LLog.e("LynxNestedHorizontalScrollView", "Failed to get mTouchSlop field of HorizontalScrollView!");
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void computeScroll() {
        OverScroller hScroller;
        boolean z;
        if (this.mEnableNewNested && (hScroller = getHScroller()) != null) {
            if (hScroller.computeScrollOffset()) {
                int currX = hScroller.getCurrX();
                int i = currX - this.mLastFlingScrollX;
                if (dispatchNestedPreScroll(i, 0, this.mScrollConsumed, null, 1)) {
                    i -= this.mScrollConsumed[0];
                }
                if (i != 0) {
                    int scrollRange = this.mUIScrollView.getScrollRange();
                    int scrollX = getScrollX();
                    int i2 = scrollX + i;
                    if (i2 >= 0 && i2 <= scrollRange) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int iClamp = MathUtils.clamp(i2, 0, scrollRange);
                    if (z && !hasNestedScrollingParent(1)) {
                        hScroller.springBack(iClamp, 0, 0, scrollRange, 0, 0);
                    }
                    super.scrollTo(iClamp, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                    int scrollX2 = getScrollX() - scrollX;
                    dispatchNestedScroll(scrollX2, 0, i - scrollX2, 0, null, 1);
                }
                this.mLastFlingScrollX = currX;
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            if (hasNestedScrollingParent(1)) {
                stopNestedScroll(1);
            }
            this.mLastFlingScrollX = 0;
            BounceGestureHelper bounceGestureHelper = this.mBounceGestureHelper;
            if (bounceGestureHelper == null || !this.mEnableNewBounce) {
                return;
            }
            bounceGestureHelper.checkNestedStateByDeadLine();
            return;
        }
        super.computeScroll();
    }

    public void setEnableNewBounce(boolean z) {
        this.mEnableNewBounce = z;
    }

    public void setEnableNewNested(boolean z) {
        this.mEnableNewNested = z;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int i) {
        return this.mChildHelper.hasNestedScrollingParent(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.mChildHelper.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return startNestedScroll(i, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int i) {
        this.mChildHelper.stopNestedScroll(i);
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
            this.mLastMotionX = (int) motionEvent.getX(i);
            this.mActivePointerId = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int i) {
        OverScroller hScroller;
        if (this.mEnableNewNested && (hScroller = getHScroller()) != null) {
            if (getChildCount() > 0) {
                startNestedScroll(1, 1);
                hScroller.fling(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), i, 0, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, 0, 0, 0, 0);
                ViewCompat.postInvalidateOnAnimation(this);
                this.mLastFlingScrollX = getScrollX();
                return;
            }
            return;
        }
        super.fling(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean com_lynx_tasm_behavior_ui_scroll_NestedHorizontalScrollView__onInterceptTouchEvent$___twin___(android.view.MotionEvent r10) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r9 = this;
            boolean r0 = r9.mEnableNewNested
            if (r0 != 0) goto L9
            boolean r0 = super.onInterceptTouchEvent(r10)
            return r0
        L9:
            boolean r0 = r9.mEnableNewBounce
            if (r0 == 0) goto L16
            com.lynx.tasm.behavior.ui.scroll.BounceGestureHelper r0 = r9.mBounceGestureHelper
            if (r0 == 0) goto L16
            boolean r0 = r0.onInterceptTouchEvent(r10)
            return r0
        L16:
            int r0 = r10.getAction()
            r4 = 2
            r2 = 1
            if (r0 != r4) goto L23
            boolean r0 = r9.mIsBeingDragged
            if (r0 == 0) goto L23
            return r2
        L23:
            int r3 = r10.getActionMasked()
            r5 = 0
            if (r3 == 0) goto La4
            r1 = -1
            if (r3 == r2) goto L76
            if (r3 == r4) goto L3b
            r0 = 3
            if (r3 == r0) goto L76
            r0 = 6
            if (r3 != r0) goto L38
            r9.onSecondaryPointerUp(r10)
        L38:
            boolean r0 = r9.mIsBeingDragged
            return r0
        L3b:
            int r0 = r9.mActivePointerId
            if (r0 == r1) goto L38
            int r0 = r10.findPointerIndex(r0)
            if (r0 == r1) goto L38
            float r0 = r10.getX(r0)
            int r3 = (int) r0
            int r0 = r9.mLastMotionX
            int r0 = r3 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r9.mTouchSlop
            if (r1 <= r0) goto L38
            int r0 = r9.getNestedScrollAxes()
            r0 = r0 & 1
            if (r0 != 0) goto L38
            r9.mIsBeingDragged = r2
            r9.mLastMotionX = r3
            r9.initVelocityTrackerIfNotExists()
            android.view.VelocityTracker r0 = r9.mVelocityTracker
            r0.addMovement(r10)
            android.view.ViewParent r0 = r9.getParent()
            if (r0 == 0) goto L73
            r0.requestDisallowInterceptTouchEvent(r2)
        L73:
            r9.mNestedXOffset = r5
            goto L38
        L76:
            r9.mIsBeingDragged = r5
            r9.mActivePointerId = r1
            r9.recycleVelocityTracker()
            com.lynx.tasm.behavior.ui.scroll.UIScrollView r0 = r9.mUIScrollView
            int r6 = r0.getScrollRange()
            android.widget.OverScroller r0 = r9.getHScroller()
            if (r0 == 0) goto La0
            android.widget.OverScroller r2 = r9.getHScroller()
            int r3 = r9.getScrollX()
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r9)
            r7 = r5
            r8 = r5
            boolean r0 = r2.springBack(r3, r4, r5, r6, r7, r8)
            if (r0 == 0) goto La0
            androidx.core.view.ViewCompat.postInvalidateOnAnimation(r9)
        La0:
            r9.stopNestedScroll(r5)
            goto L38
        La4:
            float r0 = r10.getX()
            int r1 = (int) r0
            float r0 = r10.getY()
            int r0 = (int) r0
            boolean r0 = r9.inChild(r1, r0)
            if (r0 != 0) goto Lbb
            r9.mIsBeingDragged = r5
            r9.recycleVelocityTracker()
            goto L38
        Lbb:
            r9.initOrResetVelocityTracker()
            android.view.VelocityTracker r0 = r9.mVelocityTracker
            r0.addMovement(r10)
            int r0 = r10.getPointerId(r5)
            r9.mActivePointerId = r0
            r9.mLastMotionX = r1
            android.widget.OverScroller r0 = r9.getHScroller()
            if (r0 == 0) goto Le0
            r0.computeScrollOffset()
            android.widget.OverScroller r0 = r9.getHScroller()
            boolean r0 = r0.isFinished()
            r0 = r0 ^ 1
            r9.mIsBeingDragged = r0
        Le0:
            r9.startNestedScroll(r2, r5)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.scroll.NestedHorizontalScrollView.com_lynx_tasm_behavior_ui_scroll_NestedHorizontalScrollView__onInterceptTouchEvent$___twin___(android.view.MotionEvent):boolean");
    }

    public boolean com_lynx_tasm_behavior_ui_scroll_NestedHorizontalScrollView__onTouchEvent$___twin___(MotionEvent motionEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ViewParent parent;
        boolean z;
        BounceGestureHelper bounceGestureHelper;
        if (!this.mEnableNewNested) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            return bounceGestureHelper.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        initVelocityTrackerIfNotExists();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        boolean z2 = false;
        if (actionMasked == 0) {
            this.mNestedXOffset = 0;
        }
        motionEventObtain.offsetLocation(this.mNestedXOffset, 0.0f);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                onSecondaryPointerUp(motionEvent);
                                int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                                if (iFindPointerIndex != -1) {
                                    this.mLastMotionX = (int) motionEvent.getX(iFindPointerIndex);
                                }
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.mLastMotionX = (int) motionEvent.getX(actionIndex);
                            this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                        }
                    } else {
                        int scrollRange = this.mUIScrollView.getScrollRange();
                        OverScroller hScroller = getHScroller();
                        if (this.mIsBeingDragged && getChildCount() > 0 && hScroller != null && hScroller.springBack(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, scrollRange, 0, 0)) {
                            ViewCompat.postInvalidateOnAnimation(this);
                        }
                        endDrag();
                    }
                } else {
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.mActivePointerId);
                    if (iFindPointerIndex2 != -1) {
                        int x = (int) motionEvent.getX(iFindPointerIndex2);
                        int i = this.mLastMotionX - x;
                        if (dispatchNestedPreScroll(i, 0, this.mScrollConsumed, this.mScrollOffset, 0)) {
                            i -= this.mScrollConsumed[0];
                            motionEventObtain.offsetLocation(this.mScrollOffset[0], 0.0f);
                            this.mNestedXOffset += this.mScrollOffset[0];
                        }
                        if (!this.mIsBeingDragged && Math.abs(i) > this.mTouchSlop) {
                            this.mIsBeingDragged = true;
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            if (i > 0) {
                                i -= this.mTouchSlop;
                            } else {
                                i += this.mTouchSlop;
                            }
                        }
                        if (this.mIsBeingDragged) {
                            this.mLastMotionX = x - this.mScrollOffset[0];
                            int scrollRange2 = this.mUIScrollView.getScrollRange();
                            int scrollX = getScrollX();
                            int i2 = scrollX + i;
                            if (i2 >= 0 && i2 <= scrollRange2) {
                                z = false;
                            } else {
                                z = true;
                            }
                            int iClamp = MathUtils.clamp(i2, 0, scrollRange2);
                            OverScroller hScroller2 = getHScroller();
                            if (z && !hasNestedScrollingParent(1) && hScroller2 != null) {
                                hScroller2.springBack(iClamp, 0, 0, scrollRange2, 0, 0);
                            }
                            super.scrollTo(iClamp, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                            if (z && !hasNestedScrollingParent(0)) {
                                this.mVelocityTracker.clear();
                            }
                            int scrollX2 = getScrollX() - scrollX;
                            if (dispatchNestedScroll(scrollX2, 0, i - scrollX2, 0, this.mScrollOffset, 0)) {
                                int i3 = this.mLastMotionX;
                                int i4 = this.mScrollOffset[0];
                                this.mLastMotionX = i3 - i4;
                                this.mNestedXOffset += i4;
                                motionEventObtain.offsetLocation(i4, 0.0f);
                            }
                        }
                    }
                }
            } else {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                int i5 = -((int) velocityTracker.getXVelocity(this.mActivePointerId));
                int scrollRange3 = this.mUIScrollView.getScrollRange();
                OverScroller hScroller3 = getHScroller();
                if (getChildCount() > 0) {
                    if (Math.abs(i5) > this.mMinimumVelocity) {
                        if ((getScrollX() > 0 || i5 > 0) && (getScrollX() < scrollRange3 || i5 < 0)) {
                            z2 = true;
                        }
                        float f = i5;
                        if (!dispatchNestedPreFling(f, 0.0f)) {
                            dispatchNestedFling(f, 0.0f, z2);
                            fling(i5);
                        }
                    } else if (hScroller3 != null && hScroller3.springBack(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, scrollRange3, 0, 0)) {
                        ViewCompat.postInvalidateOnAnimation(this);
                    }
                }
                endDrag();
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            OverScroller hScroller4 = getHScroller();
            if (hScroller4 != null) {
                boolean z3 = !hScroller4.isFinished();
                this.mIsBeingDragged = z3;
                if (z3 && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                hScroller4.abortAnimation();
            }
            this.mLastMotionX = (int) motionEvent.getX();
            this.mActivePointerId = motionEvent.getPointerId(0);
            startNestedScroll(1, 0);
        }
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.mChildHelper.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int i, int i2) {
        return this.mChildHelper.startNestedScroll(i, i2);
    }

    public NestedHorizontalScrollView(Context context, UIScrollView uIScrollView) {
        super(context);
        this.mActivePointerId = -1;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mUIScrollView = uIScrollView;
        initHorizontalScrollView();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View view, int i) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            bounceGestureHelper.onStopNestedScroll(view, i);
        } else {
            this.mParentHelper.onStopNestedScroll(view, i);
            stopNestedScroll(i);
        }
    }

    public void setBounceScrollRange(int i, int i2) {
        BounceGestureHelper bounceGestureHelper = this.mBounceGestureHelper;
        if (bounceGestureHelper != null) {
            if (i != bounceGestureHelper.getScrollRange() || i2 != this.mBounceGestureHelper.getBounceScrollRange()) {
                requestLayout();
            }
            this.mBounceGestureHelper.setScrollRange(i);
            this.mBounceGestureHelper.setBounceScrollRange(i2);
        }
    }

    public void smoothScrollToInternal(int i, int i2) {
        if (this.mEnableNewNested && getHScroller() != null) {
            this.mLastFlingScrollX = getScrollX();
        }
        super.smoothScrollTo(i, i2);
    }

    public static boolean com_lynx_tasm_behavior_ui_scroll_NestedHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(NestedHorizontalScrollView nestedHorizontalScrollView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nestedHorizontalScrollView.com_lynx_tasm_behavior_ui_scroll_NestedHorizontalScrollView__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, nestedHorizontalScrollView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_lynx_tasm_behavior_ui_scroll_NestedHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NestedHorizontalScrollView nestedHorizontalScrollView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nestedHorizontalScrollView.com_lynx_tasm_behavior_ui_scroll_NestedHorizontalScrollView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nestedHorizontalScrollView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private boolean inChild(int i, int i2) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollX = getScrollX();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if (i2 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() || i2 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() || i < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() - scrollX || i >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() - scrollX) {
            return false;
        }
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.mChildHelper.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            return bounceGestureHelper.onNestedPreFling(view, f, f2);
        }
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        dispatchNestedPreScroll(i, i2, iArr, null, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            bounceGestureHelper.onNestedScrollAccepted(view, view2, i, i2);
        } else {
            this.mParentHelper.onNestedScrollAccepted(view, view2, i, i2);
            startNestedScroll(1, i2);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            return bounceGestureHelper.onStartNestedScroll(view, view2, i, i2);
        }
        if ((i & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            return bounceGestureHelper.onNestedFling(view, f, f2, z);
        }
        boolean z2 = false;
        if (z) {
            return false;
        }
        int scrollX = getScrollX();
        int scrollRange = this.mUIScrollView.getScrollRange();
        if ((scrollX > 0 || f > 0.0f) && (scrollX < scrollRange || f < 0.0f)) {
            z2 = true;
        }
        if (!dispatchNestedPreFling(f, 0.0f)) {
            dispatchNestedFling(f, 0.0f, z2);
            fling((int) f);
        }
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return dispatchNestedScroll(i, i2, i3, i4, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        onNestedScroll(view, i, i2, i3, i4, 0);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.mChildHelper.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            bounceGestureHelper.onNestedPreScroll(view, i, i2, iArr, i3);
        } else {
            dispatchNestedPreScroll(i, i2, iArr, null, i3);
        }
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.mChildHelper.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            bounceGestureHelper.onNestedScroll(view, i, i2, i3, i4, i5);
            return;
        }
        int scrollX = getScrollX();
        scrollBy(i3, 0);
        int scrollX2 = getScrollX() - scrollX;
        dispatchNestedScroll(scrollX2, 0, i3 - scrollX2, 0, null, i5);
    }
}
