package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.AbstractC878530YRs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchAiPullLoadHistoryCardFactory extends AbstractC878530YRs<String> {
    public static volatile SearchAiPullLoadHistoryCardFactory LIZIZ;

    public static SearchAiPullLoadHistoryCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiPullLoadHistoryCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiPullLoadHistoryCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999892";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractCachalotCard<String>(cachalotContext) { // from class: X.03dH
            public final View e;
            public final View f;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.f;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext);
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
                View viewInflate = LayoutInflater.from(cachalotContext.LIZJ).inflate(R.layout.__res_0x7f0d2f17, (ViewGroup) null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, -2));
                Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
                this.e = viewInflate;
                this.f = viewInflate;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final /* bridge */ /* synthetic */ void onBindData(Object obj, JSONObject jSONObject) {
            }
        };
    }
}
