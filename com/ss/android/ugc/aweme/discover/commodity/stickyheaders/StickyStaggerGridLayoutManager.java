package com.ss.android.ugc.aweme.discover.commodity.stickyheaders;

import X.C0O4E;
import X.C0Z8H;
import X.C1183010gmW;
import X.C1192810h2K;
import X.C1192840h2N;
import X.InterfaceC1094930eUS;
import X.InterfaceC1192850h2O;
import X.InterfaceC1192860h2P;
import X.InterfaceC891070Yqk;
import X.InterfaceC901700ZIv;
import X.RunnableC1192830h2M;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class StickyStaggerGridLayoutManager extends StaggeredGridLayoutManager implements InterfaceC891070Yqk, C0O4E {
    public final InterfaceC1094930eUS a;
    public C1192810h2K b;
    public final List<Integer> c;
    public InterfaceC1192850h2O d;
    public final int[] e;
    public C1192840h2N f;
    public boolean g;
    public final List<InterfaceC901700ZIv> h;
    public boolean i;
    public C1183010gmW j;
    public C0Z8H k;
    public InterfaceC1192860h2P l;

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.i && super.canScrollVertically()) {
            return true;
        }
        return false;
    }

    public final void LJIILLIIL() {
        ((ArrayList) this.c).clear();
        List<Integer> listLIZ = this.a.LIZ();
        if (listLIZ == null) {
            C1192810h2K c1192810h2K = this.b;
            if (c1192810h2K != null) {
                Intrinsics.checkNotNull(c1192810h2K);
                c1192810h2K.LJ = this.c;
                return;
            }
            return;
        }
        ((ArrayList) this.c).addAll(listLIZ);
        C1192810h2K c1192810h2K2 = this.b;
        if (c1192810h2K2 != null) {
            Intrinsics.checkNotNull(c1192810h2K2);
            c1192810h2K2.LJ = this.c;
        }
    }

    public final Map<Integer, View> LJIJI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            int position = getPosition(childAt);
            if (((ArrayList) this.c).contains(Integer.valueOf(position))) {
                linkedHashMap.put(Integer.valueOf(position), childAt);
            }
        }
        return linkedHashMap;
    }

    public final void LJIJJ() {
        C1192810h2K c1192810h2K = this.b;
        boolean z = true;
        if (c1192810h2K != null) {
            c1192810h2K.LJI = -1;
            c1192810h2K.LJFF = true;
            ViewGroup viewGroupLIZIZ = c1192810h2K.LIZIZ();
            if (viewGroupLIZIZ != null) {
                TimonTransmit.android_view_View_post(viewGroupLIZIZ, new RunnableC1192830h2M(c1192810h2K, -1));
            }
        }
        C1192810h2K c1192810h2K2 = this.b;
        if (c1192810h2K2 != null) {
            int i = findFirstVisibleItemPositions(this.e)[0];
            Map<Integer, View> mapLJIJI = LJIJI();
            C1192840h2N c1192840h2N = this.f;
            if (findFirstCompletelyVisibleItemPositions(this.e)[0] != 0) {
                z = false;
            }
            c1192810h2K2.LJ(i, mapLJIJI, c1192840h2N, z);
        }
    }

    @Override // X.InterfaceC891070Yqk
    public final void LJI(C0Z8H cardBindData) {
        Intrinsics.checkNotNullParameter(cardBindData, "cardBindData");
        this.k = cardBindData;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        super.scrollToPositionWithOffset(i, 0);
    }

    @Override // X.C0O4E
    public final void LJIIJJI(C1183010gmW c1183010gmW) {
        if (c1183010gmW == null) {
            c1183010gmW = new C1183010gmW();
        }
        this.j = c1183010gmW;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void detachAndScrapAttachedViews(RecyclerView.Recycler recycler) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        C1183010gmW c1183010gmW = this.j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.detachAndScrapAttachedViews(recycler);
        c1183010gmW.LJFF = System.currentTimeMillis() - jCurrentTimeMillis;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void removeAndRecycleAllViews(RecyclerView.Recycler recycler) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        super.removeAndRecycleAllViews(recycler);
        C1192810h2K c1192810h2K = this.b;
        if (c1192810h2K != null) {
            Intrinsics.checkNotNull(c1192810h2K);
            c1192810h2K.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickyStaggerGridLayoutManager(InterfaceC1094930eUS mStickyHeaderPositionsProvider) {
        super(2, 1);
        Intrinsics.checkNotNullParameter(mStickyHeaderPositionsProvider, "mStickyHeaderPositionsProvider");
        this.a = mStickyHeaderPositionsProvider;
        this.c = new ArrayList();
        this.e = new int[2];
        this.h = new ArrayList();
        this.i = true;
        this.j = new C1183010gmW();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.addView(view);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.k;
        if (c0z8h != null) {
            c0z8h.LJIIJ = jCurrentTimeMillis2;
        }
        this.j.LJ += jCurrentTimeMillis2;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onLayoutCompleted(state);
        this.g = false;
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            ((InterfaceC901700ZIv) it.next()).LIZIZ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView view) {
        Object objFindViewById;
        Activity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = new C1192840h2N(view);
        InterfaceC1192860h2P interfaceC1192860h2P = null;
        C1192810h2K c1192810h2K = new C1192810h2K(null, view);
        this.b = c1192810h2K;
        Intrinsics.checkNotNull(c1192810h2K);
        c1192810h2K.LJII = this.d;
        if (((ArrayList) this.c).size() > 0) {
            C1192810h2K c1192810h2K2 = this.b;
            Intrinsics.checkNotNull(c1192810h2K2);
            c1192810h2K2.LJ = this.c;
            LJIJJ();
        }
        super.onAttachedToWindow(view);
        Context context = view.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            objFindViewById = activity.findViewById(R.id.f_);
        } else {
            objFindViewById = null;
        }
        if (objFindViewById instanceof InterfaceC1192860h2P) {
            interfaceC1192860h2P = (InterfaceC1192860h2P) objFindViewById;
        }
        this.l = interfaceC1192860h2P;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.addView(view, i);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.k;
        if (c0z8h != null) {
            c0z8h.LJIIJ = jCurrentTimeMillis2;
        }
        this.j.LJ += jCurrentTimeMillis2;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView view, RecyclerView.Recycler recycler) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        C1192810h2K c1192810h2K = this.b;
        if (c1192810h2K != null) {
            Intrinsics.checkNotNull(c1192810h2K);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c1192810h2K.LIZ.getViewTreeObserver(), c1192810h2K.LJIIIIZZ);
        }
        super.onDetachedFromWindow(view, recycler);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        long measureCost;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        C1183010gmW c1183010gmW = this.j;
        long measureStartCurTimeMillis = 0;
        c1183010gmW.LIZIZ = 0L;
        c1183010gmW.LIZJ = 0L;
        c1183010gmW.LIZLLL = 0L;
        c1183010gmW.LJ = 0L;
        c1183010gmW.LJFF = 0L;
        c1183010gmW.LJI = 0L;
        c1183010gmW.LJII = 0L;
        c1183010gmW.LJIIIIZZ = 0L;
        c1183010gmW.LJIIIZ = 0L;
        c1183010gmW.LJIIJ = 0L;
        c1183010gmW.LJIIJJI = 0L;
        c1183010gmW.LJIILL = 0L;
        c1183010gmW.LJIILLIIL = 0L;
        c1183010gmW.LJIIZILJ = 0L;
        InterfaceC1192860h2P interfaceC1192860h2P = this.l;
        if (interfaceC1192860h2P != null) {
            measureCost = interfaceC1192860h2P.getMeasureCost();
        } else {
            measureCost = 0;
        }
        c1183010gmW.LIZIZ = measureCost;
        C1183010gmW c1183010gmW2 = this.j;
        InterfaceC1192860h2P interfaceC1192860h2P2 = this.l;
        if (interfaceC1192860h2P2 != null) {
            measureStartCurTimeMillis = interfaceC1192860h2P2.getMeasureStartCurTimeMillis();
        }
        c1183010gmW2.LIZ = measureStartCurTimeMillis;
        C1183010gmW c1183010gmW3 = this.j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onLayoutChildren(recycler, state);
        if (this.g) {
            super.onLayoutChildren(recycler, state);
        }
        LJIILLIIL();
        if (this.b != null) {
            LJIJJ();
        }
        c1183010gmW3.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public final void measureChildWithMargins(View child, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.measureChildWithMargins(child, i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.k;
        if (c0z8h != null) {
            c0z8h.LJIIJJI = jCurrentTimeMillis2;
        }
        this.j.LJI += jCurrentTimeMillis2;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIIZILJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.stickyheaders.StickyStaggerGridLayoutManager", "com_ss_android_ugc_aweme_discover_commodity_stickyheaders_StickyStaggerGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.stickyheaders.StickyStaggerGridLayoutManager", "com_ss_android_ugc_aweme_discover_commodity_stickyheaders_StickyStaggerGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LJIIZILJ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
        if (Math.abs(iScrollHorizontallyBy) > 0 && this.b != null) {
            C1192810h2K c1192810h2K = this.b;
            Intrinsics.checkNotNull(c1192810h2K);
            boolean z = false;
            int i2 = findFirstVisibleItemPositions(this.e)[0];
            Map<Integer, View> mapLJIJI = LJIJI();
            C1192840h2N c1192840h2N = this.f;
            if (findFirstCompletelyVisibleItemPositions(this.e)[0] == 0) {
                z = true;
            }
            c1192810h2K.LJ(i2, mapLJIJI, c1192840h2N, z);
        }
        return iScrollHorizontallyBy;
    }

    public final int LJIJ(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z = false;
        if (!this.i) {
            return 0;
        }
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        if (Math.abs(iScrollVerticallyBy) > 0 && this.b != null) {
            C1192810h2K c1192810h2K = this.b;
            Intrinsics.checkNotNull(c1192810h2K);
            int i2 = findFirstVisibleItemPositions(this.e)[0];
            Map<Integer, View> mapLJIJI = LJIJI();
            C1192840h2N c1192840h2N = this.f;
            if (findFirstCompletelyVisibleItemPositions(this.e)[0] == 0) {
                z = true;
            }
            c1192810h2K.LJ(i2, mapLJIJI, c1192840h2N, z);
        }
        return iScrollVerticallyBy;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void layoutDecoratedWithMargins(View child, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(child, "child");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.layoutDecoratedWithMargins(child, i, i2, i3, i4);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.k;
        if (c0z8h != null) {
            c0z8h.LJIIL = jCurrentTimeMillis2;
        }
        this.j.LJII += jCurrentTimeMillis2;
    }
}
