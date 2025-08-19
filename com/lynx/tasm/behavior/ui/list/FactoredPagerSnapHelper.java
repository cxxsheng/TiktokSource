package com.lynx.tasm.behavior.ui.list;

import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes46.dex */
public class FactoredPagerSnapHelper extends PagerSnapHelper {
    public double mFactor = 0.5d;
    public OrientationHelper mHorizontalHelper;
    public int mOffset;
    public FactoredPagerHooks mPagerHooks;
    public RecyclerView mRecyclerView;
    public OrientationHelper mVerticalHelper;

    public interface FactoredPagerHooks {
        void willSnapTo(int i, int i2, int i3, int i4, int i5);
    }

    public void setPagerAlignFactor(double d) {
        this.mFactor = d;
    }

    public void setPagerAlignOffset(int i) {
        this.mOffset = i;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(RecyclerView recyclerView) {
        super.attachToRecyclerView(recyclerView);
        this.mRecyclerView = recyclerView;
    }

    private OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.mHorizontalHelper;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.mHorizontalHelper = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.mHorizontalHelper;
    }

    private OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.mVerticalHelper;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.mVerticalHelper = OrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.mVerticalHelper;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return findTargetView(layoutManager, getVerticalHelper(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return findTargetView(layoutManager, getHorizontalHelper(layoutManager));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = distanceToItem(layoutManager, view, getHorizontalHelper(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = distanceToItem(layoutManager, view, getVerticalHelper(layoutManager));
        } else {
            iArr[1] = 0;
        }
        if (this.mRecyclerView != null) {
            this.mPagerHooks.willSnapTo(layoutManager.getPosition(view), this.mRecyclerView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mRecyclerView), iArr[0], iArr[1]);
        }
        return iArr;
    }

    private View findTargetView(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        double end;
        int i;
        View view = null;
        if (this.mRecyclerView == null) {
            return null;
        }
        int childCount = layoutManager.getChildCount();
        if (childCount == 0) {
            this.mPagerHooks.willSnapTo(-1, this.mRecyclerView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mRecyclerView), this.mRecyclerView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mRecyclerView));
            return null;
        }
        if (layoutManager.getClipToPadding()) {
            end = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() * this.mFactor);
            i = this.mOffset;
        } else {
            end = orientationHelper.getEnd() * this.mFactor;
            i = this.mOffset;
        }
        int i2 = (int) (end + i);
        int i3 = UserPublishActiveness.INVALID_VALUE;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = layoutManager.getChildAt(i4);
            int iAbs = Math.abs(((int) ((orientationHelper.getDecoratedStart(childAt) + (orientationHelper.getDecoratedMeasurement(childAt) * this.mFactor)) + this.mOffset)) - i2);
            if (iAbs < i3) {
                view = childAt;
                i3 = iAbs;
            }
        }
        if (view == null) {
            this.mPagerHooks.willSnapTo(-1, this.mRecyclerView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mRecyclerView), this.mRecyclerView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.mRecyclerView));
        }
        return view;
    }

    private boolean isForwardFling(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        if (layoutManager.canScrollHorizontally()) {
            if (i >= 0) {
                return true;
            }
            return false;
        }
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    private int distanceToItem(RecyclerView.LayoutManager layoutManager, View view, OrientationHelper orientationHelper) {
        double end;
        int i;
        int decoratedStart = (int) (orientationHelper.getDecoratedStart(view) + (orientationHelper.getDecoratedMeasurement(view) * this.mFactor) + this.mOffset);
        if (layoutManager.getClipToPadding()) {
            end = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() * this.mFactor);
            i = this.mOffset;
        } else {
            end = orientationHelper.getEnd() * this.mFactor;
            i = this.mOffset;
        }
        return decoratedStart - ((int) (end + i));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[PHI: r2 r3
      0x0059: PHI (r2v3 android.view.View) = (r2v1 android.view.View), (r2v4 android.view.View) binds: [B:17:0x0051, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r3v3 int) = (r3v1 int), (r3v4 int) binds: [B:17:0x0051, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int findTargetSnapPosition(androidx.recyclerview.widget.RecyclerView.LayoutManager r19, int r20, int r21) {
        /*
            r18 = this;
            r10 = r18
            androidx.recyclerview.widget.RecyclerView r0 = r10.mRecyclerView
            r13 = -1
            if (r0 != 0) goto L8
            return r13
        L8:
            r12 = r19
            int r11 = r12.getItemCount()
            if (r11 != 0) goto L2e
            com.lynx.tasm.behavior.ui.list.FactoredPagerSnapHelper$FactoredPagerHooks r12 = r10.mPagerHooks
            androidx.recyclerview.widget.RecyclerView r0 = r10.mRecyclerView
            int r14 = r0.getScrollX()
            androidx.recyclerview.widget.RecyclerView r0 = r10.mRecyclerView
            int r15 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r0)
            androidx.recyclerview.widget.RecyclerView r0 = r10.mRecyclerView
            int r16 = r0.getScrollX()
            androidx.recyclerview.widget.RecyclerView r0 = r10.mRecyclerView
            int r17 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r0)
            r12.willSnapTo(r13, r14, r15, r16, r17)
            return r13
        L2e:
            boolean r0 = r12.canScrollVertically()
            if (r0 == 0) goto L60
            androidx.recyclerview.widget.OrientationHelper r9 = r10.getVerticalHelper(r12)
        L38:
            int r8 = r12.getChildCount()
            r7 = 0
            r6 = 0
            r5 = 0
            r4 = 2147483647(0x7fffffff, float:NaN)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r6
        L45:
            if (r5 >= r8) goto L65
            android.view.View r1 = r12.getChildAt(r5)
            if (r1 == 0) goto L5d
            int r0 = r10.distanceToItem(r12, r1, r9)
            if (r0 > 0) goto L59
            if (r0 <= r3) goto L57
            r2 = r1
            r3 = r0
        L57:
            if (r0 < 0) goto L5d
        L59:
            if (r0 >= r4) goto L5d
            r6 = r1
            r4 = r0
        L5d:
            int r5 = r5 + 1
            goto L45
        L60:
            androidx.recyclerview.widget.OrientationHelper r9 = r10.getHorizontalHelper(r12)
            goto L38
        L65:
            r0 = r21
            r1 = r20
            boolean r0 = r10.isForwardFling(r12, r1, r0)
            if (r0 == 0) goto L76
            if (r6 == 0) goto L7d
            int r0 = r12.getPosition(r6)
            return r0
        L76:
            if (r2 == 0) goto L7e
            int r0 = r12.getPosition(r2)
            return r0
        L7d:
            r6 = r2
        L7e:
            if (r6 != 0) goto L81
            return r13
        L81:
            int r1 = r12.getPosition(r6)
            if (r0 != 0) goto L8f
            r0 = -1
        L88:
            int r1 = r1 + r0
            if (r1 < 0) goto L8c
            r7 = r1
        L8c:
            if (r7 < r11) goto L91
            return r13
        L8f:
            r0 = 1
            goto L88
        L91:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.FactoredPagerSnapHelper.findTargetSnapPosition(androidx.recyclerview.widget.RecyclerView$LayoutManager, int, int):int");
    }
}
