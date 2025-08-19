package com.bytedance.ies.ugc.aweme.dito.core;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.log.error.ITEM_UPDATE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.LAYOUT_CHILD_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.NESTED_SCROLLER_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.SCORLL_ERROR;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class DitoLayoutManager extends StaggeredGridLayoutManager {
    public final DitoViewModel a;

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onScrollStateChanged(int i) {
        try {
            super.onScrollStateChanged(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.co.dit3", "oscr1sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
            DitoExtUtilsKt.LJIIJ(this.a, NESTED_SCROLLER_ERROR.LIZ, "onScrollStateChanged", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("state", String.valueOf(i))), e, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoLayoutManager(DitoViewModel ditoViewModel, int i) {
        super(i, 1);
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.a = ditoViewModel;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.co.dit3", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            DitoExtUtilsKt.LJIIJ(this.a, LAYOUT_CHILD_ERROR.LIZ, "onLayoutChildren", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("state", String.valueOf(state))), e, null);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.co.dit3", "com_bytedance_ies_ugc_aweme_dito_core_DitoLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LJIILLIIL(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.co.dit3", "com_bytedance_ies_ugc_aweme_dito_core_DitoLayoutManager__scrollVerticallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            DitoExtUtilsKt.LJIIJ(this.a, SCORLL_ERROR.LIZ, "scrollVerticallyBy", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dy", String.valueOf(i)), TuplesKt.to("itemCount", String.valueOf(getItemCount())), TuplesKt.to("state", String.valueOf(state))), e, null);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != -1 && i + i2 <= DitoExtUtilsKt.LJFF(this.a).size()) {
            try {
                super.onItemsUpdated(recyclerView, i, i2, obj);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.co.dit3", "oiteupd", "java/lang/Exception", ProfileManager.VERSION);
                DitoViewModel ditoViewModel = this.a;
                ITEM_UPDATE_ERROR item_update_error = ITEM_UPDATE_ERROR.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("positionStart = ");
                sb.append(i);
                sb.append(" --- itemCount = ");
                sb.append(i2);
                DitoExtUtilsKt.LJIIJ(ditoViewModel, item_update_error, StringBuilderCache.release(sb), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("positionStart", String.valueOf(i)), TuplesKt.to("itemCount", String.valueOf(i2))), e, null);
                return;
            }
        }
        DitoViewModel ditoViewModel2 = this.a;
        ITEM_UPDATE_ERROR item_update_error2 = ITEM_UPDATE_ERROR.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("positionStart = ");
        sb2.append(i);
        sb2.append(" --- itemCount = ");
        sb2.append(i2);
        DitoExtUtilsKt.LJIIJ(ditoViewModel2, item_update_error2, StringBuilderCache.release(sb2), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("positionStart", String.valueOf(i)), TuplesKt.to("itemCount", String.valueOf(i2))), null, null);
    }
}
