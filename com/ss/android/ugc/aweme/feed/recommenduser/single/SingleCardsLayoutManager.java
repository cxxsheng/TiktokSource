package com.ss.android.ugc.aweme.feed.recommenduser.single;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;

/* loaded from: classes7.dex */
public class SingleCardsLayoutManager extends RecyclerView.LayoutManager {
    public View a;
    public View b;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-1, -1);
    }

    public SingleCardsLayoutManager(RecyclerView recyclerView) {
        UnitUtils.dp2px(317.0d);
        UnitUtils.dp2px(448.0d);
        recyclerView.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        detachAndScrapAttachedViews(recycler);
        for (int iMin = Math.min(1, getItemCount() - 1); iMin >= 0; iMin--) {
            View viewForPosition = recycler.getViewForPosition(iMin);
            addView(viewForPosition);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewForPosition, 0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().width = getWidth();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().height = getHeight();
            measureChildWithMargins(viewForPosition, 0, 0);
            viewForPosition.setPivotX(getDecoratedMeasuredWidth(viewForPosition) / 2);
            viewForPosition.setPivotY(getDecoratedMeasuredHeight(viewForPosition));
            viewForPosition.layout(0, 0, getDecoratedMeasuredWidth(viewForPosition), getDecoratedMeasuredHeight(viewForPosition));
            if (iMin == 1) {
                viewForPosition.setScaleX(0.9f);
                viewForPosition.setScaleY(0.9f);
                viewForPosition.setAlpha(0.0f);
                this.b = viewForPosition;
            } else if (iMin == 0) {
                viewForPosition.setScaleX(1.0f);
                viewForPosition.setScaleY(1.0f);
                viewForPosition.setAlpha(1.0f);
                this.a = viewForPosition;
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        super.onMeasure(recycler, state, i, i2);
    }
}
