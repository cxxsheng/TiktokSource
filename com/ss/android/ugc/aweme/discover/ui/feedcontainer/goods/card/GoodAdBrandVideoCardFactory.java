package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YG6;
import X.C0YNM;
import X.InterfaceC876950YLq;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCommodityBrandExperiment;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GoodAdBrandVideoCardFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class GoodAdBrandVideoCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile GoodAdBrandVideoCardFactory LIZLLL;
    public final InterfaceC876950YLq LIZIZ;
    public final String LIZJ;

    public static GoodAdBrandVideoCardFactory LIZ() {
        if (LIZLLL == null) {
            synchronized (GoodAdBrandVideoCardFactory.class) {
                if (LIZLLL == null) {
                    LIZLLL = new GoodAdBrandVideoCardFactory();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZJ;
    }

    public GoodAdBrandVideoCardFactory() {
        C0YG6 c0yg6LJIILJJIL;
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        if (iCommercialFlowFeedServiceLIZ != null) {
            c0yg6LJIILJJIL = iCommercialFlowFeedServiceLIZ.LJIILJJIL();
        } else {
            c0yg6LJIILJJIL = null;
        }
        this.LIZIZ = c0yg6LJIILJJIL;
        this.LIZJ = "1047";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0YNM(parent, cachalotContext, this) { // from class: X.0YLG
            public final /* synthetic */ ViewGroup k;
            public final /* synthetic */ GoodAdBrandVideoCardFactory l;

            @Override // X.C0YNM, X.C0Z68
            public final void LJIJJLI() {
                InterfaceC872900Y6b interfaceC872900Y6b;
                Object obj = this.i;
                if ((obj instanceof InterfaceC872900Y6b) && (interfaceC872900Y6b = (InterfaceC872900Y6b) obj) != null) {
                    interfaceC872900Y6b.onResume();
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
                Aweme aweme;
                Lazy lazy = SearchAdCommodityBrandExperiment.LIZ;
                ISearchBusinessService.LIZ.getClass();
                C0Z5S c0z5sLJJ = C877210YMq.LIZ().LJJ();
                InterfaceC872300Y3t interfaceC872300Y3t = null;
                if ((c0z5sLJJ instanceof InterfaceC1981607il) && c0z5sLJJ != null) {
                    SearchAggregateCommodity searchAggregateCommodity = this.j;
                    if (searchAggregateCommodity != null) {
                        aweme = searchAggregateCommodity.getAweme();
                    } else {
                        aweme = null;
                    }
                    c0z5sLJJ.setAwemeList(CollectionsKt__CollectionsJVMKt.listOf(aweme));
                }
                InterfaceC876950YLq interfaceC876950YLq = this.l.LIZIZ;
                if (interfaceC876950YLq != null) {
                    ViewGroup viewGroup = this.k;
                    InterfaceC872300Y3t interfaceC872300Y3t2 = this.e;
                    if (interfaceC872300Y3t2 instanceof C0Y42) {
                        interfaceC872300Y3t = interfaceC872300Y3t2;
                    }
                    RecyclerView.ViewHolder viewHolderLIZ = interfaceC876950YLq.LIZ(viewGroup, interfaceC872300Y3t, this.g, c0z5sLJJ);
                    if (viewHolderLIZ != null) {
                        return viewHolderLIZ;
                    }
                }
                int i = C0YLZ.h;
                return C876910YLm.LIZ(this.k);
            }

            @Override // X.C0YLH, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                super.onBindData(obj, jSONObject);
                ISearchBusinessService.LIZ.getClass();
                C0Z5S c0z5sLJJ = C877210YMq.LIZ().LJJ();
                Aweme aweme = null;
                if ((c0z5sLJJ instanceof InterfaceC1981607il) && c0z5sLJJ != null) {
                    SearchAggregateCommodity searchAggregateCommodity = this.j;
                    if (searchAggregateCommodity != null) {
                        aweme = searchAggregateCommodity.getAweme();
                    }
                    c0z5sLJJ.setAwemeList(CollectionsKt__CollectionsJVMKt.listOf(aweme));
                }
                InterfaceC876950YLq interfaceC876950YLq = this.l.LIZIZ;
                if (interfaceC876950YLq != null) {
                    interfaceC876950YLq.LIZJ(c0z5sLJJ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                this.k = parent;
                this.l = this;
            }
        };
    }
}
