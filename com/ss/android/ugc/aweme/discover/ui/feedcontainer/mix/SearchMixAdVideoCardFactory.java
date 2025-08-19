package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import X.C1019520cWp;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchMixAdVideoCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile SearchMixAdVideoCardFactory LIZIZ;

    public static SearchMixAdVideoCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchMixAdVideoCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchMixAdVideoCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "3265536";
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, Function0<Boolean> canContinue) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        return C1019520cWp.LIZ(cachalotContext.LIZJ, SearchInternal.LIZ(false), canContinue);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixVideoCard(parent, cachalotContext) { // from class: X.0Xqe
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 function0) {
                return LJLJJLL(interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel, c0zhl, function0);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard
            /* renamed from: LJLLI */
            public final C868340XvB LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                Lazy lazy = SearchPerformanceHelper.LIZ;
                View viewLIZJ = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d1178, this.z);
                Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout");
                SearchMixAdVideoViewHolder searchMixAdVideoViewHolder = new SearchMixAdVideoViewHolder((FollowFeedLayout) viewLIZJ, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel, true);
                searchMixAdVideoViewHolder.O5 = LJJLJ().LIZIZ;
                return searchMixAdVideoViewHolder;
            }
        };
    }
}
