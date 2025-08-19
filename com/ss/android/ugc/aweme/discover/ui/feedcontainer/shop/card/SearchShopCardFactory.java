package com.ss.android.ugc.aweme.discover.ui.feedcontainer.shop.card;

import X.AbstractC878530YRs;
import X.C0YI6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.shop.SearchShopViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchShopCardFactory extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile SearchShopCardFactory LIZJ;
    public final String LIZIZ = "1057";

    public static SearchShopCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchShopCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchShopCardFactory();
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
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0YI6<SearchAggregateCommodity>(parent, cachalotContext) { // from class: X.0YI5
            public final C872670Y5e g;
            public final View h;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.h;
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [X.0Y5e, androidx.recyclerview.widget.RecyclerView$ViewHolder] */
            {
                super(cachalotContext);
                ?? r2 = new SearchShopViewHolder(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31ca, parent, false), this.e.LJII(), this.e.LIZ(), BtmSDK.INSTANCE.getPageId(PageFinder.via((View) parent))) { // from class: X.0Y5e
                    public final /* synthetic */ C0YI5 L;

                    @Override // kotlin.jvm.functions.Function2
                    public final Unit invoke(SearchAggregateCommodity p1, RecyclerView.ViewHolder viewHolder) {
                        RecyclerView.ViewHolder p2 = viewHolder;
                        Intrinsics.checkNotNullParameter(p1, "p1");
                        Intrinsics.checkNotNullParameter(p2, "p2");
                        this.L.f.LJIILIIL(p2, p1);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        C871010XzU c871010XzU = C871010XzU.a;
                        this.L = this;
                        Intrinsics.checkNotNull(view);
                        super(view, a0Var, interfaceC872300Y3t, c871010XzU, false, null, str);
                    }
                };
                this.g = r2;
                View itemView = r2.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                this.h = itemView;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindData(java.lang.Object r15, org.json.JSONObject r16) {
                /*
                    Method dump skipped, instructions count: 330
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0YI5.onBindData(java.lang.Object, org.json.JSONObject):void");
            }
        };
    }
}
