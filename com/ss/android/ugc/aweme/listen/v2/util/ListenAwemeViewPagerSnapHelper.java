package com.ss.android.ugc.aweme.listen.v2.util;

import X.C0YTR;
import X.C20196713ta;
import X.InterfaceC20197413th;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes36.dex */
public final class ListenAwemeViewPagerSnapHelper extends PagerSnapHelper {
    public static final Lazy<Field> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(475));
    public final ViewPager2 LIZ;
    public final C0YTR LIZIZ;
    public final InterfaceC20197413th LIZJ;

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        View viewFindSnapView;
        RecyclerView.LayoutParams layoutParams;
        Integer numValueOf;
        if (layoutManager == null || (viewFindSnapView = super.findSnapView(layoutManager)) == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = viewFindSnapView.getLayoutParams();
        if ((layoutParams2 instanceof RecyclerView.LayoutParams) && (layoutParams = (RecyclerView.LayoutParams) layoutParams2) != null && (numValueOf = Integer.valueOf(layoutParams.getViewAdapterPosition())) != null && RangesKt___RangesKt.until(0, getItemCount()).contains(numValueOf.intValue())) {
            int itemViewType = getItemViewType(numValueOf.intValue());
            if (itemViewType != 1) {
                if (itemViewType == 2) {
                    this.LIZJ.LIZIZ();
                    return layoutManager.findViewByPosition(numValueOf.intValue() - 1);
                }
                return viewFindSnapView;
            }
            this.LIZJ.LIZ();
            return layoutManager.findViewByPosition(numValueOf.intValue() + 1);
        }
        return viewFindSnapView;
    }

    public ListenAwemeViewPagerSnapHelper(ViewPager2 viewPager, C0YTR adapter, C20196713ta listener) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = viewPager;
        this.LIZIZ = adapter;
        this.LIZJ = listener;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int iFindTargetSnapPosition = super.findTargetSnapPosition(layoutManager, i, i2);
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        if ((adapter instanceof C0YTR) && adapter != null && iFindTargetSnapPosition >= 0 && iFindTargetSnapPosition < adapter.getItemCount()) {
            int itemViewType = adapter.getItemViewType(iFindTargetSnapPosition);
            if (itemViewType != 1) {
                if (itemViewType == 2) {
                    this.LIZJ.LIZIZ();
                    return iFindTargetSnapPosition - 1;
                }
                return iFindTargetSnapPosition;
            }
            this.LIZJ.LIZ();
            return iFindTargetSnapPosition + 1;
        }
        return iFindTargetSnapPosition;
    }
}
