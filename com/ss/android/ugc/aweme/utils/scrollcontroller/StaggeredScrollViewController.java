package com.ss.android.ugc.aweme.utils.scrollcontroller;

import X.AbstractC1177540gdh;
import X.C893560Yul;
import X.C901510ZIc;
import X.InterfaceC1177850geC;
import X.InterfaceC1212370hXs;
import X.InterfaceC889030YnS;
import X.InterfaceC901630ZIo;
import X.InterfaceC901700ZIv;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel;
import com.ss.android.ugc.aweme.discover.commodity.stickyheaders.StickyStaggerGridLayoutManager;
import com.ss.android.ugc.aweme.discover.model.CommodityUIInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class StaggeredScrollViewController extends BaseScrollViewController<StickyStaggerGridLayoutManager, SearchAggregateCommodity> implements InterfaceC1212370hXs {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f13670t = 0;
    public boolean n;
    public int p;
    public WeakReference<Fragment> r;
    public float s;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13671m = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(604));
    public final C901510ZIc o = new InterfaceC901700ZIv() { // from class: X.0ZIc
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
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1057));

    @Override // X.InterfaceC1177480gdb
    public final boolean z20() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void reset() {
        super.reset();
        ((SparseIntArray) this.f13671m.getValue()).clear();
    }

    @Override // X.C0ZIT, X.InterfaceC1177480gdb
    public final void PV() {
        if (((KiwiFruitViewModel) this.q.getValue()).isKiwiFruitMode()) {
            W8(this.s);
        } else {
            Va();
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    /* renamed from: ll1, reason: merged with bridge method [inline-methods] */
    public final StickyStaggerGridLayoutManager el1() {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerViewGl1 = gl1();
        if (recyclerViewGl1 != null) {
            layoutManager = recyclerViewGl1.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (!(layoutManager instanceof StickyStaggerGridLayoutManager)) {
            return null;
        }
        return (StickyStaggerGridLayoutManager) layoutManager;
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void Va() {
        StickyStaggerGridLayoutManager stickyStaggerGridLayoutManagerEl1 = el1();
        if (stickyStaggerGridLayoutManagerEl1 != null) {
            int spanCount = stickyStaggerGridLayoutManagerEl1.getSpanCount();
            int[] iArr = new int[spanCount];
            for (int i = 0; i < spanCount; i++) {
                iArr[i] = 0;
            }
            stickyStaggerGridLayoutManagerEl1.findFirstCompletelyVisibleItemPositions(iArr);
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
        for (InterfaceC901630ZIo interfaceC901630ZIo : bl1()) {
            if (!(interfaceC901630ZIo instanceof AbstractC1177540gdh) || !((KiwiFruitViewModel) this.q.getValue()).isKiwiFruitMode()) {
                interfaceC901630ZIo.Mq(-f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    public final void Zk1(int i) {
        String str;
        int i2 = this.p;
        if (i2 != i) {
            if (i2 == 0) {
                str = "dragging";
            } else if (i == 0) {
                str = "idle";
            }
            Event event = new Event("ecom.search.onListScrollStateChange", System.currentTimeMillis(), null);
            event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", str)));
            EventCenter.enqueueEvent(event);
        }
        this.p = i;
    }

    public final int il1(StaggeredGridLayoutManager staggeredGridLayoutManager) {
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

    @Override // X.InterfaceC1212370hXs
    public final void W8(float f) {
        if (!((KiwiFruitViewModel) this.q.getValue()).isKiwiFruitMode()) {
            return;
        }
        Set<InterfaceC901630ZIo> setBl1 = bl1();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setBl1) {
            if (obj instanceof AbstractC1177540gdh) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC1177540gdh) it.next()).Mq(f);
            this.s = f;
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    public final void Yk1(RecyclerView recyclerView) {
        int paddingTop;
        View view;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        StickyStaggerGridLayoutManager stickyStaggerGridLayoutManagerEl1 = el1();
        if (stickyStaggerGridLayoutManagerEl1 == null) {
            return;
        }
        this.d = 0;
        int iIl1 = il1(stickyStaggerGridLayoutManagerEl1);
        if (iIl1 == -1) {
            this.d = 0;
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIl1);
        this.d = jl1(iIl1, false);
        if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
            int decoratedTop = stickyStaggerGridLayoutManagerEl1.getDecoratedTop(view);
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

    /* JADX WARN: Removed duplicated region for block: B:39:0x0089 A[LOOP:2: B:19:0x003c->B:39:0x0089, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f A[SYNTHETIC] */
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
            com.ss.android.ugc.aweme.discover.commodity.stickyheaders.StickyStaggerGridLayoutManager r5 = r9.el1()
            if (r5 != 0) goto Lc
            return
        Lc:
            int r4 = r9.il1(r5)
            int r7 = r5.getSpanCount()
            int[] r6 = new int[r7]
            r1 = 0
            r0 = 0
        L18:
            if (r0 >= r7) goto L1f
            r6[r0] = r1
            int r0 = r0 + 1
            goto L18
        L1f:
            r5.findLastVisibleItemPositions(r6)
            r3 = -1
            r1 = 0
            r2 = -1
        L25:
            if (r1 >= r7) goto L36
            r0 = r6[r1]
            if (r2 != r3) goto L2f
            r2 = r0
        L2c:
            int r1 = r1 + 1
            goto L25
        L2f:
            if (r0 == r3) goto L2c
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r0)
            goto L2c
        L36:
            if (r4 == r3) goto L9f
            if (r2 == r3) goto L9f
            if (r4 > r2) goto L9f
        L3c:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r7 = r10.findViewHolderForAdapterPosition(r4)
            kotlin.Lazy r0 = r9.f13671m
            java.lang.Object r8 = r0.getValue()
            android.util.SparseIntArray r8 = (android.util.SparseIntArray) r8
            r6 = 0
            if (r7 == 0) goto L9d
            android.view.View r0 = r7.itemView
            if (r0 == 0) goto L9d
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L53:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
            if (r0 == 0) goto L9b
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r1
            if (r1 == 0) goto L9b
            boolean r0 = r1.isFullSpan()
            if (r0 == 0) goto L90
            r0 = -2
        L62:
            r8.put(r4, r0)
            r9.kl1(r4, r7)
            if (r7 == 0) goto L8c
            android.view.View r0 = r7.itemView
            if (r0 == 0) goto L8c
            int r1 = r5.getDecoratedMeasuredHeight(r0)
        L72:
            android.view.View r6 = r7.itemView
        L74:
            int r0 = r9.cl1(r6)
            int r1 = r1 + r0
            android.util.SparseIntArray r0 = r9.al1()
            r0.get(r4)
            android.util.SparseIntArray r0 = r9.al1()
            r0.put(r4, r1)
            if (r4 == r2) goto L9f
            int r4 = r4 + 1
            goto L3c
        L8c:
            r1 = 0
            if (r7 == 0) goto L74
            goto L72
        L90:
            int r0 = r1.getSpanIndex()
            if (r0 == r3) goto L9b
            int r0 = r1.getSpanIndex()
            goto L62
        L9b:
            r0 = -1
            goto L62
        L9d:
            r1 = r6
            goto L53
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.scrollcontroller.StaggeredScrollViewController.fl1(androidx.recyclerview.widget.RecyclerView):void");
    }

    public final void hl1(int i, List list) {
        if (list == null) {
            return;
        }
        if (i == 1 || i == 4) {
            this.n = false;
            this.a = 0;
        }
        if (!this.n) {
            for (int size = list.size() - 1; -1 < size; size--) {
                CommodityUIInfo uiInfo = ((SearchAggregateCommodity) list.get(size)).getUiInfo();
                if (uiInfo != null && uiInfo.getActivityCardBottom() == 1) {
                    this.a = size;
                    this.n = true;
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0ZIf, android.view.View$OnLayoutChangeListener] */
    public final void kl1(final int i, final RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null) {
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ?? r2 = new View.OnLayoutChangeListener() { // from class: X.0ZIf
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int decoratedMeasuredHeight;
                SparseIntArray sparseIntArrayAl1 = this.al1();
                int i10 = i;
                StickyStaggerGridLayoutManager stickyStaggerGridLayoutManagerEl1 = this.el1();
                if (stickyStaggerGridLayoutManagerEl1 != null) {
                    decoratedMeasuredHeight = stickyStaggerGridLayoutManagerEl1.getDecoratedMeasuredHeight(viewHolder.itemView);
                } else {
                    decoratedMeasuredHeight = 0;
                }
                sparseIntArrayAl1.put(i10, decoratedMeasuredHeight + this.cl1(viewHolder.itemView));
                if (!this.dl1().isEmpty()) {
                    RecyclerView recyclerViewGl1 = this.gl1();
                    if (recyclerViewGl1 != null) {
                        this.Yk1(recyclerViewGl1);
                    }
                    this.Va();
                    booleanRef.element = true;
                }
            }
        };
        if ((viewHolder instanceof InterfaceC889030YnS) || (viewHolder instanceof C893560Yul)) {
            final View view = viewHolder.itemView;
            if (view != 0) {
                view.addOnLayoutChangeListener(r2);
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0ZIj
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        view.removeOnLayoutChangeListener(r2);
                        view.removeOnAttachStateChangeListener(this);
                    }
                });
            }
        }
        TimonTransmit.android_view_View_post(viewHolder.itemView, new Runnable() { // from class: X.0ZIe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int decoratedMeasuredHeight;
                if (!booleanRef.element) {
                    SparseIntArray sparseIntArrayAl1 = this.al1();
                    int i2 = i;
                    StickyStaggerGridLayoutManager stickyStaggerGridLayoutManagerEl1 = this.el1();
                    if (stickyStaggerGridLayoutManagerEl1 != null) {
                        decoratedMeasuredHeight = stickyStaggerGridLayoutManagerEl1.getDecoratedMeasuredHeight(viewHolder.itemView);
                    } else {
                        decoratedMeasuredHeight = 0;
                    }
                    sparseIntArrayAl1.put(i2, decoratedMeasuredHeight + this.cl1(viewHolder.itemView));
                    if (!this.dl1().isEmpty()) {
                        RecyclerView recyclerViewGl1 = this.gl1();
                        if (recyclerViewGl1 != null) {
                            this.Yk1(recyclerViewGl1);
                        }
                        this.Va();
                    }
                    this.Va();
                }
            }
        });
    }

    @Override // X.InterfaceC1177480gdb
    public final int oh(int i, int i2) {
        if (((KiwiFruitViewModel) this.q.getValue()).isKiwiFruitMode()) {
            return ((KiwiFruitViewModel) this.q.getValue()).getKiwiModeRangeHeight();
        }
        return jl1(i2, true) - jl1(i, false);
    }

    public final int jl1(int i, boolean z) {
        int i2;
        int i3;
        int i4 = ((SparseIntArray) this.f13671m.getValue()).get(i);
        int i5 = 0;
        if (i4 == -1) {
            i4 = 0;
        }
        if (i >= 0) {
            int i6 = 0;
            i5 = 0;
            int i7 = 0;
            i2 = 0;
            i3 = 0;
            while (true) {
                int i8 = ((SparseIntArray) this.f13671m.getValue()).get(i6, -1);
                if ((i8 == -1 || i8 == -2 || i8 == i4) && (z || i6 != i)) {
                    int i9 = al1().get(i6);
                    if (i9 != 0) {
                        i7++;
                    } else {
                        if (i5 == 0 && i7 != 0) {
                            i5 = i2 / i7;
                        }
                        i3++;
                        i9 = 0;
                    }
                    i2 += i9;
                }
                if (i6 == i) {
                    break;
                }
                i6++;
            }
        } else {
            i2 = 0;
            i3 = 0;
        }
        return i2 + (i5 * i3);
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void rW0(RecyclerView recyclerView, AppBarLayout appBarLayout) {
        StickyStaggerGridLayoutManager stickyStaggerGridLayoutManager;
        C901510ZIc c901510ZIc;
        StickyStaggerGridLayoutManager stickyStaggerGridLayoutManager2;
        C901510ZIc c901510ZIc2;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        WeakReference<RecyclerView> weakReference = this.f;
        RecyclerView.LayoutManager layoutManager = null;
        if (weakReference != null && (recyclerView2 = weakReference.get()) != null) {
            layoutManager = recyclerView2.getLayoutManager();
        }
        if ((layoutManager instanceof StickyStaggerGridLayoutManager) && (stickyStaggerGridLayoutManager2 = (StickyStaggerGridLayoutManager) layoutManager) != null && (c901510ZIc2 = this.o) != null) {
            ((ArrayList) stickyStaggerGridLayoutManager2.h).remove(c901510ZIc2);
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        if ((layoutManager2 instanceof StickyStaggerGridLayoutManager) && (stickyStaggerGridLayoutManager = (StickyStaggerGridLayoutManager) layoutManager2) != null && (c901510ZIc = this.o) != null) {
            ((ArrayList) stickyStaggerGridLayoutManager.h).add(c901510ZIc);
        }
        super.rW0(recyclerView, appBarLayout);
    }
}
