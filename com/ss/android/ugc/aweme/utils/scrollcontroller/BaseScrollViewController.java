package com.ss.android.ugc.aweme.utils.scrollcontroller;

import X.C0ZIT;
import X.InterfaceC1177850geC;
import X.InterfaceC901630ZIo;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.utils.scrollcontroller.BaseScrollViewController;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class BaseScrollViewController<T extends RecyclerView.LayoutManager, D> extends C0ZIT {
    public int d;
    public int e;
    public WeakReference<RecyclerView> f;
    public WeakReference<AppBarLayout> g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // X.InterfaceC1177480gdb
    public abstract void Va();

    public abstract void Yk1(RecyclerView recyclerView);

    public void Zk1(int i) {
    }

    public abstract void fl1(RecyclerView recyclerView);

    @Override // X.InterfaceC1177480gdb
    public DoubleBallSwipeRefreshLayout refreshLayout() {
        return null;
    }

    @Override // X.InterfaceC1177480gdb
    public final int A10() {
        return -this.d;
    }

    @Override // X.C0ZIT, X.InterfaceC1177480gdb
    public int ra() {
        return this.a;
    }

    @Override // X.InterfaceC1177480gdb
    public void reset() {
        al1().clear();
    }

    @Override // X.InterfaceC1177480gdb
    public AppBarLayout Pa() {
        WeakReference<AppBarLayout> weakReference = this.g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final SparseIntArray al1() {
        return (SparseIntArray) this.h.getValue();
    }

    public final Set<InterfaceC901630ZIo> bl1() {
        return (Set) this.l.getValue();
    }

    public final Set<InterfaceC1177850geC> dl1() {
        return (Set) this.k.getValue();
    }

    public final RecyclerView gl1() {
        WeakReference<RecyclerView> weakReference = this.f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.InterfaceC1177480gdb
    public final void release() {
        dl1().clear();
        reset();
    }

    public T el1() {
        T t2;
        RecyclerView recyclerViewGl1 = gl1();
        if (recyclerViewGl1 != null) {
            t2 = (T) recyclerViewGl1.getLayoutManager();
        } else {
            t2 = null;
        }
        if (t2 instanceof RecyclerView.LayoutManager) {
            return t2;
        }
        return null;
    }

    public void refresh() {
        reset();
        RecyclerView recyclerViewGl1 = gl1();
        if (recyclerViewGl1 != null) {
            recyclerViewGl1.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: X.0ZIg
                public final /* synthetic */ BaseScrollViewController<T, D> a;

                {
                    this.a = this;
                }

                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    RecyclerView recyclerViewGl12 = this.a.gl1();
                    if (recyclerViewGl12 != null) {
                        BaseScrollViewController<T, D> baseScrollViewController = this.a;
                        baseScrollViewController.fl1(recyclerViewGl12);
                        baseScrollViewController.Va();
                        recyclerViewGl12.removeOnLayoutChangeListener(this);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1177480gdb
    public int Zf() {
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

    public BaseScrollViewController() {
        new ArrayList();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(599));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1055));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1054));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(601));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(600));
    }

    @Override // X.InterfaceC1177480gdb
    public final void Ye(InterfaceC901630ZIo scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        bl1().remove(scrollListener);
    }

    @Override // X.InterfaceC1177480gdb
    public final void ng(InterfaceC901630ZIo scrollListener) {
        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
        bl1().add(scrollListener);
    }

    @Override // X.InterfaceC1177480gdb
    public final void Gg(Set<InterfaceC1177850geC> mScrollViews) {
        Intrinsics.checkNotNullParameter(mScrollViews, "mScrollViews");
        Iterator<InterfaceC1177850geC> it = mScrollViews.iterator();
        while (it.hasNext()) {
            dl1().remove(it.next());
        }
    }

    public final int cl1(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }
        return 0;
    }

    @Override // X.InterfaceC1177480gdb
    public final void x6(InterfaceC1177850geC scrollViewHolder) {
        Intrinsics.checkNotNullParameter(scrollViewHolder, "scrollViewHolder");
        dl1().contains(scrollViewHolder);
        dl1().add(scrollViewHolder);
    }

    @Override // X.InterfaceC1177480gdb
    public void rW0(RecyclerView recyclerView, AppBarLayout appBarLayout) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        RecyclerView recyclerViewGl1 = gl1();
        if (recyclerViewGl1 != null) {
            recyclerViewGl1.removeOnScrollListener((RecyclerView.OnScrollListener) this.i.getValue());
        }
        AppBarLayout appBarLayoutPa = Pa();
        if (appBarLayoutPa != null) {
            appBarLayoutPa.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.j.getValue());
        }
        this.f = new WeakReference<>(recyclerView);
        this.g = new WeakReference<>(appBarLayout);
        if (el1() == null) {
            return;
        }
        recyclerView.addOnScrollListener((RecyclerView.OnScrollListener) this.i.getValue());
        appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.j.getValue());
    }
}
