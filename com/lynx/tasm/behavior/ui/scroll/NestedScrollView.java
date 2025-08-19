package com.lynx.tasm.behavior.ui.scroll;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.math.MathUtils;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.lang.reflect.Field;

/* loaded from: classes46.dex */
public class NestedScrollView extends ScrollView implements NestedScrollingParent2, NestedScrollingChild2 {
    public BounceGestureHelper mBounceGestureHelper;
    public NestedScrollingChildHelper mChildHelper;
    public boolean mEnableNewBounce;
    public boolean mEnableNewNested;
    public int mLastFlingScrollY;
    public NestedScrollingParentHelper mParentHelper;
    public final int[] mScrollConsumed;
    public UIScrollView mUIScrollView;
    public OverScroller mVScroller;

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_scroll_NestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_scroll_NestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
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

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    public OverScroller getVScroller() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        OverScroller overScroller = this.mVScroller;
        if (overScroller != null) {
            return overScroller;
        }
        try {
            Field declaredField = ScrollView.class.getDeclaredField("mScroller");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                if (obj instanceof OverScroller) {
                    this.mVScroller = (OverScroller) obj;
                }
            }
        } catch (IllegalAccessException unused) {
            LLog.e("LynxNestedScrollView", "Failed to get mScroller of ScrollView!");
        } catch (NoSuchFieldException unused2) {
            LLog.e("LynxNestedScrollView", "Failed to get mScroller field of ScrollView!");
        }
        return this.mVScroller;
    }

    public void setPagingTouchSlopIfNeeded() {
        try {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            Field declaredField = ScrollView.class.getDeclaredField("mTouchSlop");
            if (viewConfiguration != null && declaredField != null) {
                int scaledPagingTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                declaredField.setAccessible(true);
                declaredField.set(this, Integer.valueOf(scaledPagingTouchSlop));
            }
        } catch (IllegalAccessException unused) {
            LLog.e("LynxNestedScrollView", "Failed to get mTouchSlop field of NestedScrollView!");
        } catch (NoSuchFieldException unused2) {
            LLog.e("LynxNestedScrollView", "Failed to get mTouchSlop field of NestedScrollView!");
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public void computeScroll() {
        OverScroller vScroller;
        boolean z;
        if (this.mEnableNewNested && (vScroller = getVScroller()) != null) {
            if (vScroller.computeScrollOffset()) {
                int currY = vScroller.getCurrY();
                int i = currY - this.mLastFlingScrollY;
                if (dispatchNestedPreScroll(0, i, this.mScrollConsumed, null, 1)) {
                    i -= this.mScrollConsumed[1];
                }
                if (i != 0) {
                    int scrollRange = this.mUIScrollView.getScrollRange();
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                    int i2 = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + i;
                    if (i2 >= 0 && i2 <= scrollRange) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int iClamp = MathUtils.clamp(i2, 0, scrollRange);
                    if (z && !hasNestedScrollingParent(1)) {
                        vScroller.springBack(0, iClamp, 0, 0, 0, scrollRange);
                    }
                    super.scrollTo(getScrollX(), iClamp);
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    dispatchNestedScroll(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, 0, i - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, null, 1);
                }
                this.mLastFlingScrollY = currY;
                ViewCompat.postInvalidateOnAnimation(this);
                return;
            }
            if (hasNestedScrollingParent(1)) {
                stopNestedScroll(1);
            }
            this.mLastFlingScrollY = 0;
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

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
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

    public boolean com_lynx_tasm_behavior_ui_scroll_NestedScrollView__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            return bounceGestureHelper.onInterceptTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public boolean com_lynx_tasm_behavior_ui_scroll_NestedScrollView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            return bounceGestureHelper.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView
    public void fling(int i) {
        OverScroller vScroller;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fling with vel = ");
        sb.append(i);
        LLog.i("LynxNestedScrollView", StringBuilderCache.release(sb));
        if (this.mEnableNewNested && (vScroller = getVScroller()) != null) {
            if (getChildCount() > 0) {
                startNestedScroll(2, 1);
                vScroller.fling(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, i, 0, 0, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, 0, 0);
                ViewCompat.postInvalidateOnAnimation(this);
                this.mLastFlingScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                return;
            }
            return;
        }
        super.fling(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.mChildHelper.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int i, int i2) {
        return this.mChildHelper.startNestedScroll(i, i2);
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
        if (this.mEnableNewNested && getVScroller() != null) {
            this.mLastFlingScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        }
        super.smoothScrollTo(i, i2);
    }

    public NestedScrollView(Context context, UIScrollView uIScrollView) {
        super(context);
        this.mScrollConsumed = new int[2];
        this.mUIScrollView = uIScrollView;
        this.mParentHelper = new NestedScrollingParentHelper(this);
        this.mChildHelper = new NestedScrollingChildHelper(this);
        this.mBounceGestureHelper = new BounceGestureHelper(this, true, this.mParentHelper);
        setNestedScrollingEnabled(true);
    }

    public static boolean com_lynx_tasm_behavior_ui_scroll_NestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(NestedScrollView nestedScrollView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nestedScrollView.com_lynx_tasm_behavior_ui_scroll_NestedScrollView__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, nestedScrollView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_lynx_tasm_behavior_ui_scroll_NestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NestedScrollView nestedScrollView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nestedScrollView.com_lynx_tasm_behavior_ui_scroll_NestedScrollView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nestedScrollView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.mChildHelper.dispatchNestedFling(f, f2, z);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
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
            startNestedScroll(2, i2);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            return bounceGestureHelper.onStartNestedScroll(view, view2, i, i2);
        }
        if ((i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        BounceGestureHelper bounceGestureHelper;
        if (this.mEnableNewBounce && (bounceGestureHelper = this.mBounceGestureHelper) != null) {
            return bounceGestureHelper.onNestedFling(view, f, f2, z);
        }
        boolean z2 = false;
        if (z) {
            return false;
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        int scrollRange = this.mUIScrollView.getScrollRange();
        if ((iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > 0 || f2 > 0.0f) && (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < scrollRange || f2 < 0.0f)) {
            z2 = true;
        }
        if (!dispatchNestedPreFling(0.0f, f2)) {
            dispatchNestedFling(0.0f, f2, z2);
            fling((int) f2);
        }
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return dispatchNestedScroll(i, i2, i3, i4, iArr, 0);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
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
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        scrollBy(0, i4);
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        dispatchNestedScroll(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, 0, i4 - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, null, i5);
    }
}
