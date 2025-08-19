package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YNM;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponIndustryViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GoodCouponIndustryCard extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile GoodCouponIndustryCard LIZJ;
    public final String LIZIZ = "1062";

    public static GoodCouponIndustryCard LIZ() {
        if (LIZJ == null) {
            synchronized (GoodCouponIndustryCard.class) {
                if (LIZJ == null) {
                    LIZJ = new GoodCouponIndustryCard();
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
        return new C0YNM(parent, cachalotContext) { // from class: X.0YLl
            public final /* synthetic */ ViewGroup k;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
                int i = SearchCommodityCouponIndustryViewHolder.K;
                ViewGroup viewGroup = this.k;
                Object objLIZLLL = getContext().LIZLLL(Fragment.class);
                Intrinsics.checkNotNull(objLIZLLL);
                return SearchCommodityCouponIndustryViewHolder.Companion.LIZ(viewGroup, (Fragment) objLIZLLL);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                this.k = parent;
            }
        };
    }
}
