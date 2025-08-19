package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.FixBindCardNonPlayErrorExperiment;
import com.ss.android.ugc.aweme.discover.alading.SearchPlayMusicAladdinViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MixPlayMusicAladdinCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile MixPlayMusicAladdinCardFactory LIZIZ;

    public static MixPlayMusicAladdinCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (MixPlayMusicAladdinCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MixPlayMusicAladdinCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "7457536";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.0Y0Q
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.SearchPlayMusicAladdinViewHolder");
                SearchPlayMusicAladdinViewHolder searchPlayMusicAladdinViewHolder = (SearchPlayMusicAladdinViewHolder) holder;
                searchPlayMusicAladdinViewHolder.s2(searchMixFeed);
                if (FixBindCardNonPlayErrorExperiment.LIZ()) {
                    searchPlayMusicAladdinViewHolder.h2(this.j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) throws Throwable {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                int i = SearchPlayMusicAladdinViewHolder.s;
                ViewGroup parent2 = this.z;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent2.getContext()), R.layout.__res_0x7f0d3180, parent2, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                return new SearchPlayMusicAladdinViewHolder((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t, a0Var);
            }
        };
    }
}
