package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class MixMovieCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile MixMovieCardFactory LIZIZ;

    public static MixMovieCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (MixMovieCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MixMovieCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public String getCardType() {
        return "9497856";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.1HIG
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onAttachedToWindow() {
                super.onAttachedToWindow();
                RecyclerView.ViewHolder holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMovieViewHolder");
                ((C1HIH) holder).R2(null, "single");
            }

            /* JADX WARN: Removed duplicated region for block: B:222:0x0593  */
            /* JADX WARN: Removed duplicated region for block: B:231:0x05c4  */
            /* JADX WARN: Removed duplicated region for block: B:234:0x05cd  */
            /* JADX WARN: Removed duplicated region for block: B:235:0x05d0  */
            /* JADX WARN: Removed duplicated region for block: B:236:0x05d4  */
            /* JADX WARN: Removed duplicated region for block: B:238:0x05dd  */
            /* JADX WARN: Type inference failed for: r0v127, types: [X.1HII] */
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJLJJL(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r18) {
                /*
                    Method dump skipped, instructions count: 1617
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1HIG.LJLJJL(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed):void");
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
                int i = C1HIH.C3;
                ViewGroup parent2 = this.z;
                InterfaceC872300Y3t interfaceC872300Y3t2 = this.i;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                return new C1HIH(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d305b, parent2), interfaceC872300Y3t2, a0Var);
            }
        };
    }
}
