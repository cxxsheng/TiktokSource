package com.tt.miniapp.view.refresh;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class SwipeToLoadLayout extends ViewGroup {
    public boolean disableScroll;
    public GetHasMaskListener hasMaskListener;
    public int mActivePointerId;
    public boolean mAutoLoading;
    public AutoScroller mAutoScroller;
    public boolean mDebug;
    public int mDefaultToLoadingMoreScrollingDuration;
    public int mDefaultToRefreshingScrollingDuration;
    public boolean mDisableRefresh;
    public float mDragRatio;
    public int mFooterHeight;
    public int mFooterOffset;
    public View mFooterView;
    public boolean mHasFooterView;
    public boolean mHasHeaderView;
    public int mHeaderHeight;
    public int mHeaderOffset;
    public View mHeaderView;
    public float mInitDownX;
    public float mInitDownY;
    public boolean mInterceptedMoveEvent;
    public boolean mIsScrollTop;
    public float mLastX;
    public float mLastY;
    public LoadMoreCallback mLoadMoreCallback;
    public int mLoadMoreCompleteDelayDuration;
    public int mLoadMoreCompleteToDefaultScrollingDuration;
    public boolean mLoadMoreEnabled;
    public float mLoadMoreFinalDragOffset;
    public OnLoadMoreListener mLoadMoreListener;
    public float mLoadMoreTriggerOffset;
    public RefreshCallback mRefreshCallback;
    public int mRefreshCompleteDelayDuration;
    public int mRefreshCompleteToDefaultScrollingDuration;
    public boolean mRefreshEnabled;
    public float mRefreshFinalDragOffset;
    public OnRefreshListener mRefreshListener;
    public float mRefreshTriggerOffset;
    public int mReleaseToLoadMoreToLoadingMoreScrollingDuration;
    public int mReleaseToRefreshToRefreshingScrollingDuration;
    public int mStatus;
    public int mStyle;
    public int mSwipingToLoadMoreToDefaultScrollingDuration;
    public int mSwipingToRefreshToDefaultScrollingDuration;
    public int mTargetOffset;
    public View mTargetView;
    public final int mTouchSlop;

    /* loaded from: classes4.dex */
    public interface GetHasMaskListener {
        boolean hasMask();
    }

    public static abstract class LoadMoreCallback implements SwipeTrigger, SwipeLoadMoreTrigger {
    }

    public static abstract class RefreshCallback implements SwipeTrigger, SwipeRefreshTrigger {
    }

    public static final class STYLE {
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_refresh_SwipeToLoadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_refresh_SwipeToLoadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public View getHeaderView() {
        return this.mHeaderView;
    }

    public boolean isLoadMoreEnabled() {
        return this.mLoadMoreEnabled;
    }

    public boolean isRefreshEnabled() {
        return this.mRefreshEnabled;
    }

    public boolean isScrollTop() {
        return this.mIsScrollTop;
    }

    public boolean canChildScrollDown() {
        return ViewCompat.canScrollVertically(this.mTargetView, 1);
    }

    public boolean canChildScrollUp() {
        return ViewCompat.canScrollVertically(this.mTargetView, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    public boolean isLoadingMore() {
        return STATUS.isLoadingMore(this.mStatus);
    }

    public boolean isRefreshing() {
        return STATUS.isRefreshing(this.mStatus);
    }

    private void scrollDefaultToLoadingMore() {
        this.mAutoScroller.autoScroll(-((int) (this.mLoadMoreTriggerOffset + 0.5f)), this.mDefaultToLoadingMoreScrollingDuration);
    }

    private void scrollDefaultToRefreshing() {
        this.mAutoScroller.autoScroll((int) (this.mRefreshTriggerOffset + 0.5f), this.mDefaultToRefreshingScrollingDuration);
    }

    private void scrollReleaseToLoadMoreToLoadingMore() {
        this.mAutoScroller.autoScroll((-this.mFooterOffset) - this.mFooterHeight, this.mReleaseToLoadMoreToLoadingMoreScrollingDuration);
    }

    private void scrollReleaseToRefreshToRefreshing() {
        this.mAutoScroller.autoScroll(((int) this.mRefreshTriggerOffset) - this.mHeaderOffset, this.mReleaseToRefreshToRefreshingScrollingDuration);
    }

    private void scrollSwipingToLoadMoreToDefault() {
        this.mAutoScroller.autoScroll(-this.mFooterOffset, this.mSwipingToLoadMoreToDefaultScrollingDuration);
    }

    private void scrollSwipingToRefreshToDefault() {
        this.mAutoScroller.autoScroll(-this.mHeaderOffset, this.mSwipingToRefreshToDefaultScrollingDuration);
    }

    public boolean hasMask() {
        GetHasMaskListener getHasMaskListener = this.hasMaskListener;
        if (getHasMaskListener == null) {
            return false;
        }
        return getHasMaskListener.hasMask();
    }

    public void scrollLoadingMoreToDefault() {
        this.mAutoScroller.autoScroll(-this.mFooterOffset, this.mLoadMoreCompleteToDefaultScrollingDuration);
    }

    public void scrollRefreshingToDefault() {
        this.mAutoScroller.autoScroll(-this.mHeaderOffset, this.mRefreshCompleteToDefaultScrollingDuration);
    }

    public class AutoScroller implements Runnable {
        public CallbackRunnable _d_p;
        public boolean mAbort;
        public boolean mRunning;
        public Scroller mScroller;
        public int mmLastY;

        private void finish() {
            this.mmLastY = 0;
            this.mRunning = false;
            TimonTransmit.android_view_View_removeCallbacks(SwipeToLoadLayout.this, this);
            if (!this.mAbort) {
                SwipeToLoadLayout.this.autoScrollFinished();
            }
        }

        public void abortIfRunning() {
            if (this.mRunning) {
                if (!this.mScroller.isFinished()) {
                    this.mAbort = true;
                    this.mScroller.forceFinished(true);
                }
                finish();
                this.mAbort = false;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            if (this.mScroller.computeScrollOffset() && !this.mScroller.isFinished()) {
                z = false;
            } else {
                z = true;
            }
            int currY = this.mScroller.getCurrY();
            int i = currY - this.mmLastY;
            if (z) {
                finish();
                return;
            }
            this.mmLastY = currY;
            SwipeToLoadLayout.this.autoScroll(i);
            TimonTransmit.android_view_View_post(SwipeToLoadLayout.this, this);
        }

        public AutoScroller() {
            this.mScroller = new Scroller(SwipeToLoadLayout.this.getContext());
        }

        public void autoScroll(int i, int i2) {
            TimonTransmit.android_view_View_removeCallbacks(SwipeToLoadLayout.this, this);
            this.mmLastY = 0;
            if (!this.mScroller.isFinished()) {
                this.mScroller.forceFinished(true);
            }
            this.mScroller.startScroll(0, 0, 0, i, i2);
            TimonTransmit.android_view_View_post(SwipeToLoadLayout.this, this);
            this.mRunning = true;
        }
    }

    private boolean onCheckCanLoadMore() {
        if (!this.mDisableRefresh && this.mLoadMoreEnabled && !canChildScrollDown() && this.mHasFooterView && this.mLoadMoreTriggerOffset > 0.0f) {
            return true;
        }
        return false;
    }

    private boolean onCheckCanRefresh() {
        boolean z;
        if (!this.mDisableRefresh && this.mRefreshEnabled && !canChildScrollUp() && this.mHasHeaderView && this.mRefreshTriggerOffset > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        BdpLogger.i("SwipeToLoadLayout", "onCheckCanRefresh: ", Boolean.valueOf(z));
        return z;
    }

    private void fixCurrentStatusLayout() {
        if (STATUS.isRefreshing(this.mStatus)) {
            int i = (int) (this.mRefreshTriggerOffset + 0.5f);
            this.mTargetOffset = i;
            this.mHeaderOffset = i;
            this.mFooterOffset = 0;
            layoutChildren();
            invalidate();
            return;
        }
        if (STATUS.isStatusDefault(this.mStatus)) {
            this.mTargetOffset = 0;
            this.mHeaderOffset = 0;
            this.mFooterOffset = 0;
            layoutChildren();
            invalidate();
            return;
        }
        if (!STATUS.isLoadingMore(this.mStatus)) {
            return;
        }
        int i2 = -((int) (this.mLoadMoreTriggerOffset + 0.5f));
        this.mTargetOffset = i2;
        this.mHeaderOffset = 0;
        this.mFooterOffset = i2;
        layoutChildren();
        invalidate();
    }

    private void onActivePointerUp() {
        if (!STATUS.isSwipingToRefresh(this.mStatus) && !STATUS.isRefreshing(this.mStatus)) {
            if (STATUS.isSwipingToLoadMore(this.mStatus)) {
                scrollSwipingToLoadMoreToDefault();
                return;
            }
            if (STATUS.isReleaseToRefresh(this.mStatus)) {
                this.mRefreshCallback.onFingerRelease();
                scrollReleaseToRefreshToRefreshing();
                return;
            } else {
                if (!STATUS.isReleaseToLoadMore(this.mStatus)) {
                    return;
                }
                this.mLoadMoreCallback.onFingerRelease();
                scrollReleaseToLoadMoreToLoadingMore();
                return;
            }
        }
        View view = this.mHeaderView;
        if (view != null && (view instanceof NewMiniappRefreshHeaderView)) {
            ((NewMiniappRefreshHeaderView) view).pauseAnimation();
        }
        scrollSwipingToRefreshToDefault();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        if (childCount == 0) {
            return;
        }
        if (childCount > 0 && childCount < 4) {
            this.mHeaderView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.np__res_0x7f0a5c0a);
            this.mTargetView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.np__res_0x7f0a5c0b);
            this.mFooterView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.np_);
            if (this.mTargetView == null) {
                return;
            }
            View view = this.mHeaderView;
            if (view != null && (view instanceof SwipeTrigger)) {
                view.setVisibility(8);
            }
            View view2 = this.mFooterView;
            if (view2 != null && (view2 instanceof SwipeTrigger)) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        throw new IllegalStateException("Children num must equal or less than 3");
    }

    public void autoScrollFinished() {
        int i = this.mStatus;
        if (STATUS.isReleaseToRefresh(i)) {
            setStatus(-3);
            fixCurrentStatusLayout();
            this.mRefreshCallback.onRefreshTrigger();
        } else if (STATUS.isRefreshing(this.mStatus)) {
            setStatus(0);
            fixCurrentStatusLayout();
            this.mRefreshCallback.onReset();
        } else if (STATUS.isSwipingToRefresh(this.mStatus)) {
            if (this.mAutoLoading) {
                this.mAutoLoading = false;
                setStatus(-3);
                fixCurrentStatusLayout();
                this.mRefreshCallback.onRefreshTrigger();
            } else {
                setStatus(0);
                fixCurrentStatusLayout();
                this.mRefreshCallback.onReset();
            }
        } else if (!STATUS.isStatusDefault(this.mStatus)) {
            if (STATUS.isSwipingToLoadMore(this.mStatus)) {
                if (this.mAutoLoading) {
                    this.mAutoLoading = false;
                    setStatus(3);
                    fixCurrentStatusLayout();
                    this.mLoadMoreCallback.onLoadMore();
                } else {
                    setStatus(0);
                    fixCurrentStatusLayout();
                    this.mLoadMoreCallback.onReset();
                }
            } else if (STATUS.isLoadingMore(this.mStatus)) {
                setStatus(0);
                fixCurrentStatusLayout();
                this.mLoadMoreCallback.onReset();
            } else if (STATUS.isReleaseToLoadMore(this.mStatus)) {
                setStatus(3);
                fixCurrentStatusLayout();
                this.mLoadMoreCallback.onLoadMore();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("illegal state: ");
                sb.append(STATUS.getStatus(this.mStatus));
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
        if (this.mDebug) {
            BdpLogger.i("SwipeToLoadLayout", STATUS.getStatus(i), " -> ", STATUS.getStatus(this.mStatus));
        }
    }

    private void layoutChildren() {
        View view;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingRight();
        int paddingBottom = getPaddingBottom();
        if (this.mTargetView == null) {
            return;
        }
        int iDip2px = DensityUtil.dip2px(getContext(), 18.0f);
        View view2 = this.mHeaderView;
        if (view2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int i8 = marginLayoutParams.leftMargin + paddingLeft;
            int i9 = this.mStyle;
            if (i9 != 0 && i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        i5 = ((marginLayoutParams.topMargin + paddingTop) - this.mHeaderHeight) - iDip2px;
                        i6 = this.mHeaderOffset;
                    } else {
                        i5 = ((marginLayoutParams.topMargin + paddingTop) - (this.mHeaderHeight / 2)) - (iDip2px / 2);
                        i6 = this.mHeaderOffset / 2;
                    }
                } else {
                    i7 = paddingTop + marginLayoutParams.topMargin;
                    view2.layout(i8, i7, view2.getMeasuredWidth() + i8, view2.getMeasuredHeight() + i7);
                }
            } else {
                i5 = ((marginLayoutParams.topMargin + paddingTop) - this.mHeaderHeight) - iDip2px;
                i6 = this.mHeaderOffset;
            }
            i7 = i5 + i6;
            view2.layout(i8, i7, view2.getMeasuredWidth() + i8, view2.getMeasuredHeight() + i7);
        }
        View view3 = this.mTargetView;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            int i10 = marginLayoutParams2.leftMargin + paddingLeft;
            int i11 = this.mStyle;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2 || i11 != 3) {
                        paddingTop += marginLayoutParams2.topMargin;
                        i4 = this.mTargetOffset;
                    } else {
                        paddingTop += marginLayoutParams2.topMargin;
                        i4 = this.mTargetOffset;
                    }
                } else {
                    i4 = marginLayoutParams2.topMargin;
                }
            } else {
                paddingTop += marginLayoutParams2.topMargin;
                i4 = this.mTargetOffset;
            }
            int i12 = paddingTop + i4;
            view3.layout(i10, i12, view3.getMeasuredWidth() + i10, view3.getMeasuredHeight() + i12);
        }
        View view4 = this.mFooterView;
        if (view4 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view4.getLayoutParams();
            int i13 = paddingLeft + marginLayoutParams3.leftMargin;
            int i14 = this.mStyle;
            if (i14 != 0 && i14 != 1) {
                if (i14 != 2) {
                    if (i14 != 3) {
                        i = ((measuredHeight - paddingBottom) - marginLayoutParams3.bottomMargin) + this.mFooterHeight;
                        i2 = this.mFooterOffset;
                    } else {
                        i = ((measuredHeight - paddingBottom) - marginLayoutParams3.bottomMargin) + (this.mFooterHeight / 2);
                        i2 = this.mFooterOffset / 2;
                    }
                } else {
                    i3 = (measuredHeight - paddingBottom) - marginLayoutParams3.bottomMargin;
                    view4.layout(i13, i3 - view4.getMeasuredHeight(), view4.getMeasuredWidth() + i13, i3);
                }
            } else {
                i = ((measuredHeight - paddingBottom) - marginLayoutParams3.bottomMargin) + this.mFooterHeight;
                i2 = this.mFooterOffset;
            }
            i3 = i + i2;
            view4.layout(i13, i3 - view4.getMeasuredHeight(), view4.getMeasuredWidth() + i13, i3);
        }
        int i15 = this.mStyle;
        if (i15 != 0 && i15 != 1) {
            if ((i15 == 2 || i15 == 3) && (view = this.mTargetView) != null) {
                view.bringToFront();
                return;
            }
            return;
        }
        View view5 = this.mHeaderView;
        if (view5 != null) {
            view5.bringToFront();
        }
        View view6 = this.mFooterView;
        if (view6 == null) {
            return;
        }
        view6.bringToFront();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }
    }

    public void setDebug(boolean z) {
        this.mDebug = z;
    }

    public void setDefaultToLoadingMoreScrollingDuration(int i) {
        this.mDefaultToLoadingMoreScrollingDuration = i;
    }

    public void setDefaultToRefreshingScrollingDuration(int i) {
        this.mDefaultToRefreshingScrollingDuration = i;
    }

    public void setDisableRefresh(boolean z) {
        this.mDisableRefresh = z;
    }

    public void setDisableScroll(boolean z) {
        this.disableScroll = z;
    }

    public void setDragRatio(float f) {
        this.mDragRatio = f;
    }

    public void setGetHasMaskListener(GetHasMaskListener getHasMaskListener) {
        this.hasMaskListener = getHasMaskListener;
    }

    public void setLoadMoreCompleteDelayDuration(int i) {
        this.mLoadMoreCompleteDelayDuration = i;
    }

    public void setLoadMoreCompleteToDefaultScrollingDuration(int i) {
        this.mLoadMoreCompleteToDefaultScrollingDuration = i;
    }

    public void setLoadMoreEnabled(boolean z) {
        this.mLoadMoreEnabled = z;
    }

    public void setLoadMoreFinalDragOffset(int i) {
        this.mLoadMoreFinalDragOffset = i;
    }

    public void setLoadMoreTriggerOffset(int i) {
        this.mLoadMoreTriggerOffset = i;
    }

    public void setOnLoadMoreListener(OnLoadMoreListener onLoadMoreListener) {
        this.mLoadMoreListener = onLoadMoreListener;
    }

    public void setOnRefreshListener(OnRefreshListener onRefreshListener) {
        this.mRefreshListener = onRefreshListener;
    }

    public void setRefreshCompleteDelayDuration(int i) {
        this.mRefreshCompleteDelayDuration = i;
    }

    public void setRefreshCompleteToDefaultScrollingDuration(int i) {
        this.mRefreshCompleteToDefaultScrollingDuration = i;
    }

    public void setRefreshEnabled(boolean z) {
        this.mRefreshEnabled = z;
    }

    public void setRefreshFinalDragOffset(int i) {
        this.mRefreshFinalDragOffset = i;
    }

    public void setRefreshTriggerOffset(int i) {
        this.mRefreshTriggerOffset = i;
    }

    public void setReleaseToLoadingMoreScrollingDuration(int i) {
        this.mReleaseToLoadMoreToLoadingMoreScrollingDuration = i;
    }

    public void setReleaseToRefreshingScrollingDuration(int i) {
        this.mReleaseToRefreshToRefreshingScrollingDuration = i;
    }

    public void setScrollTop(boolean z) {
        this.mIsScrollTop = z;
    }

    public void setSwipingToLoadMoreToDefaultScrollingDuration(int i) {
        this.mSwipingToLoadMoreToDefaultScrollingDuration = i;
    }

    public void setSwipingToRefreshToDefaultScrollingDuration(int i) {
        this.mSwipingToRefreshToDefaultScrollingDuration = i;
    }

    public void updateOffset(int i) {
        this.mTargetOffset = i;
    }

    public SwipeToLoadLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.mTargetView.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.mTargetView.canScrollVertically(i);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setSwipeStyle(int i) {
        this.mStyle = i;
        requestLayout();
    }

    private void setStatus(int i) {
        this.mStatus = i;
        if (this.mDebug) {
            STATUS.printStatus(i);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static final class STATUS {
        public static String getStatus(int i) {
            switch (i) {
                case DownloadStatus.CANCELED /* -4 */:
                    return "status_refresh_returning";
                case -3:
                    return "status_refreshing";
                case -2:
                    return "status_release_to_refresh";
                case -1:
                    return "status_swiping_to_refresh";
                case 0:
                    return "status_default";
                case 1:
                    return "status_swiping_to_load_more";
                case 2:
                    return "status_release_to_load_more";
                case 3:
                    return "status_loading_more";
                case 4:
                    return "status_load_more_returning";
                default:
                    return "status_illegal!";
            }
        }

        public static boolean isLoadMoreStatus(int i) {
            return i > 0;
        }

        public static boolean isLoadingMore(int i) {
            return i == 3;
        }

        public static boolean isRefreshStatus(int i) {
            return i < 0;
        }

        public static boolean isRefreshing(int i) {
            return i == -3;
        }

        public static boolean isReleaseToLoadMore(int i) {
            return i == 2;
        }

        public static boolean isReleaseToRefresh(int i) {
            return i == -2;
        }

        public static boolean isStatusDefault(int i) {
            return i == 0;
        }

        public static boolean isSwipingToLoadMore(int i) {
            return i == 1;
        }

        public static boolean isSwipingToRefresh(int i) {
            return i == -1;
        }

        public static void printStatus(int i) {
            BdpLogger.i("SwipeToLoadLayout", "printStatus:", getStatus(i));
        }
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int i;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.mActivePointerId) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 1 || actionMasked == 3) {
            onActivePointerUp();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setLoadMoreFooterView(View view) {
        if (view instanceof SwipeLoadMoreTrigger) {
            View view2 = this.mFooterView;
            if (view2 != null && view2 != view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
            }
            if (this.mFooterView != view) {
                this.mFooterView = view;
                addView(view);
                return;
            }
            return;
        }
        BdpLogger.e("SwipeToLoadLayout", "Load more footer view must be an implement of SwipeLoadTrigger");
    }

    public void setLoadingMore(boolean z) {
        if (isLoadMoreEnabled() && this.mFooterView != null) {
            this.mAutoLoading = z;
            if (z) {
                if (STATUS.isStatusDefault(this.mStatus)) {
                    setStatus(1);
                    scrollDefaultToLoadingMore();
                    return;
                }
                return;
            }
            if (!STATUS.isLoadingMore(this.mStatus)) {
                return;
            }
            this.mLoadMoreCallback.onRefreshComplete();
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: com.tt.miniapp.view.refresh.SwipeToLoadLayout.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SwipeToLoadLayout.this.scrollLoadingMoreToDefault();
                }
            }, this.mLoadMoreCompleteDelayDuration);
        }
    }

    public void setRefreshHeaderView(View view) {
        if (view instanceof SwipeRefreshTrigger) {
            View view2 = this.mHeaderView;
            if (view2 != null && view2 != view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
            }
            if (this.mHeaderView != view) {
                this.mHeaderView = view;
                addView(view);
                return;
            }
            return;
        }
        BdpLogger.e("SwipeToLoadLayout", "Refresh header view must be an implement of SwipeRefreshTrigger");
    }

    public void setRefreshing(boolean z) {
        if (isRefreshEnabled() && this.mHeaderView != null) {
            this.mAutoLoading = z;
            if (z) {
                if (STATUS.isStatusDefault(this.mStatus)) {
                    setStatus(-1);
                    scrollDefaultToRefreshing();
                    return;
                }
                return;
            }
            if (!STATUS.isRefreshing(this.mStatus)) {
                return;
            }
            this.mRefreshCallback.onRefreshComplete();
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: com.tt.miniapp.view.refresh.SwipeToLoadLayout.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    View view = SwipeToLoadLayout.this.mHeaderView;
                    if (view != null && (view instanceof NewMiniappRefreshHeaderView)) {
                        ((NewMiniappRefreshHeaderView) view).pauseAnimation();
                    }
                    SwipeToLoadLayout.this.scrollRefreshingToDefault();
                }
            }, this.mRefreshCompleteDelayDuration);
        }
    }

    private void fingerScroll(float f) {
        float f2 = f * this.mDragRatio;
        int i = this.mTargetOffset;
        float f3 = i + f2;
        if ((f3 > 0.0f && i < 0) || (f3 < 0.0f && i > 0)) {
            f2 = -i;
        }
        float f4 = this.mRefreshFinalDragOffset;
        if (f4 >= this.mRefreshTriggerOffset && f3 > f4) {
            f2 = f4 - i;
        } else {
            float f5 = this.mLoadMoreFinalDragOffset;
            if (f5 >= this.mLoadMoreTriggerOffset && (-f3) > f5) {
                f2 = (-f5) - i;
            }
        }
        if (STATUS.isRefreshStatus(this.mStatus)) {
            this.mRefreshCallback.onFingerMove(this.mTargetOffset, false, false);
        } else if (STATUS.isLoadMoreStatus(this.mStatus)) {
            this.mLoadMoreCallback.onFingerMove(this.mTargetOffset, false, false);
        }
        updateScroll(f2);
    }

    private void updateScroll(float f) {
        if (f == 0.0f) {
            return;
        }
        this.mTargetOffset = (int) (this.mTargetOffset + f);
        if (STATUS.isRefreshStatus(this.mStatus)) {
            this.mHeaderOffset = this.mTargetOffset;
            this.mFooterOffset = 0;
        } else if (STATUS.isLoadMoreStatus(this.mStatus)) {
            this.mFooterOffset = this.mTargetOffset;
            this.mHeaderOffset = 0;
        }
        if (this.mDebug) {
            BdpLogger.i("SwipeToLoadLayout", "mTargetOffset = ", Integer.valueOf(this.mTargetOffset));
        }
        layoutChildren();
        invalidate();
    }

    public void autoScroll(float f) {
        if (STATUS.isSwipingToRefresh(this.mStatus) || STATUS.isReleaseToRefresh(this.mStatus)) {
            this.mRefreshCallback.onFingerMove(this.mTargetOffset, false, true);
        } else if (STATUS.isRefreshing(this.mStatus)) {
            this.mRefreshCallback.onFingerMove(this.mTargetOffset, true, true);
        } else if (STATUS.isSwipingToLoadMore(this.mStatus) || STATUS.isReleaseToLoadMore(this.mStatus)) {
            this.mLoadMoreCallback.onFingerMove(this.mTargetOffset, false, true);
        } else if (STATUS.isLoadingMore(this.mStatus)) {
            this.mLoadMoreCallback.onFingerMove(this.mTargetOffset, true, true);
        }
        updateScroll(f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        if (onCheckCanLoadMore() != false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean com_tt_miniapp_view_refresh_SwipeToLoadLayout__onInterceptTouchEvent$___twin___(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.refresh.SwipeToLoadLayout.com_tt_miniapp_view_refresh_SwipeToLoadLayout__onInterceptTouchEvent$___twin___(android.view.MotionEvent):boolean");
    }

    public boolean com_tt_miniapp_view_refresh_SwipeToLoadLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        GetHasMaskListener getHasMaskListener = this.hasMaskListener;
        if (getHasMaskListener != null && getHasMaskListener.hasMask()) {
            return false;
        }
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                onSecondaryPointerUp(motionEvent);
                                float motionEventY = getMotionEventY(motionEvent, this.mActivePointerId);
                                this.mLastY = motionEventY;
                                this.mInitDownY = motionEventY;
                                float motionEventX = getMotionEventX(motionEvent, this.mActivePointerId);
                                this.mLastX = motionEventX;
                                this.mInitDownX = motionEventX;
                            }
                        } else {
                            int pointerId = MotionEventCompat.getPointerId(motionEvent, MotionEventCompat.getActionIndex(motionEvent));
                            if (pointerId != -1) {
                                this.mActivePointerId = pointerId;
                            }
                            float motionEventY2 = getMotionEventY(motionEvent, this.mActivePointerId);
                            this.mLastY = motionEventY2;
                            this.mInitDownY = motionEventY2;
                            float motionEventX2 = getMotionEventX(motionEvent, this.mActivePointerId);
                            this.mLastX = motionEventX2;
                            this.mInitDownX = motionEventX2;
                        }
                    }
                    return super.onTouchEvent(motionEvent);
                }
                if (this.disableScroll && motionEvent.getAction() == 2) {
                    return true;
                }
                float motionEventY3 = getMotionEventY(motionEvent, this.mActivePointerId);
                float motionEventX3 = getMotionEventX(motionEvent, this.mActivePointerId);
                float f = motionEventY3 - this.mLastY;
                float f2 = motionEventX3 - this.mLastX;
                this.mLastY = motionEventY3;
                this.mLastX = motionEventX3;
                if (Math.abs(f2) > Math.abs(f) && Math.abs(f2) > this.mTouchSlop) {
                    return false;
                }
                if (STATUS.isStatusDefault(this.mStatus)) {
                    if (f > 0.0f && onCheckCanRefresh()) {
                        this.mRefreshCallback.onPageRefresh();
                        setStatus(-1);
                    } else if (f < 0.0f && onCheckCanLoadMore()) {
                        this.mLoadMoreCallback.onPageRefresh();
                        setStatus(1);
                    }
                } else if (STATUS.isRefreshStatus(this.mStatus)) {
                    if (this.mTargetOffset <= 0) {
                        setStatus(0);
                        fixCurrentStatusLayout();
                        return false;
                    }
                } else if (STATUS.isLoadMoreStatus(this.mStatus) && this.mTargetOffset >= 0) {
                    setStatus(0);
                    fixCurrentStatusLayout();
                    return false;
                }
                if (STATUS.isRefreshStatus(this.mStatus)) {
                    if (!STATUS.isSwipingToRefresh(this.mStatus) && !STATUS.isReleaseToRefresh(this.mStatus)) {
                        if (STATUS.isRefreshing(this.mStatus)) {
                            View view = this.mHeaderView;
                            if (view != null && (view instanceof NewMiniappRefreshHeaderView)) {
                                ((NewMiniappRefreshHeaderView) view).pauseAnimation();
                            }
                            fingerScroll(f);
                        }
                    } else {
                        if (this.mTargetOffset >= this.mRefreshTriggerOffset) {
                            setStatus(-2);
                        } else {
                            setStatus(-1);
                        }
                        fingerScroll(f);
                        return true;
                    }
                } else if (STATUS.isLoadMoreStatus(this.mStatus) && (STATUS.isSwipingToLoadMore(this.mStatus) || STATUS.isReleaseToLoadMore(this.mStatus))) {
                    if ((-this.mTargetOffset) >= this.mLoadMoreTriggerOffset) {
                        setStatus(2);
                    } else {
                        setStatus(1);
                    }
                    fingerScroll(f);
                    return true;
                }
                return true;
            }
            if (this.mInterceptedMoveEvent) {
                this.mTargetView.onTouchEvent(motionEvent);
                this.mInterceptedMoveEvent = false;
            }
            this.mDisableRefresh = false;
            if (this.mActivePointerId == -1) {
                return false;
            }
            this.mActivePointerId = -1;
            return super.onTouchEvent(motionEvent);
        }
        this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, 0);
        return true;
    }

    public SwipeToLoadLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private float getMotionEventX(MotionEvent motionEvent, int i) {
        int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return MotionEventCompat.getX(motionEvent, iFindPointerIndex);
    }

    private float getMotionEventY(MotionEvent motionEvent, int i) {
        int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return MotionEventCompat.getY(motionEvent, iFindPointerIndex);
    }

    public static boolean com_tt_miniapp_view_refresh_SwipeToLoadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(SwipeToLoadLayout swipeToLoadLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeToLoadLayout.com_tt_miniapp_view_refresh_SwipeToLoadLayout__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, swipeToLoadLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.ref.SwipeToLoadLayout", "com_tt_miniapp_view_refresh_SwipeToLoadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_tt_miniapp_view_refresh_SwipeToLoadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SwipeToLoadLayout swipeToLoadLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeToLoadLayout.com_tt_miniapp_view_refresh_SwipeToLoadLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, swipeToLoadLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.ref.SwipeToLoadLayout", "com_tt_miniapp_view_refresh_SwipeToLoadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View view = this.mHeaderView;
        if (view != null) {
            measureChildWithMargins(view, i, 0, i2, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int measuredHeight = view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            this.mHeaderHeight = measuredHeight;
            if (this.mRefreshTriggerOffset < measuredHeight) {
                this.mRefreshTriggerOffset = measuredHeight;
            }
        }
        View view2 = this.mTargetView;
        if (view2 != null && view2.getLayoutParams() != null) {
            measureChildWithMargins(view2, i, 0, i2, 0);
        }
        View view3 = this.mFooterView;
        if (view3 != null) {
            measureChildWithMargins(view3, i, 0, i2, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            int measuredHeight2 = view3.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            this.mFooterHeight = measuredHeight2;
            if (this.mLoadMoreTriggerOffset < measuredHeight2) {
                this.mLoadMoreTriggerOffset = measuredHeight2;
            }
        }
    }

    public SwipeToLoadLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDragRatio = 0.5f;
        this.mRefreshEnabled = true;
        this.mLoadMoreEnabled = true;
        this.mSwipingToRefreshToDefaultScrollingDuration = CameraPositionSearchWaitTime.DEFAULT;
        this.mReleaseToRefreshToRefreshingScrollingDuration = CameraPositionSearchWaitTime.DEFAULT;
        this.mRefreshCompleteDelayDuration = 300;
        this.mRefreshCompleteToDefaultScrollingDuration = LivePhotoEditExperiments.DEFAULT;
        this.mDefaultToRefreshingScrollingDuration = LivePhotoEditExperiments.DEFAULT;
        this.mReleaseToLoadMoreToLoadingMoreScrollingDuration = CameraPositionSearchWaitTime.DEFAULT;
        this.mLoadMoreCompleteDelayDuration = 300;
        this.mLoadMoreCompleteToDefaultScrollingDuration = 300;
        this.mSwipingToLoadMoreToDefaultScrollingDuration = CameraPositionSearchWaitTime.DEFAULT;
        this.mDefaultToLoadingMoreScrollingDuration = 300;
        this.mIsScrollTop = true;
        this.mRefreshCallback = new RefreshCallback() { // from class: com.tt.miniapp.view.refresh.SwipeToLoadLayout.3
            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onRefreshComplete() {
                KeyEvent.Callback callback = SwipeToLoadLayout.this.mHeaderView;
                if (callback != null && (callback instanceof SwipeTrigger)) {
                    ((SwipeTrigger) callback).onRefreshComplete();
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onFingerRelease() {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                View view = swipeToLoadLayout.mHeaderView;
                if (view != null && (view instanceof SwipeTrigger) && STATUS.isReleaseToRefresh(swipeToLoadLayout.mStatus)) {
                    ((SwipeTrigger) SwipeToLoadLayout.this.mHeaderView).onFingerRelease();
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onPageRefresh() {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                View view = swipeToLoadLayout.mHeaderView;
                if (view != null && (view instanceof SwipeTrigger) && STATUS.isStatusDefault(swipeToLoadLayout.mStatus)) {
                    SwipeToLoadLayout.this.mHeaderView.setVisibility(0);
                    ((SwipeTrigger) SwipeToLoadLayout.this.mHeaderView).onPageRefresh();
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeRefreshTrigger
            public void onRefreshTrigger() {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                if (swipeToLoadLayout.mHeaderView != null && STATUS.isRefreshing(swipeToLoadLayout.mStatus)) {
                    KeyEvent.Callback callback = SwipeToLoadLayout.this.mHeaderView;
                    if (callback instanceof SwipeRefreshTrigger) {
                        ((SwipeRefreshTrigger) callback).onRefreshTrigger();
                    }
                    OnRefreshListener onRefreshListener = SwipeToLoadLayout.this.mRefreshListener;
                    if (onRefreshListener != null) {
                        onRefreshListener.onRefresh();
                    }
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onReset() {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                View view = swipeToLoadLayout.mHeaderView;
                if (view != null && (view instanceof SwipeTrigger) && STATUS.isStatusDefault(swipeToLoadLayout.mStatus)) {
                    ((SwipeTrigger) SwipeToLoadLayout.this.mHeaderView).onReset();
                    SwipeToLoadLayout.this.mHeaderView.setVisibility(8);
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onFingerMove(int i2, boolean z, boolean z2) {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                View view = swipeToLoadLayout.mHeaderView;
                if (view != null && (view instanceof SwipeTrigger) && STATUS.isRefreshStatus(swipeToLoadLayout.mStatus)) {
                    if (SwipeToLoadLayout.this.mHeaderView.getVisibility() != 0) {
                        SwipeToLoadLayout.this.mHeaderView.setVisibility(0);
                    }
                    ((SwipeTrigger) SwipeToLoadLayout.this.mHeaderView).onFingerMove(i2, z, z2);
                }
            }
        };
        this.mLoadMoreCallback = new LoadMoreCallback() { // from class: com.tt.miniapp.view.refresh.SwipeToLoadLayout.4
            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onRefreshComplete() {
                KeyEvent.Callback callback = SwipeToLoadLayout.this.mFooterView;
                if (callback != null && (callback instanceof SwipeTrigger)) {
                    ((SwipeTrigger) callback).onRefreshComplete();
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onFingerRelease() {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                View view = swipeToLoadLayout.mFooterView;
                if (view != null && (view instanceof SwipeTrigger) && STATUS.isReleaseToLoadMore(swipeToLoadLayout.mStatus)) {
                    ((SwipeTrigger) SwipeToLoadLayout.this.mFooterView).onFingerRelease();
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeLoadMoreTrigger
            public void onLoadMore() {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                if (swipeToLoadLayout.mFooterView != null && STATUS.isLoadingMore(swipeToLoadLayout.mStatus)) {
                    KeyEvent.Callback callback = SwipeToLoadLayout.this.mFooterView;
                    if (callback instanceof SwipeLoadMoreTrigger) {
                        ((SwipeLoadMoreTrigger) callback).onLoadMore();
                    }
                    OnLoadMoreListener onLoadMoreListener = SwipeToLoadLayout.this.mLoadMoreListener;
                    if (onLoadMoreListener != null) {
                        onLoadMoreListener.onLoadMore();
                    }
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onPageRefresh() {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                View view = swipeToLoadLayout.mFooterView;
                if (view != null && (view instanceof SwipeTrigger) && STATUS.isStatusDefault(swipeToLoadLayout.mStatus)) {
                    SwipeToLoadLayout.this.mFooterView.setVisibility(0);
                    ((SwipeTrigger) SwipeToLoadLayout.this.mFooterView).onPageRefresh();
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onReset() {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                View view = swipeToLoadLayout.mFooterView;
                if (view != null && (view instanceof SwipeTrigger) && STATUS.isStatusDefault(swipeToLoadLayout.mStatus)) {
                    ((SwipeTrigger) SwipeToLoadLayout.this.mFooterView).onReset();
                    SwipeToLoadLayout.this.mFooterView.setVisibility(8);
                }
            }

            @Override // com.tt.miniapp.view.refresh.SwipeTrigger
            public void onFingerMove(int i2, boolean z, boolean z2) {
                SwipeToLoadLayout swipeToLoadLayout = SwipeToLoadLayout.this;
                View view = swipeToLoadLayout.mFooterView;
                if (view != null && (view instanceof SwipeTrigger) && STATUS.isLoadMoreStatus(swipeToLoadLayout.mStatus)) {
                    if (SwipeToLoadLayout.this.mFooterView.getVisibility() != 0) {
                        SwipeToLoadLayout.this.mFooterView.setVisibility(0);
                    }
                    ((SwipeTrigger) SwipeToLoadLayout.this.mFooterView).onFingerMove(i2, z, z2);
                }
            }
        };
        this.hasMaskListener = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040905, R.attr.__res_0x7f040de2, R.attr.__res_0x7f040de3, R.attr.__res_0x7f040de4, R.attr.__res_0x7f040de8, R.attr.__res_0x7f040de9, R.attr.__res_0x7f040dea, R.attr.__res_0x7f040deb, R.attr.__res_0x7f040dec, R.attr.__res_0x7f040df1, R.attr.__res_0x7f040df2, R.attr.__res_0x7f040df3, R.attr.__res_0x7f040df4, R.attr.__res_0x7f040df5, R.attr.__res_0x7f040df6, R.attr.__res_0x7f040df7, R.attr.__res_0x7f040df8, R.attr.__res_0x7f040df9}, i, 0);
        try {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 11) {
                    setRefreshEnabled(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == 6) {
                    setLoadMoreEnabled(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == 0) {
                    setSwipeStyle(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 3) {
                    setDragRatio(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 12) {
                    setRefreshFinalDragOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0));
                } else if (index == 7) {
                    setLoadMoreFinalDragOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0));
                } else if (index == 13) {
                    setRefreshTriggerOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0));
                } else if (index == 8) {
                    setLoadMoreTriggerOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0));
                } else if (index == 17) {
                    setSwipingToRefreshToDefaultScrollingDuration(typedArrayObtainStyledAttributes.getInt(index, CameraPositionSearchWaitTime.DEFAULT));
                } else if (index == 15) {
                    setReleaseToRefreshingScrollingDuration(typedArrayObtainStyledAttributes.getInt(index, CameraPositionSearchWaitTime.DEFAULT));
                } else if (index == 9) {
                    setRefreshCompleteDelayDuration(typedArrayObtainStyledAttributes.getInt(index, 300));
                } else if (index == 10) {
                    setRefreshCompleteToDefaultScrollingDuration(typedArrayObtainStyledAttributes.getInt(index, LivePhotoEditExperiments.DEFAULT));
                } else if (index == 2) {
                    setDefaultToRefreshingScrollingDuration(typedArrayObtainStyledAttributes.getInt(index, LivePhotoEditExperiments.DEFAULT));
                } else if (index == 16) {
                    setSwipingToLoadMoreToDefaultScrollingDuration(typedArrayObtainStyledAttributes.getInt(index, CameraPositionSearchWaitTime.DEFAULT));
                } else if (index == 14) {
                    setReleaseToLoadingMoreScrollingDuration(typedArrayObtainStyledAttributes.getInt(index, CameraPositionSearchWaitTime.DEFAULT));
                } else if (index == 4) {
                    setLoadMoreCompleteDelayDuration(typedArrayObtainStyledAttributes.getInt(index, 300));
                } else if (index == 5) {
                    setLoadMoreCompleteToDefaultScrollingDuration(typedArrayObtainStyledAttributes.getInt(index, 300));
                } else if (index == 1) {
                    setDefaultToLoadingMoreScrollingDuration(typedArrayObtainStyledAttributes.getInt(index, 300));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            this.mAutoScroller = new AutoScroller();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        layoutChildren();
        boolean z3 = true;
        if (this.mHeaderView != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mHasHeaderView = z2;
        if (this.mFooterView == null) {
            z3 = false;
        }
        this.mHasFooterView = z3;
    }
}
