package com.ss.android.ugc.aweme.search.common.result;

import X.C0O4E;
import X.C1183010gmW;
import X.C1192810h2K;
import X.C1192840h2N;
import X.InterfaceC1094990eUY;
import X.InterfaceC1192850h2O;
import X.RunnableC1192830h2M;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class WrapContentStaggeredGridLayoutManager extends StaggeredGridLayoutManager implements C0O4E {
    public final InterfaceC1094990eUY a;
    public C1192810h2K b;
    public final List<Integer> c;
    public InterfaceC1192850h2O d;
    public final int[] e;
    public C1192840h2N f;
    public final boolean g;
    public WeakReference<Fragment> h;
    public boolean i;
    public C1183010gmW j;

    public /* synthetic */ WrapContentStaggeredGridLayoutManager() {
        this(null);
    }

    public final void LJIILLIIL() {
        List<Integer> listLIZ;
        ((ArrayList) this.c).clear();
        InterfaceC1094990eUY interfaceC1094990eUY = this.a;
        if (interfaceC1094990eUY != null && (listLIZ = interfaceC1094990eUY.LIZ()) != null) {
            ((ArrayList) this.c).addAll(listLIZ);
            C1192810h2K c1192810h2K = this.b;
            if (c1192810h2K != null) {
                Intrinsics.checkNotNull(c1192810h2K);
                c1192810h2K.LJ = this.c;
                return;
            }
            return;
        }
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

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onLayoutCompleted(state);
        this.i = false;
    }

    public WrapContentStaggeredGridLayoutManager(InterfaceC1094990eUY interfaceC1094990eUY) {
        super(2, 1);
        this.a = interfaceC1094990eUY;
        this.c = new ArrayList();
        this.e = new int[2];
        this.g = true;
        this.j = new C1183010gmW();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.addView(view);
        C1183010gmW c1183010gmW = this.j;
        if (c1183010gmW != null) {
            c1183010gmW.LJ += SystemClock.uptimeMillis() - jUptimeMillis;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void detachAndScrapAttachedViews(RecyclerView.Recycler recycler) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.detachAndScrapAttachedViews(recycler);
        C1183010gmW c1183010gmW = this.j;
        if (c1183010gmW != null) {
            c1183010gmW.LJFF += SystemClock.uptimeMillis() - jUptimeMillis;
        }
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

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView view) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = new C1192840h2N(view);
        WeakReference<Fragment> weakReference = this.h;
        if (weakReference != null) {
            fragment = weakReference.get();
        } else {
            fragment = null;
        }
        C1192810h2K c1192810h2K = new C1192810h2K(fragment, view);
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
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            super.onLayoutChildren(recycler, state);
            if (this.i) {
                super.onLayoutChildren(recycler, state);
            }
            LJIILLIIL();
            if (this.b != null) {
                LJIJJ();
            }
            C1183010gmW c1183010gmW = this.j;
            if (c1183010gmW != null) {
                c1183010gmW.LIZLLL += SystemClock.uptimeMillis() - jUptimeMillis;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.wra7", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIIZILJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.wra7", "com_ss_android_ugc_aweme_search_common_result_WrapContentStaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIJ(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.wra7", "com_ss_android_ugc_aweme_search_common_result_WrapContentStaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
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
        if (!this.g) {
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
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.layoutDecoratedWithMargins(child, i, i2, i3, i4);
        C1183010gmW c1183010gmW = this.j;
        if (c1183010gmW != null) {
            c1183010gmW.LJII += SystemClock.uptimeMillis() - jUptimeMillis;
        }
    }
}
