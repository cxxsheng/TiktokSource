package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC876250YIy;
import X.AbstractC878530YRs;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveReplayViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchReplayLiveCardFactory extends AbstractC878530YRs<SearchLiveStruct> {
    public static volatile SearchReplayLiveCardFactory LIZJ;
    public final String LIZIZ = "13";

    public static SearchReplayLiveCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchReplayLiveCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchReplayLiveCardFactory();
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
        return new AbstractC876250YIy(parent, cachalotContext) { // from class: X.0YAD
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(parent, cachalotContext);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
            }

            @Override // X.AbstractC876250YIy
            public final RecyclerView.ViewHolder LJJLIIIJJIZ(ViewGroup parent2, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 scrollStateManager, SearchIntermediateViewModel searchIntermediateViewModel) {
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
                Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
                int i = SearchLiveReplayViewHolder.P;
                return C0YAB.LIZ(parent2, provider, playVideoObserver, scrollStateManager, searchIntermediateViewModel);
            }
        };
    }
}
