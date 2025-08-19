package com.lynx.tasm.behavior.ui.list;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.lynx.tasm.base.LLog;

/* loaded from: classes46.dex */
public final class ListLayoutManager {

    public interface ListLayoutInfo {
        float getConsumedX();

        float getConsumedY();
    }

    public static int calculateFullSpanOffset(int i, int i2, int i3, int i4) {
        int i5 = i - i2;
        if (i5 <= 0) {
            return 0;
        }
        int i6 = i4 + i3;
        int i7 = i5 - i6;
        if (i7 >= 0) {
            return i3;
        }
        return i3 + ((int) (i7 * (i3 / i6)));
    }

    public static class ListGridLayoutManager extends GridLayoutManager implements ListLayoutInfo {
        public float mConsumedX;
        public float mConsumedY;
        public int mCrossAxisGap;
        public UIList mList;

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            return com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(this, i, recycler, state);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            return com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(this, i, recycler, state);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        @Override // com.lynx.tasm.behavior.ui.list.ListLayoutManager.ListLayoutInfo
        public float getConsumedX() {
            return this.mConsumedX;
        }

        @Override // com.lynx.tasm.behavior.ui.list.ListLayoutManager.ListLayoutInfo
        public float getConsumedY() {
            return this.mConsumedY;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            if (!this.mList.mEnableScroll) {
                return false;
            }
            return super.canScrollHorizontally();
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            if (!this.mList.mEnableScroll) {
                return false;
            }
            return super.canScrollVertically();
        }

        public void setCrossAxisGap(int i) {
            this.mCrossAxisGap = i;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            this.mList.onLayoutCompleted();
        }

        public int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListGridLayoutManager__scrollHorizontallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            float fScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
            this.mConsumedX = fScrollHorizontallyBy;
            this.mList.mListEventManager.onScrollBy(i, (int) fScrollHorizontallyBy);
            return (int) this.mConsumedX;
        }

        public int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListGridLayoutManager__scrollVerticallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            float fScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
            this.mConsumedY = fScrollVerticallyBy;
            this.mList.mListEventManager.onScrollBy(i, (int) fScrollVerticallyBy);
            return (int) this.mConsumedY;
        }

        public ListGridLayoutManager(Context context, int i, int i2, UIList uIList) {
            super(context, i);
            this.mCrossAxisGap = i2;
            this.mList = uIList;
        }

        public static int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(ListGridLayoutManager listGridLayoutManager, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return listGridLayoutManager.com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListGridLayoutManager__scrollHorizontallyBy$___twin___(i, recycler, state);
            } catch (NullPointerException unused) {
                return 0;
            }
        }

        public static int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(ListGridLayoutManager listGridLayoutManager, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return listGridLayoutManager.com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListGridLayoutManager__scrollVerticallyBy$___twin___(i, recycler, state);
            } catch (NullPointerException unused) {
                return 0;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
            if (1 == getOrientation()) {
                if (((GridLayoutManager.LayoutParams) view.getLayoutParams()).getSpanSize() != getSpanCount()) {
                    UIList uIList = this.mList;
                    if (!uIList.mEnableGapItemDecoration) {
                        i = ListLayoutManager.adjustLeftWithGap(uIList, getSpanCount(), this.mCrossAxisGap, i, i3);
                        i3 = view.getMeasuredWidth() + i;
                    }
                    super.layoutDecoratedWithMargins(view, i, i2, i3, i4);
                    return;
                }
                ListLayoutManager.layoutFullSpan(this, view, i2, i4, this.mList.mEnableGapItemDecoration);
                return;
            }
            super.layoutDecoratedWithMargins(view, i, i2, i3, i4);
        }
    }

    public static class ListLinearLayoutManager extends LinearLayoutManager implements ListLayoutInfo {
        public float mConsumedX;
        public float mConsumedY;
        public UIList mList;

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            return com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(this, i, recycler, state);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            return com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(this, i, recycler, state);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        @Override // com.lynx.tasm.behavior.ui.list.ListLayoutManager.ListLayoutInfo
        public float getConsumedX() {
            return this.mConsumedX;
        }

        @Override // com.lynx.tasm.behavior.ui.list.ListLayoutManager.ListLayoutInfo
        public float getConsumedY() {
            return this.mConsumedY;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            if (!this.mList.mEnableScroll) {
                return false;
            }
            return super.canScrollHorizontally();
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            if (!this.mList.mEnableScroll) {
                return false;
            }
            return super.canScrollVertically();
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            this.mList.onLayoutCompleted();
        }

        public ListLinearLayoutManager(Context context, UIList uIList) {
            super(context);
            this.mList = uIList;
        }

        public int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListLinearLayoutManager__scrollHorizontallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            float fScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
            this.mConsumedX = fScrollHorizontallyBy;
            this.mList.mListEventManager.onScrollBy(i, (int) fScrollHorizontallyBy);
            return (int) this.mConsumedX;
        }

        public int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListLinearLayoutManager__scrollVerticallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            float fScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
            this.mConsumedY = fScrollVerticallyBy;
            this.mList.mListEventManager.onScrollBy(i, (int) fScrollVerticallyBy);
            return (int) this.mConsumedY;
        }

        public static int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(ListLinearLayoutManager listLinearLayoutManager, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return listLinearLayoutManager.com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListLinearLayoutManager__scrollHorizontallyBy$___twin___(i, recycler, state);
            } catch (NullPointerException unused) {
                return 0;
            }
        }

        public static int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(ListLinearLayoutManager listLinearLayoutManager, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return listLinearLayoutManager.com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListLinearLayoutManager__scrollVerticallyBy$___twin___(i, recycler, state);
            } catch (NullPointerException unused) {
                return 0;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
            if (1 == getOrientation()) {
                int viewAdapterPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewAdapterPosition();
                if (this.mList.getAdapter() != null && !this.mList.getAdapter().isFullSpan(viewAdapterPosition)) {
                    super.layoutDecoratedWithMargins(view, i, i2, i3, i4);
                    return;
                } else {
                    ListLayoutManager.layoutFullSpan(this, view, i2, i4, this.mList.mEnableGapItemDecoration);
                    return;
                }
            }
            super.layoutDecoratedWithMargins(view, i, i2, i3, i4);
        }
    }

    public static class ListStaggeredGridLayoutManager extends StaggeredGridLayoutManager implements ListLayoutInfo {
        public float mConsumedX;
        public float mConsumedY;
        public int mCrossAxisGap;
        public UIList mList;

        @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            return com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListStaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(this, i, recycler, state);
        }

        @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            return com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListStaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(this, i, recycler, state);
        }

        @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        @Override // com.lynx.tasm.behavior.ui.list.ListLayoutManager.ListLayoutInfo
        public float getConsumedX() {
            return this.mConsumedX;
        }

        @Override // com.lynx.tasm.behavior.ui.list.ListLayoutManager.ListLayoutInfo
        public float getConsumedY() {
            return this.mConsumedY;
        }

        @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            if (!this.mList.mEnableScroll) {
                return false;
            }
            return super.canScrollHorizontally();
        }

        @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            if (!this.mList.mEnableScroll) {
                return false;
            }
            return super.canScrollVertically();
        }

        public void setCrossAxisGap(int i) {
            this.mCrossAxisGap = i;
        }

        @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            this.mList.onLayoutCompleted();
        }

        @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onScrollStateChanged(int i) {
            try {
                super.onScrollStateChanged(i);
            } catch (Exception e) {
                LLog.e("ListStaggeredGridLayoutManager", e.getMessage());
            }
        }

        public int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListStaggeredGridLayoutManager__scrollHorizontallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
                this.mList.mListEventManager.onScrollBy(i, iScrollHorizontallyBy);
                return iScrollHorizontallyBy;
            } catch (NullPointerException unused) {
                return 0;
            }
        }

        public int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListStaggeredGridLayoutManager__scrollVerticallyBy$___twin___(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
                this.mList.mListEventManager.onScrollBy(i, iScrollVerticallyBy);
                return iScrollVerticallyBy;
            } catch (NullPointerException unused) {
                return 0;
            }
        }

        public ListStaggeredGridLayoutManager(int i, int i2, int i3, UIList uIList) {
            super(i, i3);
            this.mCrossAxisGap = i2;
            this.mList = uIList;
        }

        public static int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListStaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy(ListStaggeredGridLayoutManager listStaggeredGridLayoutManager, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return listStaggeredGridLayoutManager.com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListStaggeredGridLayoutManager__scrollHorizontallyBy$___twin___(i, recycler, state);
            } catch (NullPointerException unused) {
                return 0;
            }
        }

        public static int com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListStaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy(ListStaggeredGridLayoutManager listStaggeredGridLayoutManager, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return listStaggeredGridLayoutManager.com_lynx_tasm_behavior_ui_list_ListLayoutManager$ListStaggeredGridLayoutManager__scrollVerticallyBy$___twin___(i, recycler, state);
            } catch (NullPointerException unused) {
                return 0;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
            StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
            if (1 == getOrientation()) {
                if (!layoutParams.isFullSpan()) {
                    UIList uIList = this.mList;
                    if (!uIList.mEnableGapItemDecoration) {
                        i = ListLayoutManager.adjustLeftWithGap(uIList, getSpanCount(), this.mCrossAxisGap, i, i3);
                        i3 = view.getMeasuredWidth() + i;
                    }
                    super.layoutDecoratedWithMargins(view, i, i2, i3, i4);
                    return;
                }
                ListLayoutManager.layoutFullSpan(this, view, i2, i4, this.mList.mEnableGapItemDecoration);
                return;
            }
            super.layoutDecoratedWithMargins(view, i, i2, i3, i4);
        }
    }

    public static int adjustLeftWithGap(UIList uIList, int i, int i2, int i3, int i4) {
        if (i2 > 0 && uIList != null && uIList.getRecyclerView() != null) {
            RecyclerView recyclerView = uIList.getRecyclerView();
            int paddingLeft = recyclerView.getPaddingLeft();
            int width = ((recyclerView.getWidth() - paddingLeft) - recyclerView.getPaddingRight()) / i;
            if (width == 0) {
                LLog.i("ListLayoutManager", "the width of list maybe 0 ");
                return i3;
            }
            return ((i2 + (i4 - i3)) * ((i3 - paddingLeft) / width)) + paddingLeft;
        }
        return i3;
    }

    public static void layoutFullSpan(RecyclerView.LayoutManager layoutManager, View view, int i, int i2, boolean z) {
        int iCalculateFullSpanOffset = calculateFullSpanOffset(layoutManager.getWidth(), view.getMeasuredWidth(), layoutManager.getPaddingLeft(), layoutManager.getPaddingRight());
        int measuredWidth = iCalculateFullSpanOffset + view.getMeasuredWidth();
        if (z) {
            layoutManager.layoutDecorated(view, iCalculateFullSpanOffset, i, measuredWidth, i2);
        } else {
            view.layout(iCalculateFullSpanOffset, i, measuredWidth, i2);
        }
    }
}
