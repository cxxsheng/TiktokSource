package com.ss.android.ugc.aweme.commercialize.search;

import X.AbstractC878530YRs;
import X.AbstractC938203er;
import X.C0YQN;
import X.C0YQO;
import X.C0YQQ;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdMixStaggerVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAdMixStaggerVideoCardFactory extends AbstractC938203er {
    public static volatile SearchAdMixStaggerVideoCardFactory LIZLLL;

    public static SearchAdMixStaggerVideoCardFactory LIZ() {
        if (LIZLLL == null) {
            synchronized (SearchAdMixStaggerVideoCardFactory.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SearchAdMixStaggerVideoCardFactory();
                }
            }
        }
        return LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YQJ] */
    public SearchAdMixStaggerVideoCardFactory() {
        final ?? r0 = new C0YQQ<SearchMixFeed, C0YQN, C0YQO>() { // from class: X.0YQJ
            public static final /* synthetic */ int LIZIZ = 0;
            public final MultiColumnViewModel LIZ = null;

            @Override // X.C0YQQ
            public final boolean LIZ(SearchMixFeed searchMixFeed, List<SearchMixFeed> items, int i) {
                boolean zLIZJ;
                SearchMixFeed currentItem = searchMixFeed;
                Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                Intrinsics.checkNotNullParameter(items, "items");
                if (SearchMultiColumnOptV1.LIZ()) {
                    zLIZJ = C0Y1F.LIZIZ(currentItem.getCardUiInfo());
                } else {
                    zLIZJ = C0YQR.LIZJ(currentItem, this.LIZ);
                }
                if (C0YQM.LIZ(currentItem)) {
                    if ((this.LIZ == null || zLIZJ) && !currentItem.isLynx()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C0YQQ
            public final RecyclerView.ViewHolder LIZLLL(ViewGroup parent, int i, C0YQN c0yqn) {
                C0YQN createParam = c0yqn;
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(createParam, "createParam");
                Fragment fragment = createParam.LJI;
                if (fragment == null) {
                    int i2 = C0YLZ.h;
                    return C876910YLm.LIZ(parent);
                }
                InterfaceC872790Y5q interfaceC872790Y5q = createParam.LIZJ;
                if (interfaceC872790Y5q == null) {
                    int i3 = C0YLZ.h;
                    return C876910YLm.LIZ(parent);
                }
                String str = createParam.LJ;
                if (str == null) {
                    int i4 = C0YLZ.h;
                    return C876910YLm.LIZ(parent);
                }
                C867550Xtu c867550Xtu = SearchAdMixStaggerVideoViewHolder.x1;
                InterfaceC872300Y3t interfaceC872300Y3t = createParam.LIZIZ;
                a0 a0Var = createParam.LIZ;
                return C867550Xtu.LIZIZ(parent, fragment, createParam.LIZLLL, interfaceC872790Y5q, interfaceC872300Y3t, createParam.LJFF, a0Var, str);
            }

            @Override // X.C0YQQ
            public final void LIZJ(SearchMixFeed searchMixFeed, List<SearchMixFeed> items, int i, RecyclerView.ViewHolder holder, C0YQO c0yqo) {
                SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder;
                AdEventData adEventData;
                int enableCardStrongStyle;
                SearchMixFeed currentItem = searchMixFeed;
                C0YQO bindParam = c0yqo;
                Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(bindParam, "bindParam");
                if ((holder instanceof SearchAdMixStaggerVideoViewHolder) && (searchAdMixStaggerVideoViewHolder = (SearchAdMixStaggerVideoViewHolder) holder) != null) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentItem.getAweme());
                    if (awemeRawAdLIZIZ != null && (adEventData = awemeRawAdLIZIZ.getAdEventData()) != null) {
                        SearchCardUiInfo searchCardUiInfo = currentItem.uiInfo;
                        if (searchCardUiInfo != null) {
                            enableCardStrongStyle = searchCardUiInfo.getEnableCardStrongStyle();
                        } else {
                            enableCardStrongStyle = 0;
                        }
                        adEventData.setEnableCardStrongStyle(enableCardStrongStyle);
                    }
                    C869160XwV.LIZ(currentItem);
                    searchAdMixStaggerVideoViewHolder.K2(currentItem, bindParam.LIZJ, bindParam.LIZIZ, i);
                }
            }
        };
        new AbstractC878530YRs<SearchMixFeed>(r0) { // from class: X.03er
            public final String LIZIZ;
            public final C0YQQ<SearchMixFeed, C0YQN, C0YQO> LIZJ;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
            public final String getCardType() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(r0, "delegate");
                this.LIZIZ = "5392000";
                this.LIZJ = r0;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
            public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final C0YQQ<SearchMixFeed, C0YQN, C0YQO> c0yqq = this.LIZJ;
                return new MixBaseViewHolderCard(parent, cachalotContext, c0yqq) { // from class: X.0YQK
                    public static final List<SearchMixFeed> F = new ArrayList();
                    public final C0YQQ<SearchMixFeed, C0YQN, C0YQO> E;

                    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
                    public final void LJLJJL(SearchMixFeed searchMixFeed) {
                        if (searchMixFeed == null) {
                            return;
                        }
                        C0YQO c0yqo = new C0YQO();
                        c0yqo.LIZ = this.q;
                        c0yqo.LIZIZ = LJLJL();
                        c0yqo.LIZJ = this.l;
                        this.E.LIZJ(searchMixFeed, F, getBindPosition(), getHolder(), c0yqo);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(cachalotContext, parent, null);
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(cachalotContext, "context");
                        Intrinsics.checkNotNullParameter(c0yqq, "delegate");
                        this.E = c0yqq;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
                    public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
                        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                        C0YQN c0yqn = new C0YQN();
                        Fragment fragment = LJJLJ().LIZIZ;
                        c0yqn.LJI = fragment;
                        c0yqn.LIZJ = c1074360dxH;
                        c0yqn.LJ = "general_search";
                        c0yqn.LIZIZ = this.i;
                        c0yqn.LIZ = a0Var;
                        c0yqn.LJFF = this.k;
                        c0yqn.LIZLLL = (SearchRecomWordModel) ViewModelProviders.of(fragment).get(SearchRecomWordModel.class);
                        return this.E.LIZLLL(this.z, -1, c0yqn);
                    }
                };
            }
        };
    }
}
