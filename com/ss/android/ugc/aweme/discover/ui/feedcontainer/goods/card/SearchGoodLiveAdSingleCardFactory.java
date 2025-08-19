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
public class SearchGoodLiveAdSingleCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile SearchGoodLiveAdSingleCardFactory LIZIZ;

    public static SearchGoodLiveAdSingleCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchGoodLiveAdSingleCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchGoodLiveAdSingleCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "1073";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0YNM(parent, cachalotContext) { // from class: X.0YLA
            public final /* synthetic */ ViewGroup k;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
                int i = C0YJY.U;
                return C0YLK.LIZ(this.k, null, this.e, this.f, this.g, null, this.h);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                this.k = parent;
            }
        };
    }
}
