package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import X.C1019520cWp;
import X.C861410Xk0;
import X.C869140XwT;
import X.C870200XyB;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixCardCommentOptimize;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoCardLayoutInflateOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua.FollowXiGuaUiUpgradeVideoHolder;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMixXiguaVideoCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile SearchMixXiguaVideoCardFactory LIZIZ;

    public static SearchMixXiguaVideoCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchMixXiguaVideoCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchMixXiguaVideoCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "9308544";
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, Function0<Boolean> canContinue) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        Context context = cachalotContext.LIZJ;
        Collection<Integer> collectionLIZ = C870200XyB.LIZ();
        Intrinsics.checkNotNull(collectionLIZ);
        return C1019520cWp.LIZ(context, collectionLIZ, canContinue);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C861410Xk0.LIZ) {
            return new C869140XwT(cachalotContext, parent);
        }
        return new MixVideoCard(cachalotContext, parent) { // from class: X.0Xqf
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, "9308544");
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
                SearchMixVideoViewHolder c864950Xpi;
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                Lazy lazy = SearchPerformanceHelper.LIZ;
                View viewLIZJ = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d1178, this.z);
                Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout");
                FollowFeedLayout view = (FollowFeedLayout) viewLIZJ;
                Intrinsics.checkNotNullParameter(view, "view");
                if (SearchUiQualityNativeCardExperiment.LIZ()) {
                    int i = FollowXiGuaUiUpgradeVideoHolder.l7;
                    c864950Xpi = new FollowXiGuaUiUpgradeVideoHolder(view, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel);
                } else {
                    c864950Xpi = new C864950Xpi(view, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel);
                }
                c864950Xpi.O5 = LJJLJ().LIZIZ;
                c864950Xpi.X4 = this.k;
                if (!SearchMixVideoCardLayoutInflateOptimize.LIZ() || getContext().LJIIIZ) {
                    c864950Xpi.f2481J.LJI(1, SearchMixCardCommentOptimize.INSTANCE.getEnableCommentExp());
                }
                return c864950Xpi;
            }
        };
    }
}
