package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YNM;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchGoodSingleCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile SearchGoodSingleCardFactory LIZJ;
    public final String LIZIZ = "1040";

    public static SearchGoodSingleCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchGoodSingleCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchGoodSingleCardFactory();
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
        return new C0YNM(parent, cachalotContext) { // from class: X.0YL3
            public final /* synthetic */ ViewGroup k;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
                int i = C0YK8.Z;
                return C0YKH.LIZ(this.k, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                this.k = parent;
            }
        };
    }
}
