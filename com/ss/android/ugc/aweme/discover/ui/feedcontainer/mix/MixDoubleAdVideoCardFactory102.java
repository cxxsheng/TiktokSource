package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC870180Xy9;
import X.C867660Xu5;
import X.InterfaceC866970Xsy;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdMixStaggerVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class MixDoubleAdVideoCardFactory102 extends AbstractC870180Xy9 {
    public static volatile MixDoubleAdVideoCardFactory102 LIZLLL;

    public static MixDoubleAdVideoCardFactory102 LIZIZ() {
        if (LIZLLL == null) {
            synchronized (MixDoubleAdVideoCardFactory102.class) {
                if (LIZLLL == null) {
                    LIZLLL = new MixDoubleAdVideoCardFactory102();
                }
            }
        }
        return LIZLLL;
    }

    @Override // X.AbstractC870180Xy9
    public boolean LIZ() {
        return false;
    }

    public MixDoubleAdVideoCardFactory102() {
        this("7925760");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixDoubleAdVideoCardFactory102(String type) {
        super(type, SearchAdMixStaggerVideoViewHolder.x1);
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.AbstractC870180Xy9, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final InterfaceC866970Xsy interfaceC866970Xsy = this.LIZJ;
        return new C867660Xu5(parent, cachalotContext, interfaceC866970Xsy) { // from class: X.0Xtv
            @Override // X.C867660Xu5, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                if (searchMixFeed != null) {
                    C869160XwV.LIZ(searchMixFeed);
                    RecyclerView.ViewHolder holder = getHolder();
                    Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.search.SearchAdMixStaggerVideoViewHolder");
                    ((SearchAdMixStaggerVideoViewHolder) holder).K2(searchMixFeed, this.l, LJLJL(), getBindPosition());
                }
            }

            {
                boolean z = false;
                int i = 24;
            }
        };
    }
}
