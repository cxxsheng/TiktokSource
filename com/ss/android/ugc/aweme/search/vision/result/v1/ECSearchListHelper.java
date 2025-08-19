package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.C0BNZ;
import X.C0YWK;
import X.C1220220hkX;
import X.C878750YSo;
import X.C891160Yqt;
import X.C896510YzW;
import X.InterfaceC1193250h32;
import X.InterfaceC891190Yqw;
import X.InterfaceC896490YzU;
import X.InterfaceC896520YzX;
import Y.ASListenerS16S0100000_26;
import Y.ASListenerS7S0000000_26;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.anniex.ICommodityAnniexService;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.list.inner.ECSearchRecyclerView;
import com.ss.android.ugc.aweme.search.common.result.WrapContentStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchListCardAsyncBindExperiment;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchListHelper {
    public final ECSearchRecyclerView LIZ;
    public final C891160Yqt LIZIZ;
    public final WrapContentStaggeredGridLayoutManager LIZJ;
    public InterfaceC1193250h32 LIZLLL;
    public final C896510YzW LJ;

    public final void LJIIJ() {
        C891160Yqt c891160Yqt = this.LIZIZ;
        if (c891160Yqt != null) {
            c891160Yqt.showLoadMoreLoading();
        }
    }

    public final void LIZIZ() {
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager;
        C891160Yqt c891160Yqt = this.LIZIZ;
        if (c891160Yqt != null && (asyncVhManager = c891160Yqt.P) != null) {
            asyncVhManager.LJII();
        }
    }

    public final List<SearchAggregateCommodity> LIZJ() {
        C891160Yqt c891160Yqt = this.LIZIZ;
        if (c891160Yqt != null) {
            return c891160Yqt.mItems;
        }
        return null;
    }

    public final void LJII() {
        ECSearchRecyclerView eCSearchRecyclerView = this.LIZ;
        if (eCSearchRecyclerView != null) {
            eCSearchRecyclerView.scrollToPosition(0);
        }
    }

    public final void LIZ() {
        C891160Yqt c891160Yqt;
        C891160Yqt c891160Yqt2 = this.LIZIZ;
        if (c891160Yqt2 != null) {
            c891160Yqt2.setData(null);
        }
        if (PhotoSearchListCardAsyncBindExperiment.LIZ() && (c891160Yqt = this.LIZIZ) != null) {
            c891160Yqt.notifyDataSetChanged();
        }
    }

    public final void LJIIL() {
        List<InterfaceC896520YzX> list;
        C896510YzW c896510YzW = this.LJ;
        if (c896510YzW != null && (list = c896510YzW.LIZ) != null) {
            for (InterfaceC896520YzX interfaceC896520YzX : list) {
                if (interfaceC896520YzX instanceof InterfaceC896490YzU) {
                    ((InterfaceC896490YzU) interfaceC896520YzX).LIZIZ();
                }
            }
        }
    }

    public final void LJIIIIZZ(boolean z) {
        C891160Yqt c891160Yqt = this.LIZIZ;
        if (c891160Yqt != null) {
            c891160Yqt.setShowFooter(z);
        }
    }

    public final void LJIIIZ(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C891160Yqt c891160Yqt = this.LIZIZ;
        if (c891160Yqt != null) {
            c891160Yqt.showLoadMoreError();
        }
    }

    public final void LJIIJJI(String str) {
        C891160Yqt c891160Yqt = this.LIZIZ;
        if (c891160Yqt != null && str != null) {
            c891160Yqt.I = str;
        }
    }

    public final void LJFF(SearchAggregateCommodity searchAggregateCommodity) {
        List<T> list;
        int iIndexOf;
        C891160Yqt c891160Yqt = this.LIZIZ;
        if (c891160Yqt != null && searchAggregateCommodity != null && (list = c891160Yqt.mItems) != 0 && (iIndexOf = list.indexOf(searchAggregateCommodity)) >= 0) {
            List<T> list2 = c891160Yqt.mItems;
            if (list2 != 0) {
                list2.remove(iIndexOf);
            }
            c891160Yqt.notifyItemRemoved(iIndexOf);
        }
    }

    public final void LJI(int i, int i2) {
        WrapContentStaggeredGridLayoutManager wrapContentStaggeredGridLayoutManager = this.LIZJ;
        if ((wrapContentStaggeredGridLayoutManager instanceof StaggeredGridLayoutManager) && wrapContentStaggeredGridLayoutManager != null) {
            wrapContentStaggeredGridLayoutManager.scrollToPositionWithOffset(i, i2);
        }
    }

    public final void LIZLLL(int i, List list) {
        List<T> list2;
        C891160Yqt c891160Yqt = this.LIZIZ;
        if (c891160Yqt != null && i >= 0 && (list2 = c891160Yqt.mItems) != 0 && i < list2.size() && list != null) {
            List<T> list3 = c891160Yqt.mItems;
            if (list3 != 0) {
                list3.addAll(i, list);
            }
            c891160Yqt.notifyItemRangeInserted(i, list.size());
        }
    }

    public final void LJ(List<SearchAggregateCommodity> list, SearchAggregateCommodity searchAggregateCommodity) {
        List<T> list2;
        int iIndexOf;
        C891160Yqt c891160Yqt = this.LIZIZ;
        if (c891160Yqt != null && searchAggregateCommodity != null && (list2 = c891160Yqt.mItems) != 0 && (iIndexOf = list2.indexOf(searchAggregateCommodity)) >= 0 && list != null) {
            List<T> list3 = c891160Yqt.mItems;
            if (list3 != 0) {
                list3.addAll(iIndexOf, list);
            }
            c891160Yqt.notifyItemRangeInserted(iIndexOf, list.size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0h34] */
    public ECSearchListHelper(Context context, Fragment fragment, C0YWK c0ywk, String labelName) {
        InterfaceC891190Yqw interfaceC891190Yqw;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        ECSearchRecyclerView eCSearchRecyclerView = new ECSearchRecyclerView(context, null);
        eCSearchRecyclerView.addItemDecoration(new C0BNZ(8.0f, 7.0f, 7.0f, 0, new ECSearchListHelper$1$1(C0BNZ.g)));
        this.LIZ = eCSearchRecyclerView;
        eCSearchRecyclerView.setRecycledViewPool(new C1220220hkX());
        WrapContentStaggeredGridLayoutManager wrapContentStaggeredGridLayoutManager = new WrapContentStaggeredGridLayoutManager(null);
        this.LIZJ = wrapContentStaggeredGridLayoutManager;
        eCSearchRecyclerView.setLayoutManager(wrapContentStaggeredGridLayoutManager);
        if (fragment instanceof InterfaceC891190Yqw) {
            interfaceC891190Yqw = (InterfaceC891190Yqw) fragment;
        } else {
            interfaceC891190Yqw = null;
        }
        C891160Yqt c891160Yqt = new C891160Yqt(eCSearchRecyclerView, c0ywk, interfaceC891190Yqw);
        ICommodityAnniexService.LIZ.getClass();
        ICommodityAnniexService iCommodityAnniexServiceLIZ = C878750YSo.LIZ();
        c891160Yqt.f2642J = iCommodityAnniexServiceLIZ != null ? iCommodityAnniexServiceLIZ.LJJIIJZLJL(context, labelName, fragment, eCSearchRecyclerView) : null;
        this.LIZIZ = c891160Yqt;
        eCSearchRecyclerView.setAdapter(c891160Yqt);
        eCSearchRecyclerView.addOnScrollListener(new ASListenerS16S0100000_26(this, 16));
        new Object() { // from class: X.0h34
            public final List<InterfaceC1193300h37> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1193300h37() { // from class: X.0h36
                @Override // X.InterfaceC1193300h37
                public final void enable() {
                }

                @Override // X.InterfaceC1193300h37
                public final void LIZ(ECSearchRecyclerView eCSearchRecyclerView2) {
                    StaggeredGridLayoutManager staggeredGridLayoutManager;
                    RecyclerView.LayoutManager layoutManager = eCSearchRecyclerView2.getLayoutManager();
                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                        staggeredGridLayoutManager.setGapStrategy(0);
                    }
                    eCSearchRecyclerView2.addOnScrollListener(new ASListenerS7S0000000_26(2));
                }
            }, new InterfaceC1193300h37() { // from class: X.0h35
                @Override // X.InterfaceC1193300h37
                public final void enable() {
                }

                @Override // X.InterfaceC1193300h37
                public final void LIZ(ECSearchRecyclerView eCSearchRecyclerView2) {
                    SimpleItemAnimator simpleItemAnimator;
                    RecyclerView.ItemAnimator itemAnimator = eCSearchRecyclerView2.getItemAnimator();
                    if (itemAnimator != null) {
                        itemAnimator.setChangeDuration(0L);
                    }
                    RecyclerView.ItemAnimator itemAnimator2 = eCSearchRecyclerView2.getItemAnimator();
                    if ((itemAnimator2 instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator2) != null) {
                        simpleItemAnimator.setSupportsChangeAnimations(false);
                    }
                    RecyclerView.ItemAnimator itemAnimator3 = eCSearchRecyclerView2.getItemAnimator();
                    if (itemAnimator3 != null) {
                        itemAnimator3.setChangeDuration(0L);
                    }
                    RecyclerView.ItemAnimator itemAnimator4 = eCSearchRecyclerView2.getItemAnimator();
                    if (itemAnimator4 != null) {
                        itemAnimator4.setMoveDuration(0L);
                    }
                    RecyclerView.ItemAnimator itemAnimator5 = eCSearchRecyclerView2.getItemAnimator();
                    if (itemAnimator5 != null) {
                        itemAnimator5.setAddDuration(0L);
                    }
                    RecyclerView.ItemAnimator itemAnimator6 = eCSearchRecyclerView2.getItemAnimator();
                    if (itemAnimator6 != null) {
                        itemAnimator6.setRemoveDuration(0L);
                    }
                }
            });

            public final void LIZ(ECSearchRecyclerView eCSearchRecyclerView2, C891160Yqt c891160Yqt2) {
                for (InterfaceC1193300h37 interfaceC1193300h37 : this.LIZ) {
                    interfaceC1193300h37.enable();
                    interfaceC1193300h37.LIZ(eCSearchRecyclerView2);
                }
            }
        }.LIZ(eCSearchRecyclerView, c891160Yqt);
        C896510YzW c896510YzW = new C896510YzW();
        this.LJ = c896510YzW;
        c896510YzW.LIZ(fragment, eCSearchRecyclerView, c891160Yqt);
    }
}
