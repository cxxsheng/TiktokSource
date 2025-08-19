package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YNM;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchGoodVideoCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile SearchGoodVideoCardFactory LIZIZ;

    public static SearchGoodVideoCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchGoodVideoCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchGoodVideoCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "1027";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0YNM(parent, cachalotContext) { // from class: X.0YL6
            public final /* synthetic */ ViewGroup k;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
                View view;
                if (C1178790gfi.LIZLLL(this.k.getContext())) {
                    int i = C876730YKu.K;
                    ViewGroup parent2 = this.k;
                    InterfaceC872300Y3t interfaceC872300Y3t = this.e;
                    a0 a0Var = this.g;
                    C871010XzU c871010XzU = this.f;
                    Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = this.h;
                    Intrinsics.checkNotNullParameter(parent2, "parent");
                    ISearchBusinessService.LIZ.getClass();
                    ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                    if (iSearchBusinessServiceLIZIZ == null || (view = iSearchBusinessServiceLIZIZ.LJJJJJ(R.layout.__res_0x7f0d3199, parent2)) == null) {
                        view = new View(parent2.getContext());
                    }
                    return new C876730YKu(view, interfaceC872300Y3t, c871010XzU, a0Var, function2);
                }
                int i2 = C0YKC.H;
                return C0YL1.LIZ(this.k, null, this.e, this.f, this.g, null, this.h);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                this.k = parent;
            }
        };
    }
}
