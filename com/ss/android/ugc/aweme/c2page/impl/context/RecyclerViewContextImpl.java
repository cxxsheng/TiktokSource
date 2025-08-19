package com.ss.android.ugc.aweme.c2page.impl.context;

import X.C1B63;
import X.C1B66;
import X.C1BCQ;
import X.InterfaceC2202461B1t;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.c2page.impl.adapter.C2FeedPageListAdapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RecyclerViewContextImpl implements C1B63 {
    public final C2Feed LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(70));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(142));
    public Function0<Unit> LIZLLL = AFLambdaS344S0000000_46.get$arr$(110);

    @Override // X.C1B63
    public final void LJ() {
        this.LIZLLL.invoke();
    }

    @Override // X.C1B63
    public final void LJFF() {
        C2Feed c2Feed = this.LIZ;
        if (c2Feed != null) {
            c2Feed.u = true;
        }
    }

    @Override // X.C1B63
    public final void LIZ() {
        RecyclerView recyclerView;
        C2Feed c2Feed = this.LIZ;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    @Override // X.C1B63
    public final C2FeedState LJIIIIZZ() {
        C2Feed c2Feed = this.LIZ;
        if (c2Feed != null) {
            return c2Feed.p;
        }
        return null;
    }

    @Override // X.C1B63
    public final List<String> LJIIIZ() {
        return CollectionsKt___CollectionsKt.toList((Set) this.LIZJ.getValue());
    }

    @Override // X.C1B63
    public final OScrollStateHelper LJIIJJI() {
        C2Feed c2Feed = this.LIZ;
        if (c2Feed != null) {
            return c2Feed.o;
        }
        return null;
    }

    @Override // X.C1B63
    public final RecyclerView getRecyclerView() {
        C2Feed c2Feed = this.LIZ;
        if (c2Feed != null) {
            return c2Feed.getRecyclerView();
        }
        return null;
    }

    @Override // X.C1B63
    public final List<C2ItemViewHolder> LJI() {
        HashMap map = (HashMap) this.LIZIZ.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) ((Map.Entry) it.next()).getValue()).get();
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.C1B63
    public final C2ItemViewHolder LIZJ(String str) {
        Reference reference;
        if (str == null || (reference = (Reference) ((HashMap) this.LIZIZ.getValue()).get(str)) == null) {
            return null;
        }
        return (C2ItemViewHolder) reference.get();
    }

    @Override // X.C1B63
    public final void LIZLLL(C1B66 listener) {
        List<InterfaceC2202461B1t> list;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2Feed c2Feed = this.LIZ;
        if (c2Feed != null && (list = c2Feed.l) != null) {
            ((ArrayList) list).add(listener);
        }
    }

    @Override // X.C1B63
    public final void LJIIJ(RecyclerView.OnScrollListener listener) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2Feed c2Feed = this.LIZ;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            recyclerView.removeOnScrollListener(listener);
        }
    }

    @Override // X.C1B63
    public final void addOnScrollListener(RecyclerView.OnScrollListener listener) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2Feed c2Feed = this.LIZ;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(listener);
        }
    }

    @Override // X.C1B63
    public final void notifyItemChanged(int i) {
        RecyclerView recyclerView;
        C2Feed c2Feed = this.LIZ;
        RecyclerView.Adapter adapter = null;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C2FeedPageListAdapter) && adapter != null) {
            adapter.notifyItemChanged(i);
        }
    }

    public RecyclerViewContextImpl(C2Feed c2Feed) {
        this.LIZ = c2Feed;
    }

    @Override // X.C1B63
    public final void LIZIZ(C1BCQ listener) {
        C2FeedPageListAdapter c2FeedPageListAdapter;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2Feed c2Feed = this.LIZ;
        RecyclerView.Adapter adapter = null;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C2FeedPageListAdapter) && (c2FeedPageListAdapter = (C2FeedPageListAdapter) adapter) != null) {
            ArrayList<C1BCQ> arrayList = c2FeedPageListAdapter.e;
            if (arrayList.contains(listener)) {
                Intrinsics.checkNotNull(listener);
                arrayList.remove(listener);
            }
        }
    }

    @Override // X.C1B63
    public final void LJII(C1BCQ listener) {
        C2FeedPageListAdapter c2FeedPageListAdapter;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2Feed c2Feed = this.LIZ;
        RecyclerView.Adapter adapter = null;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C2FeedPageListAdapter) && (c2FeedPageListAdapter = (C2FeedPageListAdapter) adapter) != null) {
            ArrayList<C1BCQ> arrayList = c2FeedPageListAdapter.e;
            if (!arrayList.contains(listener)) {
                Intrinsics.checkNotNull(listener);
                arrayList.add(listener);
            }
        }
    }
}
