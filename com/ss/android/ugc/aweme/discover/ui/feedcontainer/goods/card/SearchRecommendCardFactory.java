package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YNM;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchRecommendCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile SearchRecommendCardFactory LIZJ;
    public final String LIZIZ = "1033";

    public static SearchRecommendCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchRecommendCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchRecommendCardFactory();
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
        return new C0YNM(parent, cachalotContext) { // from class: X.0YLn
            public final /* synthetic */ ViewGroup k;
            public final /* synthetic */ CachalotContext l;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
                int i = C879820YWr.y;
                ViewGroup viewGroup = this.k;
                Object objLIZLLL = this.l.LIZLLL(Fragment.class);
                Intrinsics.checkNotNull(objLIZLLL);
                return C876930YLo.LIZ(viewGroup, (Fragment) objLIZLLL, null);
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
