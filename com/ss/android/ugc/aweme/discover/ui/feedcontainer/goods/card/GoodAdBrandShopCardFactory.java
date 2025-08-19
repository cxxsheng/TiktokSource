package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YNM;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GoodAdBrandShopCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile GoodAdBrandShopCardFactory LIZJ;
    public final String LIZIZ = "1065";

    public static GoodAdBrandShopCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (GoodAdBrandShopCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new GoodAdBrandShopCardFactory();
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
        return new C0YNM(parent, cachalotContext) { // from class: X.0YLi
            public final /* synthetic */ ViewGroup k;
            public final /* synthetic */ CachalotContext l;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
                int i = C0YGZ.H;
                ViewGroup viewGroup = this.k;
                InterfaceC872300Y3t interfaceC872300Y3t = this.e;
                String str2 = (String) this.l.LJ(String.class, "search_from");
                if (str2 == null) {
                    str2 = "";
                }
                return C0YLW.LIZ(viewGroup, interfaceC872300Y3t, str2);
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
