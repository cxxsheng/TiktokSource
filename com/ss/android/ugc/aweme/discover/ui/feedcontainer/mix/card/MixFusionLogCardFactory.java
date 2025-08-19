package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card;

import X.AbstractC878530YRs;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCardLogViewHolder;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.settings.SearchFixColumnTypeSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MixFusionLogCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile MixFusionLogCardFactory LIZIZ;

    public static MixFusionLogCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (MixFusionLogCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MixFusionLogCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "11283";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.0Xu7
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(final SearchMixFeed searchMixFeed) {
                final String strLIZJ;
                NextLiveData<C883510YeY> nextLiveDataFl1;
                C883510YeY value;
                Integer numValueOf;
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCardLogViewHolder");
                final SearchMixCardLogViewHolder searchMixCardLogViewHolder = (SearchMixCardLogViewHolder) holder;
                ItemMobParam itemMobParam = SearchCommonCard.LJLJI(this, searchMixFeed, getBindPosition(), null, 12);
                searchMixCardLogViewHolder.getClass();
                Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
                if (SearchMultiColumnOptV1.LIZ()) {
                    strLIZJ = C0Y1F.LIZ(searchMixFeed.getCardUiInfo());
                } else if (SearchFixColumnTypeSettings.LIZ()) {
                    Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
                    strLIZJ = C886210Yiu.LIZJ(searchMixFeed, (MultiColumnViewModel) searchMixCardLogViewHolder.i.getValue());
                } else {
                    MultiColumnViewModel multiColumnViewModel = (MultiColumnViewModel) searchMixCardLogViewHolder.i.getValue();
                    if (multiColumnViewModel != null && (nextLiveDataFl1 = multiColumnViewModel.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null && (numValueOf = Integer.valueOf(value.LIZ)) != null) {
                        if (numValueOf.intValue() == 1) {
                            strLIZJ = "single";
                        } else {
                            strLIZJ = "dual";
                        }
                    } else {
                        strLIZJ = "";
                    }
                }
                searchMixCardLogViewHolder.h = searchMixFeed;
                searchMixCardLogViewHolder.LJJII(itemMobParam);
                C1192970h2a.LIZ(searchMixCardLogViewHolder.itemView, new Runnable() { // from class: X.0Xu8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchMixCardLogViewHolder searchMixCardLogViewHolder2 = searchMixCardLogViewHolder;
                        String str2 = strLIZJ;
                        Map<String, String> serverLogData = searchMixFeed.getServerLogData();
                        if (serverLogData == null) {
                            serverLogData = new HashMap<>();
                        }
                        searchMixCardLogViewHolder2.getClass();
                        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(searchMixCardLogViewHolder2.LJJJIL());
                        searchResultShowMobEvent.LJJIJIIJI("general_search");
                        SearchMixFeed searchMixFeed2 = searchMixCardLogViewHolder2.h;
                        Integer numValueOf2 = null;
                        if (searchMixFeed2 != null) {
                            numValueOf2 = Integer.valueOf(searchMixFeed2.rank);
                        }
                        searchResultShowMobEvent.LJJLIIJ(numValueOf2);
                        searchResultShowMobEvent.LJJIIZI(str2);
                        searchResultShowMobEvent.LIZIZ(serverLogData);
                        searchResultShowMobEvent.LJJJJ(new ChannelLogDataWrapper(searchMixCardLogViewHolder2.LJJJIL().LJJJJI, (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ)));
                        searchResultShowMobEvent.post();
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                int i = SearchMixCardLogViewHolder.j;
                ViewGroup parent2 = this.z;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                View view = new View(parent2.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, 0));
                return new SearchMixCardLogViewHolder(view);
            }
        };
    }
}
