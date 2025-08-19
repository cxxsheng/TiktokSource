package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.C0ZIT;
import X.InterfaceC1177850geC;
import X.InterfaceC901630ZIo;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class PhotoScrollViewController extends C0ZIT {
    public WeakReference<RecyclerView> f;
    public WeakReference<AppBarLayout> g;
    public int h;

    /* renamed from: m, reason: collision with root package name */
    public int f12178m;
    public final Set<InterfaceC1177850geC> d = new LinkedHashSet();
    public final Set<InterfaceC901630ZIo> e = new LinkedHashSet();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(863));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(862));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 992));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 993));

    @Override // X.InterfaceC1177480gdb
    public final int A10() {
        return 0;
    }

    @Override // X.InterfaceC1177480gdb
    public final int Zf() {
        return 0;
    }

    @Override // X.InterfaceC1177480gdb
    public final int oh(int i, int i2) {
        return 0;
    }

    @Override // X.InterfaceC1177480gdb
    public final DoubleBallSwipeRefreshLayout refreshLayout() {
        return null;
    }

    @Override // X.InterfaceC1177480gdb
    public final void reset() {
    }

    @Override // X.InterfaceC1177480gdb
    public final boolean z20() {
        return false;
    }

    @Override // X.InterfaceC1177480gdb
    public final void release() {
        this.d.clear();
    }

    @Override // X.InterfaceC1177480gdb
    public final AppBarLayout Pa() {
        WeakReference<AppBarLayout> weakReference = this.g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final RecyclerView al1() {
        WeakReference<RecyclerView> weakReference = this.f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.InterfaceC1177480gdb
    public final void Va() {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerViewAl1 = al1();
        if (recyclerViewAl1 != null && (layoutManager = recyclerViewAl1.getLayoutManager()) != null) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int spanCount = staggeredGridLayoutManager.getSpanCount();
            int[] iArr = new int[spanCount];
            for (int i = 0; i < spanCount; i++) {
                iArr[i] = 0;
            }
            staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(iArr);
            int iCoerceAtMost = -1;
            for (int i2 = 0; i2 < spanCount; i2++) {
                int i3 = iArr[i2];
                if (iCoerceAtMost == -1) {
                    iCoerceAtMost = i3;
                } else if (i3 != -1) {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3, iCoerceAtMost);
                }
            }
            if (iCoerceAtMost == 0) {
                this.f12178m = 0;
            }
        }
        float f = this.f12178m + this.h;
        Iterator<InterfaceC1177850geC> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ(f);
        }
        Iterator<InterfaceC901630ZIo> it2 = this.e.iterator();
        while (it2.hasNext()) {
            it2.next().Mq(-f);
        }
    }

    @Override // X.InterfaceC1177480gdb
    public final void Ye(InterfaceC901630ZIo scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        this.e.remove(scrollListener);
    }

    @Override // X.InterfaceC1177480gdb
    public final void ng(InterfaceC901630ZIo scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        this.e.add(scrollListener);
    }

    @Override // X.InterfaceC1177480gdb
    public final void x6(InterfaceC1177850geC scrollViewHolder) {
        Intrinsics.checkNotNullParameter(scrollViewHolder, "scrollViewHolder");
        this.d.contains(scrollViewHolder);
        this.d.add(scrollViewHolder);
    }

    @Override // X.InterfaceC1177480gdb
    public final void Gg(Set<InterfaceC1177850geC> mScrollViews) {
        Intrinsics.checkNotNullParameter(mScrollViews, "mScrollViews");
        Iterator<InterfaceC1177850geC> it = mScrollViews.iterator();
        while (it.hasNext()) {
            this.d.remove(it.next());
        }
    }

    public final int Yk1(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        for (int i = 0; i < spanCount; i++) {
            iArr[i] = 0;
        }
        staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
        int iCoerceAtMost = -1;
        for (int i2 = 0; i2 < spanCount; i2++) {
            int i3 = iArr[i2];
            if (iCoerceAtMost == -1) {
                iCoerceAtMost = i3;
            } else if (i3 != -1) {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3, iCoerceAtMost);
            }
        }
        return iCoerceAtMost;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093 A[LOOP:2: B:19:0x003f->B:44:0x0093, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(androidx.recyclerview.widget.RecyclerView r10) {
        /*
            r9 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r10.getLayoutManager()
            if (r6 != 0) goto Lc
            return
        Lc:
            r3 = r6
            androidx.recyclerview.widget.StaggeredGridLayoutManager r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r3
            int r5 = r9.Yk1(r3)
            int r7 = r3.getSpanCount()
            int[] r2 = new int[r7]
            r1 = 0
            r0 = 0
        L1b:
            if (r0 >= r7) goto L22
            r2[r0] = r1
            int r0 = r0 + 1
            goto L1b
        L22:
            r3.findLastVisibleItemPositions(r2)
            r4 = -1
            r3 = -1
            r1 = 0
        L28:
            if (r1 >= r7) goto L39
            r0 = r2[r1]
            if (r3 != r4) goto L32
            r3 = r0
        L2f:
            int r1 = r1 + 1
            goto L28
        L32:
            if (r0 == r4) goto L2f
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r0)
            goto L2f
        L39:
            if (r5 == r4) goto Lab
            if (r3 == r4) goto Lab
            if (r5 > r3) goto Lab
        L3f:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r8 = r10.findViewHolderForAdapterPosition(r5)
            kotlin.Lazy r0 = r9.i
            java.lang.Object r2 = r0.getValue()
            android.util.SparseIntArray r2 = (android.util.SparseIntArray) r2
            r7 = 0
            if (r8 == 0) goto La9
            android.view.View r0 = r8.itemView
            if (r0 == 0) goto La9
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L56:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
            if (r0 == 0) goto La7
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r1
            if (r1 == 0) goto La7
            boolean r0 = r1.isFullSpan()
            if (r0 == 0) goto L9c
            r0 = -2
        L65:
            r2.put(r5, r0)
            if (r8 == 0) goto L98
            android.view.View r0 = r8.itemView
            if (r0 == 0) goto L98
            int r2 = r6.getDecoratedMeasuredHeight(r0)
        L72:
            android.view.View r0 = r8.itemView
            if (r0 == 0) goto L7a
            android.view.ViewGroup$LayoutParams r7 = r0.getLayoutParams()
        L7a:
            boolean r0 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L96
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            int r1 = r7.topMargin
            int r0 = r7.bottomMargin
            int r1 = r1 + r0
        L85:
            int r2 = r2 + r1
            kotlin.Lazy r0 = r9.j
            java.lang.Object r0 = r0.getValue()
            android.util.SparseIntArray r0 = (android.util.SparseIntArray) r0
            r0.put(r5, r2)
            if (r5 == r3) goto Lab
            int r5 = r5 + 1
            goto L3f
        L96:
            r1 = 0
            goto L85
        L98:
            r2 = 0
            if (r8 == 0) goto L7a
            goto L72
        L9c:
            int r0 = r1.getSpanIndex()
            if (r0 == r4) goto La7
            int r0 = r1.getSpanIndex()
            goto L65
        La7:
            r0 = -1
            goto L65
        La9:
            r1 = r7
            goto L56
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.PhotoScrollViewController.Zk1(androidx.recyclerview.widget.RecyclerView):void");
    }

    @Override // X.InterfaceC1177480gdb
    public final void rW0(RecyclerView recyclerView, AppBarLayout appBarLayout) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        RecyclerView recyclerViewAl1 = al1();
        if (recyclerViewAl1 != null) {
            recyclerViewAl1.removeOnScrollListener((RecyclerView.OnScrollListener) this.l.getValue());
        }
        AppBarLayout appBarLayoutPa = Pa();
        if (appBarLayoutPa != null) {
            appBarLayoutPa.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.k.getValue());
        }
        this.f = new WeakReference<>(recyclerView);
        this.g = new WeakReference<>(appBarLayout);
        recyclerView.addOnScrollListener((RecyclerView.OnScrollListener) this.l.getValue());
        appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.k.getValue());
    }
}
