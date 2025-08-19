package com.ss.android.ugc.aweme.utils.scrollcontroller;

import X.C0YYE;
import X.C0ZIR;
import X.C874120YAt;
import X.InterfaceC884120YfX;
import X.InterfaceC891850Ys0;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotSearchScrollViewController extends BaseScrollViewController<CachalotLayoutManager, C0YYE> {

    /* renamed from: m, reason: collision with root package name */
    public final C874120YAt f13667m;
    public final Lazy n;
    public final C0ZIR o;

    @Override // X.InterfaceC1177480gdb
    public final boolean z20() {
        return true;
    }

    public CachalotSearchScrollViewController() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void reset() {
        super.reset();
        ((SparseIntArray) this.n.getValue()).clear();
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    /* renamed from: il1, reason: merged with bridge method [inline-methods] */
    public final CachalotLayoutManager el1() {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerViewGl1 = gl1();
        if (recyclerViewGl1 != null) {
            layoutManager = recyclerViewGl1.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (!(layoutManager instanceof CachalotLayoutManager)) {
            return null;
        }
        return (CachalotLayoutManager) layoutManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Va() {
        /*
            r5 = this;
            com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager r0 = r5.el1()
            if (r0 == 0) goto L33
            X.0YAt r0 = r5.f13667m
            r4 = 0
            if (r0 == 0) goto L31
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r3 = r0.iterator()
        L13:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto L52
            java.lang.Object r1 = r3.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L13
        L22:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L27
            r2 = r1
        L27:
            X.0Ys0 r2 = (X.InterfaceC891850Ys0) r2
            if (r2 == 0) goto L31
            int r0 = r2.LIZIZ()
            if (r0 != 0) goto L33
        L31:
            r5.d = r4
        L33:
            int r0 = r5.d
            float r3 = (float) r0
            int r0 = r5.e
            float r0 = (float) r0
            float r3 = r3 + r0
            java.util.Set r0 = r5.dl1()
            java.util.Iterator r1 = r0.iterator()
        L42:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r1.next()
            X.0geC r0 = (X.InterfaceC1177850geC) r0
            r0.LIZ(r3)
            goto L42
        L52:
            r1 = r2
            goto L22
        L54:
            java.util.Set r0 = r5.bl1()
            java.util.Iterator r2 = r0.iterator()
        L5c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6d
            java.lang.Object r1 = r2.next()
            X.0ZIo r1 = (X.InterfaceC901630ZIo) r1
            float r0 = -r3
            r1.Mq(r0)
            goto L5c
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.scrollcontroller.CachalotSearchScrollViewController.Va():void");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ZIR] */
    public CachalotSearchScrollViewController(C874120YAt c874120YAt) {
        this.f13667m = c874120YAt;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(602));
        this.o = new Runnable() { // from class: X.0ZIR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.dl1().isEmpty()) {
                    RecyclerView recyclerViewGl1 = this.a.gl1();
                    if (recyclerViewGl1 != null) {
                        this.a.fl1(recyclerViewGl1);
                    }
                    RecyclerView recyclerViewGl12 = this.a.gl1();
                    if (recyclerViewGl12 != null) {
                        this.a.Yk1(recyclerViewGl12);
                    }
                    this.a.Va();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    public final void Yk1(RecyclerView recyclerView) {
        Object next;
        int firstVisibleItemPosition;
        int paddingTop;
        View view;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        CachalotLayoutManager cachalotLayoutManagerEl1 = el1();
        if (cachalotLayoutManagerEl1 == null) {
            return;
        }
        this.d = 0;
        C874120YAt c874120YAt = this.f13667m;
        if (c874120YAt != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (firstVisibleItemPosition = interfaceC891850Ys0.getFirstVisibleItemPosition()) != -1) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(firstVisibleItemPosition);
                this.d = hl1(firstVisibleItemPosition, false);
                if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                    int decoratedTop = cachalotLayoutManagerEl1.getDecoratedTop(view);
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
                    return;
                }
                return;
            }
        }
        this.d = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ec  */
    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fl1(androidx.recyclerview.widget.RecyclerView r10) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.scrollcontroller.CachalotSearchScrollViewController.fl1(androidx.recyclerview.widget.RecyclerView):void");
    }

    @Override // X.InterfaceC1177480gdb
    public final int oh(int i, int i2) {
        return hl1(i2, true) - hl1(i, false);
    }

    public final int hl1(int i, boolean z) {
        int i2 = ((SparseIntArray) this.n.getValue()).get(i);
        if (i2 == -1) {
            i2 = 0;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = ((SparseIntArray) this.n.getValue()).get(i7, -1);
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

    @Override // com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController, X.InterfaceC1177480gdb
    public final void rW0(RecyclerView recyclerView, AppBarLayout appBarLayout) {
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        Object next2;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        C874120YAt c874120YAt = this.f13667m;
        Object obj = null;
        if (c874120YAt != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC891850Ys0)) {
                next2 = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
            if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ2 = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                interfaceC884120YfXLJJLIIIJJIZ2.LIZLLL(this.o);
            }
        }
        C874120YAt c874120YAt2 = this.f13667m;
        if (c874120YAt2 != null) {
            Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys02 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys02.LJJLIIIJJIZ()) != null) {
                interfaceC884120YfXLJJLIIIJJIZ.LJII(this.o);
            }
        }
        super.rW0(recyclerView, appBarLayout);
    }
}
