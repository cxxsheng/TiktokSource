package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient;

import X.AbstractC887460Ykv;
import X.C0Z91;
import X.C0ZCK;
import X.C0ZIG;
import X.C0ZIH;
import X.C0ZIK;
import X.C0ZIV;
import X.C897780Z3t;
import X.InterfaceC1177480gdb;
import X.InterfaceC899590ZAs;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.absettings.SearchFlashWhiteMobFixExperiment;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchMixAmbientAdapter implements C0ZIH {
    public final RecyclerViewAbstract LIZ;
    public final InterfaceC899590ZAs LIZIZ;
    public final C0ZCK LIZJ;
    public final InterfaceC1177480gdb LIZLLL;
    public final Function1<Integer, AbstractC887460Ykv<?>> LJ;
    public C897780Z3t LJFF;

    @Override // X.C0ZIH
    public final int LIZ() {
        return this.LIZ.getPaddingTop();
    }

    @Override // X.C0ZIH
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.C0ZIH
    public int getFirstVisibleItemPosition() {
        return this.LIZ.LJIILL();
    }

    @Override // X.C0ZIH
    public final void LJIIIZ() {
        C897780Z3t c897780Z3t = this.LJFF;
        if (c897780Z3t != null) {
            this.LIZ.LJIIL(c897780Z3t);
        }
    }

    @Override // X.C0ZIH
    public final C0Z91 LJIIJ() {
        C0ZCK c0zck = this.LIZJ;
        if (c0zck != null) {
            return c0zck.O();
        }
        return null;
    }

    @Override // X.C0ZIH
    public final AppBarLayout LJIILL() {
        InterfaceC899590ZAs interfaceC899590ZAs = this.LIZIZ;
        if (interfaceC899590ZAs != null) {
            return interfaceC899590ZAs.LJIILL();
        }
        return null;
    }

    @Override // X.C0ZIH
    public final int LJ() {
        AppBarLayout appBarLayoutLJIILL;
        InterfaceC899590ZAs interfaceC899590ZAs = this.LIZIZ;
        if (interfaceC899590ZAs != null && (appBarLayoutLJIILL = interfaceC899590ZAs.LJIILL()) != null) {
            return appBarLayoutLJIILL.getHeight();
        }
        return 0;
    }

    @Override // X.C0ZIH
    public final int computeVerticalScrollOffset() {
        if (SearchFlashWhiteMobFixExperiment.LIZ()) {
            return this.LIZ.computeVerticalScrollOffset();
        }
        return -this.LIZ.computeVerticalScrollOffset();
    }

    @Override // X.C0ZIH
    public final void LJI(View.OnLayoutChangeListener onLayoutChangeListener) {
        if (onLayoutChangeListener != null) {
            this.LIZ.LJIIJ(onLayoutChangeListener);
        }
    }

    @Override // X.C0ZIH
    public final void LJII(C0ZIV c0ziv) {
        this.LIZ.LJIILIIL(c0ziv);
    }

    @Override // X.C0ZIH
    public final int LJIIIIZZ(int i) {
        return this.LIZ.LJIIIIZZ(i);
    }

    @Override // X.C0ZIH
    public final void LJFF(C0ZIK c0zik) {
        InterfaceC899590ZAs interfaceC899590ZAs;
        AppBarLayout appBarLayoutLJIILL;
        if (c0zik != null && (interfaceC899590ZAs = this.LIZIZ) != null && (appBarLayoutLJIILL = interfaceC899590ZAs.LJIILL()) != null) {
            appBarLayoutLJIILL.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) c0zik);
        }
    }

    @Override // X.C0ZIH
    public final AbstractC887460Ykv LIZJ(int i) {
        Function1<Integer, AbstractC887460Ykv<?>> function1 = this.LJ;
        if (function1 != null) {
            return function1.invoke(Integer.valueOf(i));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Z3t, com.ss.android.ugc.aweme.flowfeed.utils.w, java.lang.Object] */
    @Override // X.C0ZIH
    public final void LIZLLL(final C0ZIG c0zig) {
        ?? r2 = new w() { // from class: X.0Z3t
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
            public final void LIZIZ(int i, int i2) {
                C897800Z3v c897800Z3v = c0zig;
                if (c897800Z3v != null) {
                    c897800Z3v.LIZ();
                }
            }
        };
        this.LJFF = r2;
        RecyclerViewAbstract recyclerViewAbstract = this.LIZ;
        Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.utils.OnScrollListener");
        recyclerViewAbstract.LJIILLIIL(r2);
    }

    @Override // X.C0ZIH
    public final void LJIIJJI(HashMap<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ.LJIILJJIL(map, new SearchMixAmbientAdapter$recordItemHeight$1(this));
        Set<Integer> setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchMixAmbientAdapter(RecyclerViewAbstract rvAbstract, InterfaceC899590ZAs interfaceC899590ZAs, C0ZCK c0zck, InterfaceC1177480gdb scrollViewController, Function1<? super Integer, ? extends AbstractC887460Ykv<?>> function1) {
        Intrinsics.checkNotNullParameter(rvAbstract, "rvAbstract");
        Intrinsics.checkNotNullParameter(scrollViewController, "scrollViewController");
        this.LIZ = rvAbstract;
        this.LIZIZ = interfaceC899590ZAs;
        this.LIZJ = c0zck;
        this.LIZLLL = scrollViewController;
        this.LJ = function1;
    }
}
