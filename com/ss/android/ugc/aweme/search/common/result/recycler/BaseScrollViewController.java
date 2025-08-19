package com.ss.android.ugc.aweme.search.common.result.recycler;

import X.InterfaceC1174560gYt;
import X.InterfaceC1177850geC;
import X.InterfaceC901630ZIo;
import android.util.SparseIntArray;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseScrollViewController<T extends RecyclerView.LayoutManager, D> extends ViewModel implements InterfaceC1174560gYt {
    public WeakReference<RecyclerView> a;
    public int c;
    public WeakReference<AppBarLayout> d;
    public ECSearchBizScene e;
    public int g;
    public int h;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(681));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 821));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(683));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(682));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 822));

    public abstract void Yk1(RecyclerView recyclerView);

    public abstract void cl1(RecyclerView recyclerView);

    @Override // X.InterfaceC1174560gYt
    public final int ra() {
        return this.h;
    }

    @Override // X.InterfaceC1174560gYt
    public final AppBarLayout Pa() {
        WeakReference<AppBarLayout> weakReference = this.d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final Set<InterfaceC901630ZIo> Zk1() {
        return (Set) this.j.getValue();
    }

    public final Set<InterfaceC1177850geC> al1() {
        return (Set) this.i.getValue();
    }

    @Override // X.InterfaceC1174560gYt
    public final void release() {
        reset();
        al1().clear();
    }

    @Override // X.InterfaceC1174560gYt
    public final void reset() {
        ((SparseIntArray) this.b.getValue()).clear();
    }

    public final T bl1() {
        T t2;
        RecyclerView recyclerView;
        WeakReference<RecyclerView> weakReference = this.a;
        if (weakReference != null && (recyclerView = weakReference.get()) != null) {
            t2 = (T) recyclerView.getLayoutManager();
        } else {
            t2 = null;
        }
        if (t2 instanceof RecyclerView.LayoutManager) {
            return t2;
        }
        return null;
    }

    @Override // X.InterfaceC1174560gYt
    public final int Zf() {
        AppBarLayout appBarLayoutPa = Pa();
        if (appBarLayoutPa == null) {
            return 0;
        }
        if (appBarLayoutPa.getHeight() > 0) {
            return appBarLayoutPa.getHeight();
        }
        if (appBarLayoutPa.getMeasuredHeight() > 0) {
            return appBarLayoutPa.getMeasuredHeight();
        }
        appBarLayoutPa.measure(0, 0);
        return appBarLayoutPa.getMeasuredHeight();
    }

    @Override // X.InterfaceC1174560gYt
    public final void Ye(InterfaceC901630ZIo scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        Zk1().remove(scrollListener);
    }

    @Override // X.InterfaceC1174560gYt
    public final void ng(InterfaceC901630ZIo scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        Zk1().add(scrollListener);
    }

    @Override // X.InterfaceC1174560gYt
    public final void Gg(Set<InterfaceC1177850geC> scrollViews) {
        Intrinsics.checkNotNullParameter(scrollViews, "scrollViews");
        Iterator<InterfaceC1177850geC> it = scrollViews.iterator();
        while (it.hasNext()) {
            al1().remove(it.next());
        }
    }

    @Override // X.InterfaceC1174560gYt
    public final void x6(InterfaceC1177850geC scrollViewHolder) {
        Intrinsics.checkNotNullParameter(scrollViewHolder, "scrollViewHolder");
        al1().contains(scrollViewHolder);
        al1().add(scrollViewHolder);
    }
}
