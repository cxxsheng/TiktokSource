package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card;

import X.AbstractC878530YRs;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchPrecisionAdCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile SearchPrecisionAdCardFactory LIZIZ;

    public static SearchPrecisionAdCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchPrecisionAdCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchPrecisionAdCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "7793024";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixVideoCard(parent, cachalotContext) { // from class: X.0XqB
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD;
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                if ((holder instanceof C865250XqC) && (viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) holder) != null) {
                    viewOnAttachStateChangeListenerC868360XvD.t2(searchMixFeed.getAweme(), searchMixFeed.getCommentList(), searchMixFeed.getLikeList(), this.l);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 function0) {
                return LJLJJLL(interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel, c0zhl, function0);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard
            /* renamed from: LJLLI */
            public final C868340XvB LJLJJLL(final InterfaceC872300Y3t interfaceC872300Y3t, final a0 a0Var, final C1074360dxH c1074360dxH, final SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                Lazy lazy = SearchPerformanceHelper.LIZ;
                View viewLIZJ = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d1178, this.z);
                Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout");
                final FollowFeedLayout followFeedLayout = (FollowFeedLayout) viewLIZJ;
                return new C868870Xw2(followFeedLayout, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel) { // from class: X.0XqC
                    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder
                    public final void a7(Aweme aweme, boolean z) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                    }

                    @Override // X.C868870Xw2, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.InterfaceC887490Yky
                    public final void LLLLZIL() {
                        super.LLLLZIL();
                        View view = this.P;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
                    public final void n3(FollowFeedLayout followFeedLayout2) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        super.n3(followFeedLayout2);
                        if (followFeedLayout2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout2, R.id.otl);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        this.P = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        if (followFeedLayout2 != null) {
                            followFeedLayout2.setPadding(0, 0, 0, 0);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(followFeedLayout, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel);
                        Intrinsics.checkNotNullParameter(followFeedLayout, "itemView");
                    }
                };
            }
        };
    }
}
