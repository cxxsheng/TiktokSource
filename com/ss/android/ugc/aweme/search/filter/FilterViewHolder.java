package com.ss.android.ugc.aweme.search.filter;

import X.AbstractC1184180goP;
import X.C0YN2;
import X.C1182470gle;
import X.C1187270gtO;
import X.C1187770guC;
import X.C1192810h2K;
import X.C879860YWv;
import X.InterfaceC1182950gmQ;
import X.InterfaceC1182960gmR;
import X.InterfaceC1184240goV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.WordInfo;
import com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingShowMobEvent;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterViewHolder extends AbstractC1184180goP<RecyclerView.ViewHolder> implements InterfaceC1182960gmR {
    public final Fragment E;
    public final EcomSearchFilterPanel F;

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void A9(Integer num) {
    }

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void D() {
    }

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void LJJJJI() {
    }

    @Override // X.InterfaceC1182960gmR
    public final void sb(int i) {
        RecyclerView recyclerView;
        ViewGroup viewGroupLIZJ;
        WeakReference<RecyclerView> weakReference = this.A;
        if (weakReference != null && (recyclerView = weakReference.get()) != null && (viewGroupLIZJ = C1192810h2K.LIZJ(recyclerView)) != null) {
            viewGroupLIZJ.setTranslationY(i);
        }
    }

    @Override // X.InterfaceC1184310goc
    public final void o0(final RecyclerView recyclerView) {
        WeakReference<InterfaceC1182950gmQ> weakReference;
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.z = true;
        this.A = new WeakReference<>(recyclerView);
        SelectStatusViewModel selectStatusViewModel = this.y;
        if (selectStatusViewModel != null && (weakReference = selectStatusViewModel.g) != null && (interfaceC1182950gmQ = weakReference.get()) != null) {
            interfaceC1182950gmQ.l();
        }
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0goO
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                ViewGroup viewGroup;
                SelectStatusViewModel selectStatusViewModel2;
                WeakReference<InterfaceC1182950gmQ> weakReference2;
                InterfaceC1182950gmQ interfaceC1182950gmQ2;
                Intrinsics.checkNotNullParameter(v, "v");
                AbstractC1184180goP<RecyclerView.ViewHolder> abstractC1184180goP = this;
                View view = abstractC1184180goP.itemView;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (selectStatusViewModel2 = abstractC1184180goP.y) != null && (weakReference2 = selectStatusViewModel2.g) != null && (interfaceC1182950gmQ2 = weakReference2.get()) != null) {
                    interfaceC1182950gmQ2.n(viewGroup);
                }
                AbstractC1184180goP<RecyclerView.ViewHolder> abstractC1184180goP2 = this;
                abstractC1184180goP2.D.z1 = true;
                abstractC1184180goP2.L2(recyclerView);
                recyclerView.addOnScrollListener(this.D);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                WeakReference<InterfaceC1182950gmQ> weakReference2;
                InterfaceC1182950gmQ interfaceC1182950gmQ2;
                Intrinsics.checkNotNullParameter(v, "v");
                RecyclerView recyclerView2 = recyclerView;
                recyclerView2.removeOnScrollListener(this.D);
                ViewGroup viewGroupLIZJ = C1192810h2K.LIZJ(recyclerView2);
                if (viewGroupLIZJ != null) {
                    viewGroupLIZJ.setTranslationY(0.0f);
                }
                SelectStatusViewModel selectStatusViewModel2 = this.y;
                if (selectStatusViewModel2 != null && (weakReference2 = selectStatusViewModel2.g) != null && (interfaceC1182950gmQ2 = weakReference2.get()) != null) {
                    interfaceC1182950gmQ2.p();
                }
            }
        });
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C0YN2.LJIIJ(itemView, 0, true, true, true, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FilterViewHolder(SearchGridCommodityFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(contextRequireContext);
        this.E = fragment;
        EcomSearchFilterPanel ecomSearchFilterPanel = new EcomSearchFilterPanel(fragment, new HashMap(C1187270gtO.LIZ), new C1182470gle(getContext(), fragment), null);
        WeakReference<Context> weakReference = C879860YWv.LIZ;
        LinearLayout view = ecomSearchFilterPanel.LJIIZILJ;
        Intrinsics.checkNotNullParameter(view, "view");
        view.setBackgroundColor(C879860YWv.LIZ(R.color.BGPrimary));
        this.F = ecomSearchFilterPanel;
        SelectStatusViewModel selectStatusViewModel = this.y;
        if (selectStatusViewModel != null) {
            ((List) selectStatusViewModel.f.getValue()).add(new WeakReference(this));
        }
        this.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C0YN2.LJIIJ(itemView, 20, true, true, false, false);
    }

    @Override // X.AbstractC1184180goP
    public void bindViewHolder(SearchAggregateCommodity searchAggregateCommodity, int i) {
        SelectInfo selectInfo;
        String imprId;
        WordInfo wordInfo;
        WordInfo wordInfo2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        K2();
        Boolean boolIsPreBindData = searchAggregateCommodity.isPreBindData();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(boolIsPreBindData, bool);
        InterfaceC1184240goV interfaceC1184240goV = C1187770guC.LIZIZ(this.E).k;
        if (interfaceC1184240goV != null) {
            interfaceC1184240goV.LIZ(Boolean.valueOf(zAreEqual));
        }
        this.F.LJJIJIIJIL(searchAggregateCommodity);
        SelectStatusViewModel selectStatusViewModel = this.y;
        if (selectStatusViewModel != null) {
            selectStatusViewModel.h = this.v;
        }
        if (!Intrinsics.areEqual(searchAggregateCommodity.isPreBindData(), bool) && (selectInfo = searchAggregateCommodity.getSelectInfo()) != null && selectInfo.getWordInfo() != null) {
            TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
            trendingShowMobEvent.LJJIIZ(LJJJIL().LJIIL);
            SelectInfo selectInfo2 = searchAggregateCommodity.getSelectInfo();
            String queryId = null;
            if (selectInfo2 != null && (wordInfo2 = selectInfo2.getWordInfo()) != null) {
                imprId = wordInfo2.getImprId();
            } else {
                imprId = null;
            }
            trendingShowMobEvent.LJJIII(imprId);
            SelectInfo selectInfo3 = searchAggregateCommodity.getSelectInfo();
            if (selectInfo3 != null && (wordInfo = selectInfo3.getWordInfo()) != null) {
                queryId = wordInfo.getQueryId();
            }
            trendingShowMobEvent.LJJIJL(queryId);
            trendingShowMobEvent.LJJJ("filter_search_words_bar");
            trendingShowMobEvent.LJJ(LJJJIL().LJII);
            trendingShowMobEvent.LJJIIZI(LJJJIL().LJFF);
            trendingShowMobEvent.LJJIJLIJ(LJJJIL().LJFF);
            trendingShowMobEvent.LJJIJIIJI(LJJJIL().LJJLIIIJJI);
            trendingShowMobEvent.post();
        }
        InterfaceC1184240goV interfaceC1184240goV2 = C1187770guC.LIZIZ(this.E).k;
        if (interfaceC1184240goV2 != null) {
            interfaceC1184240goV2.LIZIZ(Boolean.valueOf(zAreEqual));
        }
    }
}
