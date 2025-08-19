package com.ss.android.ugc.aweme.utils.scrollcontroller;

import X.C0YDX;
import X.C901500ZIb;
import X.C901570ZIi;
import X.InterfaceC1177850geC;
import X.InterfaceC901630ZIo;
import X.InterfaceC901700ZIv;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes15.dex */
public final class SearchStaggeredScrollViewController extends BaseScrollViewController<StaggeredGridLayoutManager, SearchMixFeed> {
    public static final /* synthetic */ int o = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13669m = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(603));
    public final C901500ZIb n = new InterfaceC901700ZIv() { // from class: X.0ZIb
        @Override // X.InterfaceC901700ZIv
        public final void LIZIZ() {
            if (!this.LIZ.dl1().isEmpty()) {
                RecyclerView recyclerViewGl1 = this.LIZ.gl1();
                if (recyclerViewGl1 != null) {
                    this.LIZ.fl1(recyclerViewGl1);
                }
                RecyclerView recyclerViewGl12 = this.LIZ.gl1();
                if (recyclerViewGl12 != null) {
                    this.LIZ.Yk1(recyclerViewGl12);
                }
                this.LIZ.Va();
            }
        }
    };

    @Override // X.InterfaceC1177480gdb
    public final boolean z20() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void reset() {
        super.reset();
        ((SparseIntArray) this.f13669m.getValue()).clear();
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    /* renamed from: il1, reason: merged with bridge method [inline-methods] */
    public final StaggeredGridLayoutManager el1() {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerViewGl1 = gl1();
        if (recyclerViewGl1 != null) {
            layoutManager = recyclerViewGl1.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return null;
        }
        return (StaggeredGridLayoutManager) layoutManager;
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void Va() {
        StaggeredGridLayoutManager staggeredGridLayoutManagerEl1 = el1();
        if (staggeredGridLayoutManagerEl1 != null) {
            int spanCount = staggeredGridLayoutManagerEl1.getSpanCount();
            int[] iArr = new int[spanCount];
            for (int i = 0; i < spanCount; i++) {
                iArr[i] = 0;
            }
            staggeredGridLayoutManagerEl1.findFirstCompletelyVisibleItemPositions(iArr);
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
                this.d = 0;
            }
        }
        float f = this.d + this.e;
        Iterator<T> it = dl1().iterator();
        while (it.hasNext()) {
            ((InterfaceC1177850geC) it.next()).LIZ(f);
        }
        Iterator<T> it2 = bl1().iterator();
        while (it2.hasNext()) {
            ((InterfaceC901630ZIo) it2.next()).Mq(-f);
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    public final void Yk1(RecyclerView recyclerView) {
        int paddingTop;
        View view;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        StaggeredGridLayoutManager staggeredGridLayoutManagerEl1 = el1();
        if (staggeredGridLayoutManagerEl1 == null) {
            return;
        }
        this.d = 0;
        int iLIZ = C901570ZIi.LIZ(staggeredGridLayoutManagerEl1);
        if (iLIZ == -1) {
            this.d = 0;
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLIZ);
        this.d = hl1(iLIZ, false);
        if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
            int decoratedTop = staggeredGridLayoutManagerEl1.getDecoratedTop(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof RecyclerView.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                i = marginLayoutParams.topMargin;
            } else {
                i = 0;
            }
            paddingTop = (decoratedTop - i) - recyclerView.getPaddingTop();
        } else {
            paddingTop = 0;
        }
        int i2 = -(this.d - paddingTop);
        this.d = i2;
        if (i2 > 0) {
            this.d = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b0  */
    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fl1(androidx.recyclerview.widget.RecyclerView r10) {
        /*
            r9 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            androidx.recyclerview.widget.StaggeredGridLayoutManager r6 = r9.el1()
            if (r6 != 0) goto Lc
            return
        Lc:
            int r5 = X.C901570ZIi.LIZ(r6)
            int r7 = r6.getSpanCount()
            int[] r2 = new int[r7]
            r1 = 0
            r0 = 0
        L18:
            if (r0 >= r7) goto L1f
            r2[r0] = r1
            int r0 = r0 + 1
            goto L18
        L1f:
            r6.findLastVisibleItemPositions(r2)
            r4 = -1
            r1 = 0
            r3 = -1
        L25:
            if (r1 >= r7) goto L36
            r0 = r2[r1]
            if (r3 != r4) goto L2f
            r3 = r0
        L2c:
            int r1 = r1 + 1
            goto L25
        L2f:
            if (r0 == r4) goto L2c
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r0)
            goto L2c
        L36:
            if (r5 == r4) goto Lb4
            if (r3 == r4) goto Lb4
            if (r5 > r3) goto Lb4
        L3c:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r8 = r10.findViewHolderForAdapterPosition(r5)
            kotlin.Lazy r0 = r9.f13669m
            java.lang.Object r2 = r0.getValue()
            android.util.SparseIntArray r2 = (android.util.SparseIntArray) r2
            r7 = 0
            if (r8 == 0) goto Lb2
            android.view.View r0 = r8.itemView
            if (r0 == 0) goto Lb2
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L53:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
            if (r0 == 0) goto Lb0
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r1
            if (r1 == 0) goto Lb0
            boolean r0 = r1.isFullSpan()
            if (r0 == 0) goto La5
            r0 = -2
        L62:
            r2.put(r5, r0)
            if (r8 == 0) goto La1
            X.0ZIS r2 = new X.0ZIS
            r2.<init>(r9, r5, r8)
            boolean r0 = r8 instanceof X.InterfaceC889030YnS
            if (r0 == 0) goto L7f
            android.view.View r0 = r8.itemView
            r0.addOnLayoutChangeListener(r2)
            android.view.View r1 = r8.itemView
            X.0ZIY r0 = new X.0ZIY
            r0.<init>(r8, r2)
            r1.addOnAttachStateChangeListener(r0)
        L7f:
            android.view.View r0 = r8.itemView
            if (r0 == 0) goto La1
            int r1 = r6.getDecoratedMeasuredHeight(r0)
        L87:
            android.view.View r7 = r8.itemView
        L89:
            int r0 = r9.cl1(r7)
            int r1 = r1 + r0
            android.util.SparseIntArray r0 = r9.al1()
            r0.get(r5)
            android.util.SparseIntArray r0 = r9.al1()
            r0.put(r5, r1)
            if (r5 == r3) goto Lb4
            int r5 = r5 + 1
            goto L3c
        La1:
            r1 = 0
            if (r8 == 0) goto L89
            goto L87
        La5:
            int r0 = r1.getSpanIndex()
            if (r0 == r4) goto Lb0
            int r0 = r1.getSpanIndex()
            goto L62
        Lb0:
            r0 = -1
            goto L62
        Lb2:
            r1 = r7
            goto L53
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.scrollcontroller.SearchStaggeredScrollViewController.fl1(androidx.recyclerview.widget.RecyclerView):void");
    }

    @Override // X.InterfaceC1177480gdb
    public final int oh(int i, int i2) {
        return hl1(i2, true) - hl1(i, false);
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void rW0(RecyclerView recyclerView, AppBarLayout appBarLayout) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        if (eCSearchHybridServiceLIZ != null) {
            WeakReference<RecyclerView> weakReference = this.f;
            if (weakReference != null && (recyclerView2 = weakReference.get()) != null) {
                layoutManager = recyclerView2.getLayoutManager();
            } else {
                layoutManager = null;
            }
            eCSearchHybridServiceLIZ.LJIL(layoutManager, this.n);
        }
        ECSearchHybridService eCSearchHybridServiceLIZ2 = C0YDX.LIZ();
        if (eCSearchHybridServiceLIZ2 != null) {
            eCSearchHybridServiceLIZ2.LJIIIIZZ(recyclerView.getLayoutManager(), this.n);
        }
        super.rW0(recyclerView, appBarLayout);
    }

    public final int hl1(int i, boolean z) {
        int i2 = ((SparseIntArray) this.f13669m.getValue()).get(i);
        if (i2 == -1) {
            i2 = 0;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = ((SparseIntArray) this.f13669m.getValue()).get(i7, -1);
            if ((i8 == -1 || i8 == -2 || i8 == i2) && (z || i7 != i)) {
                int i9 = al1().get(i7);
                if (i9 != 0) {
                    i6++;
                } else {
                    if (i3 == 0 && i6 != 0) {
                        i3 = i5 / i6;
                    }
                    i4++;
                    i9 = 0;
                }
                i5 += i9;
            }
        }
        return i5 + (i3 * i4);
    }
}
