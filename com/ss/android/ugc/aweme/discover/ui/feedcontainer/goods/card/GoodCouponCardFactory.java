package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YNM;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GoodCouponCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile GoodCouponCardFactory LIZJ;
    public final String LIZIZ = "1061";

    public static GoodCouponCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (GoodCouponCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new GoodCouponCardFactory();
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
        return new C0YNM(parent, cachalotContext) { // from class: X.0YLh
            public final /* synthetic */ ViewGroup k;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
                int i = SearchCommodityCouponViewHolder.S;
                ViewGroup viewGroup = this.k;
                Object objLIZLLL = getContext().LIZLLL(Fragment.class);
                Intrinsics.checkNotNull(objLIZLLL);
                Lifecycle lifecycle = ((Fragment) objLIZLLL).getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                return SearchCommodityCouponViewHolder.Companion.LIZ(viewGroup, lifecycle);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                this.k = parent;
            }
        };
    }
}
