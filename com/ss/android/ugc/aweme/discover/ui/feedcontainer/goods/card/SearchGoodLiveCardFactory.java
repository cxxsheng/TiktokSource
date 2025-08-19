package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YNM;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchGoodLiveCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile SearchGoodLiveCardFactory LIZIZ;

    public static SearchGoodLiveCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchGoodLiveCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchGoodLiveCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "1029";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0YNM(parent, cachalotContext) { // from class: X.0YLF
            public final /* synthetic */ ViewGroup k;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() throws Throwable {
                if (C1178790gfi.LIZLLL(this.k.getContext())) {
                    int i = C876340YJh.T;
                    ViewGroup parent2 = this.k;
                    InterfaceC872300Y3t interfaceC872300Y3t = this.e;
                    C871010XzU c871010XzU = this.f;
                    a0 a0Var = this.g;
                    Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = this.h;
                    Intrinsics.checkNotNullParameter(parent2, "parent");
                    if (interfaceC872300Y3t == null) {
                        int i2 = C0YLZ.h;
                        return C876910YLm.LIZ(parent2);
                    }
                    if (c871010XzU == null) {
                        int i3 = C0YLZ.h;
                        return C876910YLm.LIZ(parent2);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent2.getContext()), R.layout.__res_0x7f0d3194, parent2, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C876340YJh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t, c871010XzU, a0Var, function2);
                }
                int i4 = SearchLiveCommodityDoubleViewHolder.Q;
                return C0YLI.LIZ(this.k, this.e, this.f, this.g, this.h, null, Boolean.FALSE, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                this.k = parent;
            }
        };
    }
}
