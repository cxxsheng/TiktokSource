package com.bytedance.ies.ugc.aweme.classroom.utils;

import X.AbstractC845430WzK;
import X.C277440AnL;
import X.C845730Wzo;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class ItemImpressionHelper implements LifecycleEventObserver {
    public static final /* synthetic */ int g = 0;
    public RecyclerView b;
    public final PointF a = new PointF();
    public Lifecycle.State c = Lifecycle.State.INITIALIZED;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 194));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 195));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 193));

    public static AbstractC845430WzK LIZJ(View view) {
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder;
        RecyclerView recyclerView;
        ViewParent parent = view.getParent();
        if ((parent instanceof RecyclerView) && (recyclerView = (RecyclerView) parent) != null) {
            viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(view);
        } else {
            viewHolderFindContainingViewHolder = null;
        }
        if (!(viewHolderFindContainingViewHolder instanceof AbstractC845430WzK)) {
            return null;
        }
        return (AbstractC845430WzK) viewHolderFindContainingViewHolder;
    }

    public final void LJ(boolean z) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                LIZLLL(childAt, z, childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
            }
        }
    }

    public final void LIZ(RecyclerView recyclerView) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (Intrinsics.areEqual(this.b, recyclerView)) {
            return;
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.d.getValue());
            recyclerView2.removeOnScrollListener((RecyclerView.OnScrollListener) this.e.getValue());
            recyclerView2.removeOnChildAttachStateChangeListener((C845730Wzo) this.f.getValue());
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(recyclerView2);
            if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
                lifecycle2.removeObserver(this);
            }
            this.b = null;
        }
        this.b = recyclerView;
        recyclerView.addOnLayoutChangeListener((View.OnLayoutChangeListener) this.d.getValue());
        recyclerView.addOnScrollListener((RecyclerView.OnScrollListener) this.e.getValue());
        recyclerView.addOnChildAttachStateChangeListener((C845730Wzo) this.f.getValue());
        LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(recyclerView);
        if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        this.c = event.getTargetState();
        int i = C277440AnL.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    source.getLifecycle().removeObserver(this);
                    return;
                }
                return;
            }
            RecyclerView recyclerView = this.b;
            if (recyclerView == null) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = -1;
            }
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(new int[staggeredGridLayoutManager.getSpanCount()]);
                iFindFirstVisibleItemPosition = iArrFindFirstVisibleItemPositions[0];
                for (int i2 : iArrFindFirstVisibleItemPositions) {
                    if (i2 < iFindFirstVisibleItemPosition) {
                        iFindFirstVisibleItemPosition = i2;
                    }
                }
            }
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            if (layoutManager2 instanceof LinearLayoutManager) {
                iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastVisibleItemPosition();
            } else {
                iFindLastVisibleItemPosition = -1;
            }
            if (layoutManager2 instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) layoutManager2;
                int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager2.findLastVisibleItemPositions(new int[staggeredGridLayoutManager2.getSpanCount()]);
                iFindLastVisibleItemPosition = iArrFindLastVisibleItemPositions[0];
                for (int i3 : iArrFindLastVisibleItemPositions) {
                    if (i3 > iFindLastVisibleItemPosition) {
                        iFindLastVisibleItemPosition = i3;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            if (iFindFirstVisibleItemPosition > -1 && iFindLastVisibleItemPosition > -1 && iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                while (true) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    if (viewHolderFindViewHolderForAdapterPosition != null) {
                        arrayList.add(viewHolderFindViewHolderForAdapterPosition);
                    }
                    if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                        break;
                    } else {
                        iFindFirstVisibleItemPosition++;
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
                if (viewHolder instanceof AbstractC845430WzK) {
                    ((AbstractC845430WzK) viewHolder).onVisiblePercentageChanged(0.0f, 0.0f);
                }
            }
            return;
        }
        LJ(true);
    }

    public final void LIZIZ(AbstractC845430WzK<?> abstractC845430WzK, PointF pointF, boolean z) {
        PointF pointF2;
        if (abstractC845430WzK != null && this.c.isAtLeast(Lifecycle.State.RESUMED)) {
            Object tag = abstractC845430WzK.itemView.getTag(R.id.dt8);
            if (!(tag instanceof PointF) || (pointF2 = (PointF) tag) == null) {
                pointF2 = new PointF();
                abstractC845430WzK.itemView.setTag(R.id.dt8, pointF2);
            }
            if (!Intrinsics.areEqual(pointF2, pointF) || z) {
                pointF2.set(pointF);
                abstractC845430WzK.onVisiblePercentageChanged(pointF2.x, pointF2.y);
            }
        }
    }

    public final void LIZLLL(View view, boolean z, int i, int i2, int i3, int i4) {
        View view2;
        AbstractC845430WzK<?> abstractC845430WzKLIZJ = LIZJ(view);
        if (abstractC845430WzKLIZJ == null) {
            return;
        }
        int i5 = i3 - i;
        int i6 = i4 - i2;
        Object parent = view.getParent();
        if ((parent instanceof RecyclerView) && (view2 = (View) parent) != null) {
            if (i5 * i6 * view2.getWidth() * view2.getHeight() == 0) {
                PointF pointF = this.a;
                pointF.x = 0.0f;
                pointF.y = 0.0f;
                LIZIZ(abstractC845430WzKLIZJ, pointF, z);
                return;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(view2.getScrollX() - i, 0);
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2) - i2, 0);
            int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast((i3 - view2.getScrollX()) - view2.getWidth(), 0);
            int iCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast((i4 - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2)) - view2.getHeight(), 0);
            PointF pointF2 = this.a;
            pointF2.x = ((i5 - iCoerceAtLeast) - iCoerceAtLeast3) / i5;
            pointF2.y = ((i6 - iCoerceAtLeast2) - iCoerceAtLeast4) / i6;
            LIZIZ(abstractC845430WzKLIZJ, pointF2, z);
        }
    }
}
