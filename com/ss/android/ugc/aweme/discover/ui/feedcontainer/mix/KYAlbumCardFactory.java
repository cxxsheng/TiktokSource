package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class KYAlbumCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile KYAlbumCardFactory LIZIZ;

    public static KYAlbumCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (KYAlbumCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new KYAlbumCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "2709248";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixVideoCard(parent, cachalotContext) { // from class: X.0Xqp
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixVideoCard, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                C887790YlS searchCardInfo;
                RecyclerView.ViewHolder holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchAladdinKyAlbumViewHolder");
                C865600Xql c865600Xql = (C865600Xql) holder;
                if (searchMixFeed != null) {
                    searchCardInfo = searchMixFeed.getSearchCardInfo();
                } else {
                    searchCardInfo = null;
                }
                c865600Xql.v5(searchCardInfo, this.l);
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
            public final C868340XvB LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) throws Throwable {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                int i = C865600Xql.Z5;
                ViewGroup parent2 = this.z;
                InterfaceC872300Y3t interfaceC872300Y3t2 = this.i;
                MixItemInteractListener mixItemInteractListener = this.l;
                Intrinsics.checkNotNull(mixItemInteractListener);
                String eventType = mixItemInteractListener.a.getEventType();
                Object objLIZLLL = getContext().LIZLLL(Fragment.class);
                Intrinsics.checkNotNull(objLIZLLL);
                ViewModelProviders.of((Fragment) objLIZLLL).get(SearchRecomWordModel.class);
                Intrinsics.checkNotNullParameter(parent2, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent2.getContext()), R.layout.__res_0x7f0d304d, parent2, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout");
                C865600Xql c865600Xql = new C865600Xql((FollowFeedLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t2, a0Var, c1074360dxH);
                c865600Xql.p1 = eventType;
                c865600Xql.X4 = this.k;
                return c865600Xql;
            }
        };
    }
}
