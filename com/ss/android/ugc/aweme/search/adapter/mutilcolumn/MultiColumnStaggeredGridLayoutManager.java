package com.ss.android.ugc.aweme.search.adapter.mutilcolumn;

import X.C0O4E;
import X.C0Z7E;
import X.C0Z8H;
import X.C0Z8N;
import X.C1183010gmW;
import X.InterfaceC1192920h2V;
import X.InterfaceC891070Yqk;
import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.ui.WrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.settings.SearchMixMultiColumnScrollFixSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class MultiColumnStaggeredGridLayoutManager extends WrapStaggeredGridLayoutManager implements C0O4E, C0Z8N, InterfaceC891070Yqk {
    public C1183010gmW a;
    public C0Z8H b;

    @Override // X.C0O4E
    public final void LJIIJJI(C1183010gmW c1183010gmW) {
        this.a = c1183010gmW;
    }

    @Override // X.C0Z8N
    public final void LIZIZ(InterfaceC1192920h2V listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        throw null;
    }

    @Override // X.C0Z8N
    public final void LIZLLL(C0Z7E listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC891070Yqk
    public final void LJI(C0Z8H cardBindData) {
        Intrinsics.checkNotNullParameter(cardBindData, "cardBindData");
        this.b = cardBindData;
    }

    @Override // X.C0Z8N
    public final void LJII(InterfaceC1192920h2V listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        throw null;
    }

    @Override // X.C0Z8N
    public final void LJIILL(C0Z7E listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        ((Boolean) SearchMixMultiColumnScrollFixSettings.LIZ.getValue()).booleanValue();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.addView(view);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.b;
        if (c0z8h != null) {
            c0z8h.LJIIJ = jCurrentTimeMillis2;
        }
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJ += jCurrentTimeMillis2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void detachAndScrapAttachedViews(RecyclerView.Recycler recycler) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        long jUptimeMillis = SystemClock.uptimeMillis();
        super.detachAndScrapAttachedViews(recycler);
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJFF += SystemClock.uptimeMillis() - jUptimeMillis;
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.WrapStaggeredGridLayoutManager, androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        SystemClock.uptimeMillis();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.addView(view, i);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.b;
        if (c0z8h != null) {
            c0z8h.LJIIJ = jCurrentTimeMillis2;
        }
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJ += jCurrentTimeMillis2;
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == -1) {
            return;
        }
        super.onItemsAdded(recyclerView, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.WrapStaggeredGridLayoutManager, androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            SystemClock.uptimeMillis();
            this.b = null;
            throw null;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.mutilcolumn.MultiColumnStaggeredGridLayoutManager", "com_ss_android_ugc_aweme_search_adapter_mutilcolumn_MultiColumnStaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public final void measureChildWithMargins(View child, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.measureChildWithMargins(child, i, i2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.b;
        if (c0z8h != null) {
            c0z8h.LJIIJJI = jCurrentTimeMillis2;
        }
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJI += jCurrentTimeMillis2;
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == -1) {
            return;
        }
        super.onItemsUpdated(recyclerView, i, i2, obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void layoutDecoratedWithMargins(View child, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(child, "child");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.layoutDecoratedWithMargins(child, i, i2, i3, i4);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C0Z8H c0z8h = this.b;
        if (c0z8h != null) {
            c0z8h.LJIIL = jCurrentTimeMillis2;
        }
        C1183010gmW c1183010gmW = this.a;
        if (c1183010gmW != null) {
            c1183010gmW.LJII += jCurrentTimeMillis2;
        }
    }
}
