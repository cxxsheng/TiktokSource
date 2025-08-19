package com.ss.android.ugc.aweme.search.common.result.recycler;

import X.InterfaceC1177850geC;
import X.InterfaceC1212260hXh;
import X.InterfaceC901630ZIo;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.discover.model.CommodityUIInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel;
import com.ss.android.ugc.aweme.search.common.result.WrapContentStaggeredGridLayoutManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class ECScrollViewController extends BaseScrollViewController<WrapContentStaggeredGridLayoutManager, SearchAggregateCommodity> implements InterfaceC1212260hXh {

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<Fragment> f12061m;
    public int n;
    public boolean p;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(684));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 823));

    @Override // X.InterfaceC1174560gYt
    public final boolean oF() {
        return ((KiwiFruitViewModel) this.o.getValue()).isKiwiFruitMode();
    }

    @Override // X.InterfaceC1174560gYt
    public final boolean zC0() {
        return ((KiwiFruitViewModel) this.o.getValue()).isBehaviorExpand();
    }

    @Override // X.InterfaceC1174560gYt
    public final int ie1() {
        if (oF()) {
            return ((KiwiFruitViewModel) this.o.getValue()).getKiwiModeRangeHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC1174560gYt
    public final void Va() {
        WrapContentStaggeredGridLayoutManager wrapContentStaggeredGridLayoutManagerBl1 = bl1();
        if (wrapContentStaggeredGridLayoutManagerBl1 != null) {
            int spanCount = wrapContentStaggeredGridLayoutManagerBl1.getSpanCount();
            int[] iArr = new int[spanCount];
            for (int i = 0; i < spanCount; i++) {
                iArr[i] = 0;
            }
            wrapContentStaggeredGridLayoutManagerBl1.findFirstCompletelyVisibleItemPositions(iArr);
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
                this.g = 0;
            }
        }
        float f = this.g + this.c;
        Iterator<T> it = al1().iterator();
        while (it.hasNext()) {
            ((InterfaceC1177850geC) it.next()).LIZ(f);
        }
        for (InterfaceC901630ZIo interfaceC901630ZIo : Zk1()) {
            if (!oF()) {
                interfaceC901630ZIo.Mq(-f);
            }
        }
    }

    @Override // X.InterfaceC1212260hXh
    public final void W8(float f) {
        if (!oF()) {
            return;
        }
        Iterator<T> it = Zk1().iterator();
        while (it.hasNext()) {
            ((InterfaceC901630ZIo) it.next()).Mq(f);
        }
    }

    public final int el1(StaggeredGridLayoutManager staggeredGridLayoutManager) {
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

    @Override // com.ss.android.ugc.aweme.search.common.result.recycler.BaseScrollViewController
    public final void Yk1(RecyclerView recyclerView) {
        int paddingTop;
        View view;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        WrapContentStaggeredGridLayoutManager wrapContentStaggeredGridLayoutManagerBl1 = bl1();
        if (wrapContentStaggeredGridLayoutManagerBl1 == null) {
            return;
        }
        this.g = 0;
        int iEl1 = el1(wrapContentStaggeredGridLayoutManagerBl1);
        if (iEl1 == -1) {
            this.g = 0;
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iEl1);
        this.g = fl1(iEl1, false);
        if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
            int decoratedTop = wrapContentStaggeredGridLayoutManagerBl1.getDecoratedTop(view);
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
        int i2 = -(this.g - paddingTop);
        this.g = i2;
        if (i2 > 0) {
            this.g = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0092 A[LOOP:2: B:19:0x003e->B:44:0x0092, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.search.common.result.recycler.BaseScrollViewController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1(androidx.recyclerview.widget.RecyclerView r10) {
        /*
            r9 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r9.bl1()
            androidx.recyclerview.widget.StaggeredGridLayoutManager r6 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r6
            if (r6 != 0) goto Le
            return
        Le:
            int r5 = r9.el1(r6)
            int r7 = r6.getSpanCount()
            int[] r2 = new int[r7]
            r1 = 0
            r0 = 0
        L1a:
            if (r0 >= r7) goto L21
            r2[r0] = r1
            int r0 = r0 + 1
            goto L1a
        L21:
            r6.findLastVisibleItemPositions(r2)
            r4 = -1
            r1 = 0
            r3 = -1
        L27:
            if (r1 >= r7) goto L38
            r0 = r2[r1]
            if (r3 != r4) goto L31
            r3 = r0
        L2e:
            int r1 = r1 + 1
            goto L27
        L31:
            if (r0 == r4) goto L2e
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r0)
            goto L2e
        L38:
            if (r5 == r4) goto Laa
            if (r3 == r4) goto Laa
            if (r5 > r3) goto Laa
        L3e:
            androidx.recyclerview.widget.RecyclerView$ViewHolder r8 = r10.findViewHolderForAdapterPosition(r5)
            kotlin.Lazy r0 = r9.l
            java.lang.Object r2 = r0.getValue()
            android.util.SparseIntArray r2 = (android.util.SparseIntArray) r2
            r7 = 0
            if (r8 == 0) goto La8
            android.view.View r0 = r8.itemView
            if (r0 == 0) goto La8
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L55:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
            if (r0 == 0) goto La6
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r1
            if (r1 == 0) goto La6
            boolean r0 = r1.isFullSpan()
            if (r0 == 0) goto L9b
            r0 = -2
        L64:
            r2.put(r5, r0)
            if (r8 == 0) goto L97
            android.view.View r0 = r8.itemView
            if (r0 == 0) goto L97
            int r2 = r6.getDecoratedMeasuredHeight(r0)
        L71:
            android.view.View r0 = r8.itemView
            if (r0 == 0) goto L79
            android.view.ViewGroup$LayoutParams r7 = r0.getLayoutParams()
        L79:
            boolean r0 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L95
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            int r1 = r7.topMargin
            int r0 = r7.bottomMargin
            int r1 = r1 + r0
        L84:
            int r2 = r2 + r1
            kotlin.Lazy r0 = r9.b
            java.lang.Object r0 = r0.getValue()
            android.util.SparseIntArray r0 = (android.util.SparseIntArray) r0
            r0.put(r5, r2)
            if (r5 == r3) goto Laa
            int r5 = r5 + 1
            goto L3e
        L95:
            r1 = 0
            goto L84
        L97:
            r2 = 0
            if (r8 == 0) goto L79
            goto L71
        L9b:
            int r0 = r1.getSpanIndex()
            if (r0 == r4) goto La6
            int r0 = r1.getSpanIndex()
            goto L64
        La6:
            r0 = -1
            goto L64
        La8:
            r1 = r7
            goto L55
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.result.recycler.ECScrollViewController.cl1(androidx.recyclerview.widget.RecyclerView):void");
    }

    @Override // X.InterfaceC1174560gYt
    public final int oh(int i, int i2) {
        return fl1(i2, true) - fl1(i, false);
    }

    public final void dl1(int i, List list) {
        if (list == null) {
            return;
        }
        if (i == 1) {
            this.p = false;
            this.h = 0;
        }
        if (!this.p) {
            for (int size = list.size() - 1; -1 < size; size--) {
                CommodityUIInfo uiInfo = ((SearchAggregateCommodity) list.get(size)).getUiInfo();
                if (uiInfo != null && uiInfo.getActivityCardBottom() == 1) {
                    this.p = true;
                    this.h = size + 1;
                    return;
                }
            }
        }
    }

    public final int fl1(int i, boolean z) {
        int i2;
        int i3;
        int i4 = ((SparseIntArray) this.l.getValue()).get(i);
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
                int i8 = ((SparseIntArray) this.l.getValue()).get(i6, -1);
                if ((i8 == -1 || i8 == -2 || i8 == i4) && (z || i6 != i)) {
                    int i9 = ((SparseIntArray) this.b.getValue()).get(i6);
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
}
