package com.lynx.tasm.behavior.ui.list;

import X.C858520XfL;
import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ListScroller {
    public static int SCROLL_PX_PER_FRAME = 80;
    public final RecyclerView mRecyclerview;
    public SmoothScroller mSmoothScroller;

    public static class SmoothScroller implements Runnable {
        public CallbackRunnable _d_p;
        public String mAlignTo;
        public int mBottomPosition;
        public int mOffset;
        public int mTargetPosition;
        public int mTopPosition;
        public WeakReference<RecyclerView> mViewRef;
        public boolean mVerticalOrientation = true;
        public C858520XfL mTouchListener = new C858520XfL() { // from class: com.lynx.tasm.behavior.ui.list.ListScroller.SmoothScroller.1
            @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                SmoothScroller.this.mWorking = false;
                return false;
            }
        };
        public Callback mCallback = null;
        public View mTargetView = null;
        public boolean mWorking = false;

        private boolean isFarAwayToTarget(int i, int i2, int i3) {
            return i > 30 && i2 > i3 * 10;
        }

        private void stop() {
            LLog.i("UIList", "ListScroller stop");
            RecyclerView recyclerView = this.mViewRef.get();
            this.mWorking = false;
            if (recyclerView != null) {
                recyclerView.removeOnItemTouchListener(this.mTouchListener);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = this.mViewRef.get();
            if (recyclerView != null && recyclerView.getLayoutManager() != null && recyclerView.getChildCount() != 0) {
                if (!this.mWorking) {
                    this.mCallback.invoke(0);
                    stop();
                    return;
                } else if (work(recyclerView)) {
                    TimonTransmit.android_view_View_post(recyclerView, this);
                    return;
                } else {
                    stop();
                    return;
                }
            }
            stop();
        }

        public void setVerticalOrientation(boolean z) {
            this.mVerticalOrientation = z;
        }

        public SmoothScroller(RecyclerView recyclerView) {
            this.mViewRef = new WeakReference<>(recyclerView);
        }

        private boolean isChildrenLayoutFinished(RecyclerView recyclerView) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                ListViewHolder.WrapView wrapView = (ListViewHolder.WrapView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                if (wrapView.mLayoutStatus != 3 && ((ListViewHolder) recyclerView.getChildViewHolder(wrapView)).getUIComponent() != null) {
                    return false;
                }
            }
            return true;
        }

        private void updateChildPosition(RecyclerView recyclerView) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int childCount = recyclerView.getChildCount();
            this.mTopPosition = layoutManager.getItemCount();
            this.mBottomPosition = 0;
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                int viewLayoutPosition = ((RecyclerView.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).getViewLayoutPosition();
                this.mBottomPosition = Math.max(viewLayoutPosition, this.mBottomPosition);
                this.mTopPosition = Math.min(viewLayoutPosition, this.mTopPosition);
                if (viewLayoutPosition == this.mTargetPosition) {
                    this.mTargetView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    return;
                }
            }
        }

        private int onTargetFound(RecyclerView recyclerView) {
            int decoratedLeft;
            int decoratedMeasuredWidth;
            int width;
            int paddingLeft;
            int paddingRight;
            int i;
            if (this.mTargetView == null) {
                return 0;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (this.mVerticalOrientation) {
                decoratedLeft = layoutManager.getDecoratedTop(this.mTargetView);
            } else {
                decoratedLeft = layoutManager.getDecoratedLeft(this.mTargetView);
            }
            if (this.mVerticalOrientation) {
                decoratedMeasuredWidth = layoutManager.getDecoratedMeasuredHeight(this.mTargetView);
            } else {
                decoratedMeasuredWidth = layoutManager.getDecoratedMeasuredWidth(this.mTargetView);
            }
            if (this.mVerticalOrientation) {
                width = layoutManager.getHeight();
            } else {
                width = layoutManager.getWidth();
            }
            if (this.mVerticalOrientation) {
                paddingLeft = layoutManager.getPaddingTop();
            } else {
                paddingLeft = layoutManager.getPaddingLeft();
            }
            if (this.mVerticalOrientation) {
                paddingRight = layoutManager.getPaddingBottom();
            } else {
                paddingRight = layoutManager.getPaddingRight();
            }
            int i2 = (width - paddingLeft) - paddingRight;
            if (TextUtils.equals(this.mAlignTo, "middle")) {
                i = this.mOffset + paddingLeft + ((i2 - decoratedMeasuredWidth) / 2);
            } else if (TextUtils.equals(this.mAlignTo, "bottom")) {
                i = ((this.mOffset + paddingLeft) + i2) - decoratedMeasuredWidth;
            } else {
                i = this.mOffset + paddingLeft;
            }
            return decoratedLeft - i;
        }

        private boolean work(RecyclerView recyclerView) {
            int iMin;
            int width;
            int i;
            int i2;
            int width2;
            int iMin2 = Math.min(this.mTargetPosition, recyclerView.getLayoutManager().getItemCount() - 1);
            this.mTargetPosition = iMin2;
            this.mTargetPosition = Math.max(iMin2, 0);
            if (!isChildrenLayoutFinished(recyclerView)) {
                return true;
            }
            updateChildPosition(recyclerView);
            if (this.mTargetView == null) {
                int i3 = this.mTopPosition;
                int i4 = this.mTargetPosition;
                if (i3 > i4) {
                    i = -1;
                } else {
                    i = 1;
                }
                int i5 = this.mBottomPosition;
                int i6 = (i5 - i3) + 1;
                if (i == -1) {
                    i2 = i3 - i4;
                } else {
                    i2 = i4 - i5;
                }
                if (this.mVerticalOrientation) {
                    width2 = recyclerView.getHeight();
                } else {
                    width2 = recyclerView.getWidth();
                }
                if (isFarAwayToTarget(i2, (i2 * width2) / i6, width2)) {
                    int i7 = this.mTopPosition;
                    int i8 = this.mTargetPosition;
                    if (i7 <= i8) {
                        i7 = this.mBottomPosition;
                    }
                    recyclerView.scrollToPosition(((i7 - i8) / 2) + i8);
                    return true;
                }
                iMin = Math.min(width2, ListScroller.SCROLL_PX_PER_FRAME * i2) * i;
            } else {
                int iOnTargetFound = onTargetFound(recyclerView);
                if (iOnTargetFound == 0) {
                    this.mCallback.invoke(0);
                    return false;
                }
                iMin = Math.min(Math.max(Math.abs(iOnTargetFound) / 3, 1), ListScroller.SCROLL_PX_PER_FRAME);
                if (iOnTargetFound <= 0) {
                    iMin = -iMin;
                }
                if (this.mVerticalOrientation) {
                    width = this.mTargetView.getHeight();
                } else {
                    width = this.mTargetView.getWidth();
                }
                if (width == 0 && iMin == 1) {
                    this.mCallback.invoke(0);
                    return false;
                }
            }
            boolean zTryScroll = ListScroller.tryScroll(recyclerView, this.mVerticalOrientation, iMin);
            if (!zTryScroll) {
                this.mCallback.invoke(4, "can not scroll when come to border");
            }
            return zTryScroll;
        }

        public void start(int i, String str, int i2, Callback callback) {
            RecyclerView recyclerView = this.mViewRef.get();
            if (recyclerView != null && recyclerView.getLayoutManager() != null && recyclerView.getChildCount() != 0) {
                if (!recyclerView.isAttachedToWindow()) {
                    this.mWorking = false;
                    LLog.e("UIList", "ListScroller start: early return due to view is not attached to window.");
                    callback.invoke(7, "can not invoke scroll when the view is not attached to window.");
                    return;
                }
                this.mCallback = callback;
                this.mTargetPosition = i;
                this.mAlignTo = str;
                this.mOffset = i2;
                this.mTargetView = null;
                if (!this.mWorking) {
                    this.mWorking = true;
                    recyclerView.stopScroll();
                    recyclerView.stopNestedScroll();
                    recyclerView.addOnItemTouchListener(this.mTouchListener);
                    TimonTransmit.android_view_View_post(recyclerView, this);
                    return;
                }
                return;
            }
            this.mWorking = false;
            callback.invoke(4, "can not scroll before init");
        }
    }

    private int calculatePxPerFrame(DisplayMetrics displayMetrics) {
        return displayMetrics.densityDpi / 4;
    }

    public void scrollToPositionInner(int i) {
        scrollToPositionInner(i, 0, null);
    }

    public void setVerticalOrientation(boolean z) {
        this.mSmoothScroller.setVerticalOrientation(z);
    }

    public ListScroller(Context context, RecyclerView recyclerView) {
        SCROLL_PX_PER_FRAME = calculatePxPerFrame(context.getResources().getDisplayMetrics());
        this.mRecyclerview = recyclerView;
        this.mSmoothScroller = new SmoothScroller(this.mRecyclerview);
    }

    public static boolean tryScroll(RecyclerView recyclerView, boolean z, int i) {
        int i2;
        if (i == 0) {
            return false;
        }
        if (i > 0) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        if (!canScroll(recyclerView, z, i2)) {
            return false;
        }
        if (z) {
            recyclerView.scrollBy(0, i);
            return true;
        }
        recyclerView.scrollBy(i, 0);
        return true;
    }

    public void scrollToPositionInner(int i, int i2, Callback callback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListScroller scrollToPositionNoSmooth: position=");
        sb.append(i);
        sb.append(", offset=");
        sb.append(i2);
        LLog.i("UIList", StringBuilderCache.release(sb));
        SmoothScroller smoothScroller = this.mSmoothScroller;
        if (smoothScroller != null && smoothScroller.mWorking) {
            LLog.e("UIList", "ListScroller scrollToPositionSmoothly is scrolling ");
            if (callback != null) {
                callback.invoke(1, "dumplicated, scrollToPositionSmoothly is working");
                return;
            }
            return;
        }
        RecyclerView recyclerView = this.mRecyclerview;
        if (recyclerView != null) {
            recyclerView.stopScroll();
            this.mRecyclerview.stopNestedScroll();
        }
        RecyclerView.LayoutManager layoutManager = this.mRecyclerview.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public static boolean canScroll(RecyclerView recyclerView, boolean z, int i) {
        boolean z2;
        boolean z3;
        int paddingLeft;
        int width;
        int paddingRight;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int childCount = recyclerView.getChildCount();
        if (recyclerView.findViewHolderForLayoutPosition(0) != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (recyclerView.findViewHolderForLayoutPosition(layoutManager.getItemCount() - 1) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((z2 && -1 == i) || (z3 && 1 == i)) {
            int iMin = UserPublishActiveness.INVALID_VALUE;
            int iMax = Integer.MIN_VALUE;
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2);
                if (z) {
                    iMin = Math.min(layoutManager.getDecoratedTop(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt), iMin);
                    iMax = Math.max(layoutManager.getDecoratedBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt), iMax);
                } else {
                    iMin = Math.min(layoutManager.getDecoratedLeft(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt), iMin);
                    iMax = Math.max(layoutManager.getDecoratedRight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt), iMax);
                }
            }
            if (z) {
                paddingLeft = layoutManager.getPaddingTop();
                width = layoutManager.getHeight();
                paddingRight = layoutManager.getPaddingBottom();
            } else {
                paddingLeft = layoutManager.getPaddingLeft();
                width = layoutManager.getWidth();
                paddingRight = layoutManager.getPaddingRight();
            }
            int i3 = width - paddingRight;
            if (z2 && -1 == i) {
                if (iMin >= paddingLeft) {
                    return false;
                }
                return true;
            }
            if (z3 && 1 == i && iMax <= i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void scrollToPositionSmoothly(int i, String str, int i2, Callback callback) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListScroller scrollToPositionSmoothly: position=");
        sb.append(i);
        sb.append(", offset=");
        sb.append(i2);
        sb.append(", alignTo: ");
        if (str != null) {
            str2 = str;
        } else {
            str2 = "none";
        }
        sb.append(str2);
        LLog.i("UIList", StringBuilderCache.release(sb));
        this.mSmoothScroller.start(i, str, i2, callback);
    }
}
