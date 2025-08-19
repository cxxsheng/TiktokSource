package com.bytedance.android.livesdk.widget.pager;

import X.AbstractC2287521EYx;
import X.C2288891Ebk;
import X.C2288901Ebl;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes46.dex */
public class GridPagerSnapHelper extends SnapHelper {
    public int LIZLLL = 1;
    public int LJ = 1;
    public final int LJFF = 5;
    public C2288901Ebl LJI;
    public C2288891Ebk LJII;

    public GridPagerSnapHelper setColumn(int i) {
        if (this.LJ > 0) {
            this.LJ = i;
            return this;
        }
        throw new IllegalArgumentException("column must be greater than zero");
    }

    public GridPagerSnapHelper setRow(int i) {
        if (this.LIZLLL > 0) {
            this.LIZLLL = i;
            return this;
        }
        throw new IllegalArgumentException("row must be greater than zero");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Ebk] */
    public final AbstractC2287521EYx LIZLLL(final RecyclerView.LayoutManager layoutManager) {
        C2288891Ebk c2288891Ebk = this.LJII;
        if (c2288891Ebk == null || c2288891Ebk.LIZ != layoutManager) {
            this.LJII = new AbstractC2287521EYx(layoutManager) { // from class: X.1Ebk
                @Override // X.AbstractC2287521EYx
                public final int LIZLLL() {
                    return this.LIZ.getWidth();
                }

                @Override // X.AbstractC2287521EYx
                public final int LJ() {
                    return this.LIZ.getPaddingLeft();
                }

                @Override // X.AbstractC2287521EYx
                public final int LJFF() {
                    return (this.LIZ.getWidth() - this.LIZ.getPaddingLeft()) - this.LIZ.getPaddingRight();
                }

                @Override // X.AbstractC2287521EYx
                public final int LIZ(View view) {
                    return this.LIZ.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
                }

                @Override // X.AbstractC2287521EYx
                public final int LIZJ(View view) {
                    return this.LIZ.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
                }

                @Override // X.AbstractC2287521EYx
                public final int LIZIZ(View view) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    return this.LIZ.getDecoratedMeasuredWidth(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
            };
        }
        return this.LJII;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Ebl] */
    public final AbstractC2287521EYx LJ(final RecyclerView.LayoutManager layoutManager) {
        C2288901Ebl c2288901Ebl = this.LJI;
        if (c2288901Ebl == null || c2288901Ebl.LIZ != layoutManager) {
            this.LJI = new AbstractC2287521EYx(layoutManager) { // from class: X.1Ebl
                @Override // X.AbstractC2287521EYx
                public final int LIZLLL() {
                    return this.LIZ.getHeight();
                }

                @Override // X.AbstractC2287521EYx
                public final int LJ() {
                    return this.LIZ.getPaddingTop();
                }

                @Override // X.AbstractC2287521EYx
                public final int LJFF() {
                    return (this.LIZ.getHeight() - this.LIZ.getPaddingTop()) - this.LIZ.getPaddingBottom();
                }

                @Override // X.AbstractC2287521EYx
                public final int LIZ(View view) {
                    return this.LIZ.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
                }

                @Override // X.AbstractC2287521EYx
                public final int LIZJ(View view) {
                    return this.LIZ.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
                }

                @Override // X.AbstractC2287521EYx
                public final int LIZIZ(View view) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    return this.LIZ.getDecoratedMeasuredHeight(view) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                }
            };
        }
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdk.widget.pager.SnapHelper
    public final LinearSmoothScroller createSnapScroller(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider)) {
            return null;
        }
        final Context context = this.LIZ.getContext();
        return new LinearSmoothScroller(context) { // from class: X.1EYu
            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i) {
                return null;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i) {
                return Math.min(100, super.calculateTimeForScrolling(i));
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                GridPagerSnapHelper gridPagerSnapHelper = this.LIZ;
                int[] iArrCalculateDistanceToFinalSnap = gridPagerSnapHelper.calculateDistanceToFinalSnap(gridPagerSnapHelper.LIZ.getLayoutManager(), view);
                int i = iArrCalculateDistanceToFinalSnap[0];
                int i2 = iArrCalculateDistanceToFinalSnap[1];
                int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i), Math.abs(i2)));
                if (iCalculateTimeForDeceleration > 0) {
                    action.update(i, i2, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                }
            }
        };
    }

    @Override // com.bytedance.android.livesdk.widget.pager.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return LIZIZ(layoutManager, LJ(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return LIZIZ(layoutManager, LIZLLL(layoutManager));
        }
        return null;
    }

    public static View LIZJ(RecyclerView.LayoutManager layoutManager, AbstractC2287521EYx abstractC2287521EYx) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int i = UserPublishActiveness.INVALID_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int iLIZJ = abstractC2287521EYx.LIZJ(childAt);
            if (iLIZJ < i) {
                view = childAt;
                i = iLIZJ;
            }
        }
        return view;
    }

    @Override // com.bytedance.android.livesdk.widget.pager.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = LIZ(layoutManager, view, LIZLLL(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = LIZ(layoutManager, view, LJ(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public static View LIZIZ(RecyclerView.LayoutManager layoutManager, AbstractC2287521EYx abstractC2287521EYx) {
        int iLIZLLL;
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        if (layoutManager.getClipToPadding()) {
            iLIZLLL = abstractC2287521EYx.LJ() + (abstractC2287521EYx.LJFF() / 2);
        } else {
            iLIZLLL = abstractC2287521EYx.LIZLLL() / 2;
        }
        int i = UserPublishActiveness.INVALID_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int iAbs = Math.abs((abstractC2287521EYx.LIZJ(childAt) + (abstractC2287521EYx.LIZIZ(childAt) / 2)) - iLIZLLL);
            if (iAbs < i) {
                view = childAt;
                i = iAbs;
            }
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.widget.pager.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        View viewLIZJ;
        int position;
        boolean z;
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        if (layoutManager.canScrollVertically()) {
            viewLIZJ = LIZJ(layoutManager, LJ(layoutManager));
        } else {
            if (layoutManager.canScrollHorizontally()) {
                viewLIZJ = LIZJ(layoutManager, LIZLLL(layoutManager));
            }
            return -1;
        }
        if (viewLIZJ == null || (position = layoutManager.getPosition(viewLIZJ)) == -1) {
            return -1;
        }
        boolean z2 = false;
        if (!layoutManager.canScrollHorizontally() ? i2 > 0 : i > 0) {
            z = true;
        } else {
            z = false;
        }
        if ((layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) && (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) != null && (pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f)) {
            z2 = true;
        }
        int i3 = this.LIZLLL;
        int i4 = this.LJ;
        int i5 = position / (i3 * i4);
        int i6 = i3 * i4;
        int i7 = i5 * i6;
        if (z2) {
            if (z) {
                return i7 - i6;
            }
            return i7;
        }
        int i8 = i7 + i6;
        if (z) {
            return i8;
        }
        return i8 - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ(androidx.recyclerview.widget.RecyclerView.LayoutManager r8, android.view.View r9, X.AbstractC2287521EYx r10) {
        /*
            r7 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r7.LIZ
            android.content.Context r2 = r0.getContext()
            r6 = 0
            if (r2 == 0) goto L67
            android.content.res.Resources r0 = r2.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            java.util.Locale r0 = r0.locale
            java.lang.String r1 = r0.getLanguage()
            java.lang.String r0 = "ar"
            boolean r0 = r1.equals(r0)
            r5 = 1
            if (r0 != 0) goto L2e
            android.content.res.Resources r0 = r2.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.getLayoutDirection()
            if (r0 != r5) goto L67
        L2e:
            boolean r0 = r8.canScrollHorizontally()
            if (r0 == 0) goto L6a
            androidx.recyclerview.widget.RecyclerView r0 = r7.LIZ
            int r4 = r0.getWidth()
            int r0 = r7.LJ
            int r4 = r4 / r0
            int r3 = r8.getPosition(r9)
            int r1 = r7.LIZLLL
            int r2 = r7.LJ
            int r0 = r1 * r2
            int r0 = r3 / r0
            int r2 = r2 * r1
            int r0 = r0 * r2
            if (r5 == 0) goto L5e
            int r3 = r3 - r0
            int r2 = r2 - r3
            int r2 = r2 / r1
            int r2 = r2 * r4
            int r1 = r10.LIZ(r9)
        L55:
            int r1 = r1 - r2
            int r0 = r7.LJFF
            if (r1 > r0) goto L5d
            int r0 = -r0
            if (r1 >= r0) goto L69
        L5d:
            return r1
        L5e:
            int r3 = r3 - r0
            int r3 = r3 / r1
            int r2 = r3 * r4
            int r1 = r10.LIZJ(r9)
            goto L55
        L67:
            r5 = 0
            goto L2e
        L69:
            return r6
        L6a:
            androidx.recyclerview.widget.RecyclerView r0 = r7.LIZ
            int r4 = r0.getHeight()
            int r0 = r7.LIZLLL
            int r4 = r4 / r0
            int r3 = r8.getPosition(r9)
            int r2 = r7.LIZLLL
            int r1 = r7.LJ
            int r0 = r2 * r1
            int r0 = r3 / r0
            int r2 = r2 * r1
            int r0 = r0 * r2
            if (r5 == 0) goto L94
            int r3 = r3 - r0
            int r2 = r2 - r3
            int r2 = r2 / r1
            int r2 = r2 * r4
            int r1 = r10.LIZ(r9)
        L8b:
            int r1 = r1 - r2
            int r0 = r7.LJFF
            if (r1 > r0) goto L93
            int r0 = -r0
            if (r1 >= r0) goto L9d
        L93:
            return r1
        L94:
            int r3 = r3 - r0
            int r3 = r3 / r1
            int r2 = r3 * r4
            int r1 = r10.LIZJ(r9)
            goto L8b
        L9d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper.LIZ(androidx.recyclerview.widget.RecyclerView$LayoutManager, android.view.View, X.1EYx):int");
    }
}
