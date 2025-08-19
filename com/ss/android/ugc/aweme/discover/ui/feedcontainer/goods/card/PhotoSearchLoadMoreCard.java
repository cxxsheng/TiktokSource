package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C0YNM;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes12.dex */
public final class PhotoSearchLoadMoreCard extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile PhotoSearchLoadMoreCard LIZJ;
    public final String LIZIZ = "4567";

    public static PhotoSearchLoadMoreCard LIZ() {
        if (LIZJ == null) {
            synchronized (PhotoSearchLoadMoreCard.class) {
                if (LIZJ == null) {
                    LIZJ = new PhotoSearchLoadMoreCard();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        final Function1 function1;
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objLJFF = cachalotContext.LJFF("load_more_result");
        if (TypeIntrinsics.isFunctionOfArity(objLJFF, 1)) {
            function1 = (Function1) objLJFF;
        } else {
            function1 = null;
        }
        return new C0YNM(parent, cachalotContext, function1) { // from class: X.03l4
            public final /* synthetic */ ViewGroup k;
            public final /* synthetic */ Function1<View, Unit> l;

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
            public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() throws Throwable {
                int i = C876150YIo.y;
                ViewGroup parent2 = this.k;
                Function1<View, Unit> function12 = this.l;
                Intrinsics.checkNotNullParameter(parent2, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent2.getContext()), R.layout.__res_0x7f0d27c6, parent2, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C876150YIo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function12);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(parent, cachalotContext);
                this.k = parent;
                this.l = function1;
            }
        };
    }
}
