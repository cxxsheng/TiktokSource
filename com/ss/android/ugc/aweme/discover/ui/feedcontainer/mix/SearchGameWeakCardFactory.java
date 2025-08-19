package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchGameWeakCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile SearchGameWeakCardFactory LIZIZ;

    public static SearchGameWeakCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchGameWeakCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchGameWeakCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public String getCardType() {
        return "7822080";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.0Xry
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchGameWeakCardViewHolder");
                ItemMobParam itemMobParam = this.q;
                Intrinsics.checkNotNull(itemMobParam);
                ((SearchGameWeakCardViewHolder) holder).v2(searchMixFeed, itemMobParam, C897930Z4i.LJIIIZ(LJJLJ()));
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
                int i = SearchGameWeakCardViewHolder.B;
                ViewGroup parent2 = this.z;
                C0Y11 c0y11 = this.k;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent2.getContext()), R.layout.__res_0x7f0d3016, parent2, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.video_view);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fc9);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                return new SearchGameWeakCardViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (SearchVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, interfaceC872300Y3t, a0Var, c0y11);
            }
        };
    }
}
