package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YNM;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCommodityBrandExperiment;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GoodAdBrandBannerCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile GoodAdBrandBannerCardFactory LIZJ;
    public final String LIZIZ = "1055";

    public static GoodAdBrandBannerCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (GoodAdBrandBannerCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new GoodAdBrandBannerCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0YNM(parent, cachalotContext) { // from class: X.0YLR
            public final /* synthetic */ ViewGroup k;
            public final /* synthetic */ CachalotContext l;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
                String str2 = "";
                if (SearchAdCommodityBrandExperiment.LIZ()) {
                    C0YG6 c0yg6LJIILJJIL = CommercialFlowFeedService.LIZ().LJIILJJIL();
                    if (c0yg6LJIILJJIL != null) {
                        ViewGroup viewGroup = this.k;
                        CachalotContext cachalotContext2 = this.l;
                        String str3 = (String) cachalotContext2.LJ(String.class, "search_from");
                        if (str3 != null) {
                            str2 = str3;
                        }
                        return c0yg6LJIILJJIL.LIZIZ(viewGroup, 23, C1178790gfi.LIZ(cachalotContext2.LIZJ), str2);
                    }
                    int i = C0YLZ.h;
                    return C876910YLm.LIZ(this.k);
                }
                int i2 = C0YGF.z;
                ViewGroup viewGroup2 = this.k;
                InterfaceC872300Y3t interfaceC872300Y3t = this.e;
                String str4 = (String) this.l.LJ(String.class, "search_from");
                if (str4 != null) {
                    str2 = str4;
                }
                return C0YLQ.LIZ(viewGroup2, interfaceC872300Y3t, str2, this.h);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                this.k = parent;
                this.l = cachalotContext;
            }
        };
    }
}
