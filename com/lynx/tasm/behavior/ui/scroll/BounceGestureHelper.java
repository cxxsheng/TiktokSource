package com.lynx.tasm.behavior.ui.scroll;

import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingParentHelper;
import com.GlobalProxyLancet;

/* loaded from: classes46.dex */
public class BounceGestureHelper {
    public int mBounceScrollRange;
    public boolean mHasTriggerEndBounce;
    public boolean mHasTriggerStartBounce;
    public boolean mIsVertical;
    public final NestedScrollingParentHelper mParentHelper;
    public int mScrollRange;
    public final View mView;

    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public int getBounceScrollRange() {
        return this.mBounceScrollRange;
    }

    public int getScrollRange() {
        return this.mScrollRange;
    }

    public void checkNestedStateByDeadLine() {
        int scrollX = this.mView.getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
        if (!this.mIsVertical) {
            View view = this.mView;
            if (view instanceof NestedHorizontalScrollView) {
                NestedHorizontalScrollView nestedHorizontalScrollView = (NestedHorizontalScrollView) view;
                if (this.mHasTriggerStartBounce) {
                    nestedHorizontalScrollView.smoothScrollToInternal(this.mBounceScrollRange, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    this.mHasTriggerStartBounce = false;
                    return;
                } else {
                    if (!this.mHasTriggerEndBounce) {
                        return;
                    }
                    nestedHorizontalScrollView.smoothScrollToInternal(this.mBounceScrollRange, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                    this.mHasTriggerEndBounce = false;
                    return;
                }
            }
            return;
        }
        View view2 = this.mView;
        if (!(view2 instanceof NestedScrollView)) {
            return;
        }
        NestedScrollView nestedScrollView = (NestedScrollView) view2;
        if (this.mHasTriggerStartBounce) {
            nestedScrollView.smoothScrollToInternal(scrollX, this.mBounceScrollRange);
            this.mHasTriggerStartBounce = false;
        } else {
            if (!this.mHasTriggerEndBounce) {
                return;
            }
            nestedScrollView.smoothScrollToInternal(scrollX, this.mBounceScrollRange);
            this.mHasTriggerEndBounce = false;
        }
    }

    public void setBounceScrollRange(int i) {
        this.mBounceScrollRange = i;
    }

    public void setScrollRange(int i) {
        this.mScrollRange = i;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        OverScroller vScroller;
        OverScroller hScroller;
        if (!this.mIsVertical) {
            View view = this.mView;
            if ((view instanceof NestedHorizontalScrollView) && (hScroller = ((NestedHorizontalScrollView) view).getHScroller()) != null && !hScroller.isFinished()) {
                return true;
            }
            return false;
        }
        View view2 = this.mView;
        if ((view2 instanceof NestedScrollView) && (vScroller = ((NestedScrollView) view2).getVScroller()) != null && !vScroller.isFinished()) {
            return true;
        }
        return false;
    }

    public void onStopNestedScroll(View view, int i) {
        int scrollX = this.mView.getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
        if (1 == i) {
            return;
        }
        if (!this.mIsVertical) {
            View view2 = this.mView;
            if (view2 instanceof NestedHorizontalScrollView) {
                NestedHorizontalScrollView nestedHorizontalScrollView = (NestedHorizontalScrollView) view2;
                int i2 = this.mBounceScrollRange;
                if (scrollX != i2) {
                    nestedHorizontalScrollView.smoothScrollToInternal(i2, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                }
                nestedHorizontalScrollView.stopNestedScroll(i);
                return;
            }
            return;
        }
        View view3 = this.mView;
        if (!(view3 instanceof NestedScrollView)) {
            return;
        }
        NestedScrollView nestedScrollView = (NestedScrollView) view3;
        int i3 = this.mBounceScrollRange;
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != i3) {
            nestedScrollView.smoothScrollToInternal(scrollX, i3);
        }
        nestedScrollView.stopNestedScroll(i);
    }

    public BounceGestureHelper(View view, boolean z, NestedScrollingParentHelper nestedScrollingParentHelper) {
        this.mView = view;
        this.mIsVertical = z;
        this.mParentHelper = nestedScrollingParentHelper;
    }

    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.mParentHelper.onNestedScrollAccepted(view, view2, i, i2);
    }

    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        int i3;
        if (this.mIsVertical) {
            i3 = 2;
        } else {
            i3 = 1;
        }
        if ((i3 & i) != 0) {
            return true;
        }
        return false;
    }

    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        if (1 == i3) {
            return;
        }
        int scrollX = this.mView.getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
        if (!this.mIsVertical) {
            View view2 = this.mView;
            if (view2 instanceof NestedHorizontalScrollView) {
                onNestedPreScrollHorizontally((NestedHorizontalScrollView) view2, view, scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i, this.mScrollRange, this.mBounceScrollRange, iArr);
                return;
            }
            return;
        }
        View view3 = this.mView;
        if (!(view3 instanceof NestedScrollView)) {
            return;
        }
        onNestedPreScrollVertically((NestedScrollView) view3, view, scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i2, this.mScrollRange, this.mBounceScrollRange, iArr);
    }

    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        NestedScrollView nestedScrollView;
        OverScroller vScroller;
        NestedHorizontalScrollView nestedHorizontalScrollView;
        OverScroller hScroller;
        if (i5 == 0) {
            return;
        }
        int scrollX = this.mView.getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mView);
        if (!this.mIsVertical) {
            View view2 = this.mView;
            if (!(view2 instanceof NestedHorizontalScrollView) || (hScroller = (nestedHorizontalScrollView = (NestedHorizontalScrollView) view2).getHScroller()) == null) {
                return;
            }
            onNestedScrollHorizontally(nestedHorizontalScrollView, hScroller, scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i, i3, this.mScrollRange, this.mBounceScrollRange);
            return;
        }
        View view3 = this.mView;
        if (!(view3 instanceof NestedScrollView) || (vScroller = (nestedScrollView = (NestedScrollView) view3).getVScroller()) == null) {
            return;
        }
        onNestedScrollVertically(nestedScrollView, vScroller, scrollX, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i2, i4, this.mScrollRange, this.mBounceScrollRange);
    }

    public void onNestedScrollHorizontally(NestedHorizontalScrollView nestedHorizontalScrollView, OverScroller overScroller, int i, int i2, int i3, int i4, int i5, int i6) {
        if (!this.mHasTriggerStartBounce) {
            if (i3 < 0 && i4 < 0) {
                nestedHorizontalScrollView.smoothScrollToInternal(0, i2);
                this.mHasTriggerStartBounce = true;
            }
        } else if (i == 0 && overScroller.isFinished()) {
            nestedHorizontalScrollView.smoothScrollToInternal(i6, i2);
            this.mHasTriggerStartBounce = false;
        }
        if (!this.mHasTriggerEndBounce) {
            if (i3 > 0 && i4 > 0) {
                nestedHorizontalScrollView.smoothScrollToInternal(i5, i2);
                this.mHasTriggerEndBounce = true;
                return;
            }
            return;
        }
        if (i != i5 || !overScroller.isFinished()) {
            return;
        }
        nestedHorizontalScrollView.smoothScrollToInternal(i6, i2);
        this.mHasTriggerEndBounce = false;
    }

    public void onNestedScrollVertically(NestedScrollView nestedScrollView, OverScroller overScroller, int i, int i2, int i3, int i4, int i5, int i6) {
        if (!this.mHasTriggerStartBounce) {
            if (i3 < 0 && i4 < 0) {
                nestedScrollView.smoothScrollToInternal(i, 0);
                this.mHasTriggerStartBounce = true;
            }
        } else if (i2 == 0 && overScroller.isFinished()) {
            nestedScrollView.smoothScrollToInternal(i, i6);
            this.mHasTriggerStartBounce = false;
        }
        if (!this.mHasTriggerEndBounce) {
            if (i3 > 0 && i4 > 0) {
                nestedScrollView.smoothScrollToInternal(i, i5);
                this.mHasTriggerEndBounce = true;
                return;
            }
            return;
        }
        if (i2 != i5 || !overScroller.isFinished()) {
            return;
        }
        nestedScrollView.smoothScrollToInternal(i, i6);
        this.mHasTriggerEndBounce = false;
    }

    public void onNestedPreScrollHorizontally(NestedHorizontalScrollView nestedHorizontalScrollView, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (!view.canScrollHorizontally(-1) && i3 < 0) {
            if (i + i3 < 0) {
                nestedHorizontalScrollView.scrollTo(0, i2);
            } else {
                nestedHorizontalScrollView.requestDisallowInterceptTouchEvent(true);
                nestedHorizontalScrollView.scrollBy(i3, 0);
            }
            iArr[0] = i3;
        } else if (i < i5 && i3 > 0) {
            nestedHorizontalScrollView.requestDisallowInterceptTouchEvent(true);
            if (i + i3 > i5) {
                nestedHorizontalScrollView.scrollBy(i5 - i, 0);
            } else {
                nestedHorizontalScrollView.scrollBy(i3, 0);
            }
            iArr[0] = i3;
        }
        if (!view.canScrollHorizontally(1) && i3 > 0) {
            if (i + i3 > i4) {
                nestedHorizontalScrollView.scrollTo(i4, i2);
            } else {
                nestedHorizontalScrollView.requestDisallowInterceptTouchEvent(true);
                nestedHorizontalScrollView.scrollBy(i3, 0);
            }
            iArr[0] = i3;
            return;
        }
        if (i5 >= i || i > i4 || i3 >= 0) {
            return;
        }
        nestedHorizontalScrollView.requestDisallowInterceptTouchEvent(true);
        if (i + i3 < i5) {
            nestedHorizontalScrollView.scrollBy(i5 - i, 0);
        } else {
            nestedHorizontalScrollView.scrollBy(i3, 0);
        }
        iArr[0] = i3;
    }

    public void onNestedPreScrollVertically(NestedScrollView nestedScrollView, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (!view.canScrollVertically(-1) && i3 < 0) {
            if (i2 + i3 < 0) {
                nestedScrollView.scrollTo(i, 0);
            } else {
                nestedScrollView.requestDisallowInterceptTouchEvent(true);
                nestedScrollView.scrollBy(0, i3);
            }
            iArr[1] = i3;
        } else if (i2 < i5 && i3 > 0) {
            nestedScrollView.requestDisallowInterceptTouchEvent(true);
            if (i2 + i3 > i5) {
                nestedScrollView.scrollBy(0, i5 - i2);
            } else {
                nestedScrollView.scrollBy(0, i3);
            }
            iArr[1] = i3;
        }
        if (!view.canScrollVertically(1) && i3 > 0) {
            if (i2 + i3 > i4) {
                nestedScrollView.scrollTo(i, i4);
            } else {
                nestedScrollView.requestDisallowInterceptTouchEvent(true);
                nestedScrollView.scrollBy(0, i3);
            }
            iArr[1] = i3;
            return;
        }
        if (i5 >= i2 || i2 > i4 || i3 >= 0) {
            return;
        }
        nestedScrollView.requestDisallowInterceptTouchEvent(true);
        if (i2 + i3 < i5) {
            nestedScrollView.scrollBy(0, i5 - i2);
        } else {
            nestedScrollView.scrollBy(0, i3);
        }
        iArr[1] = i3;
    }
}
