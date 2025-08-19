package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2342651GgG;
import X.C0OP6;
import X.C2344691GjY;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionRecyclerView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class LivePromotionListExplainBarBehavior extends CoordinatorLayout.Behavior<PromotionRecyclerView> {
    public Function1<? super Boolean, Unit> a;

    public static boolean LJI(View view) {
        return Intrinsics.areEqual(view.getTag(R.id.gza), Boolean.TRUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListExplainBarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean layoutDependsOn(CoordinatorLayout parent, View child, View dependency) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        if (dependency.getId() == R.id.i5a) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, View view, int i) {
        int height;
        RecyclerView child = (RecyclerView) view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        List<View> dependencies = parent.getDependencies(child);
        Intrinsics.checkNotNullExpressionValue(dependencies, "getDependencies(...)");
        View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) dependencies);
        if (view2 == null) {
            return super.onLayoutChild(parent, child, i);
        }
        if (!LJI(view2)) {
            return super.onLayoutChild(parent, child, i);
        }
        if (child.computeVerticalScrollOffset() > view2.getHeight()) {
            height = 0;
        } else {
            height = view2.getHeight();
        }
        parent.onLayoutChild(child, i);
        ViewCompat.offsetTopAndBottom(child, height);
        return true;
    }

    public final void LJFF(final LinearLayoutManager layoutManager, final PromotionRecyclerView child, final int i) {
        AbstractC2342651GgG abstractC2342651GgG;
        PagedList<T> pagedListLLLLIL;
        C2344691GjY c2344691GjY;
        C0OP6 c0op6;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(child, "child");
        RecyclerView.Adapter adapter = child.getAdapter();
        if ((adapter instanceof LivePromotionListPageAdapter) && (abstractC2342651GgG = (AbstractC2342651GgG) adapter) != null) {
            int iComputeVerticalScrollOffset = child.computeVerticalScrollOffset();
            if (child.getHeight() > 0 && iComputeVerticalScrollOffset > child.getHeight()) {
                Function1<? super Boolean, Unit> function1 = this.a;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition < iFindLastVisibleItemPosition) {
                if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                    while (true) {
                        if (abstractC2342651GgG.getItemViewType(iFindFirstVisibleItemPosition) != Integer.MAX_VALUE && abstractC2342651GgG.getItemViewType(iFindFirstVisibleItemPosition) != Integer.MIN_VALUE && (pagedListLLLLIL = abstractC2342651GgG.LLLLIL()) != null && (c2344691GjY = (C2344691GjY) CollectionsKt___CollectionsKt.getOrNull(pagedListLLLLIL, iFindFirstVisibleItemPosition - (abstractC2342651GgG.d ? 1 : 0))) != null && (c0op6 = c2344691GjY.LIZ) != null && c0op6.isOnTopExplaining()) {
                            Function1<? super Boolean, Unit> function12 = this.a;
                            if (function12 != null) {
                                function12.invoke(Boolean.TRUE);
                                return;
                            }
                            return;
                        }
                        if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                            break;
                        } else {
                            iFindFirstVisibleItemPosition++;
                        }
                    }
                }
                Function1<? super Boolean, Unit> function13 = this.a;
                if (function13 == null) {
                    return;
                }
                function13.invoke(Boolean.FALSE);
                return;
            }
            if (i <= 0) {
                return;
            }
            TimonTransmit.android_view_View_post(child, new Runnable() { // from class: X.1EJZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF(layoutManager, child, i - 1);
                }
            });
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View target, int i) {
        PromotionRecyclerView child = (PromotionRecyclerView) view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        RecyclerView.LayoutManager layoutManager = child.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LJFF((LinearLayoutManager) layoutManager, child, 0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        if (i == 2 && (directTargetChild instanceof PromotionRecyclerView)) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onMeasureChild(CoordinatorLayout parent, View view, int i, int i2, int i3, int i4) {
        RecyclerView child = (RecyclerView) view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        List<View> dependencies = parent.getDependencies(child);
        Intrinsics.checkNotNullExpressionValue(dependencies, "getDependencies(...)");
        View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) dependencies);
        if (view2 == null) {
            return super.onMeasureChild(parent, child, i, i2, i3, i4);
        }
        if (!LJI(view2)) {
            return super.onMeasureChild(parent, child, i, i2, i3, i4);
        }
        int iComputeVerticalScrollOffset = child.computeVerticalScrollOffset();
        int size = View.MeasureSpec.getSize(view2.getMeasuredHeight());
        if (iComputeVerticalScrollOffset > size) {
            size = 0;
        }
        parent.onMeasureChild(child, i, i2, i3, i4 + size);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View target, int i, int i2, int i3, int i4, int i5) {
        PromotionRecyclerView child = (PromotionRecyclerView) view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (Math.abs(i2) >= 50) {
            List<View> dependencies = coordinatorLayout.getDependencies(child);
            Intrinsics.checkNotNullExpressionValue(dependencies, "getDependencies(...)");
            View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) dependencies);
            if (view2 != null) {
                RecyclerView.LayoutManager layoutManager = child.getLayoutManager();
                if (!LJI(view2) && i2 > 0 && (layoutManager instanceof LinearLayoutManager)) {
                    LJFF((LinearLayoutManager) layoutManager, child, 0);
                }
                if (LJI(view2) && i2 < 0 && (layoutManager instanceof LinearLayoutManager)) {
                    LJFF((LinearLayoutManager) layoutManager, child, 0);
                }
            }
        }
    }
}
