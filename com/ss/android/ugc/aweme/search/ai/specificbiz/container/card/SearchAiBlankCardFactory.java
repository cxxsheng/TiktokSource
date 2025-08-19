package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.AbstractC878530YRs;
import X.C796902xA;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchAiBlankCardFactory extends AbstractC878530YRs<C796902xA> {
    public static volatile SearchAiBlankCardFactory LIZIZ;

    public static SearchAiBlankCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiBlankCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiBlankCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "666981";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractCachalotCard<C796902xA>(cachalotContext) { // from class: X.03cR
            public final View e;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext);
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
                View view = new View(cachalotContext.LIZJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, 0));
                this.e = view;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                int i;
                Integer num;
                C796902xA c796902xA = (C796902xA) obj;
                View view = this.e;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (c796902xA != null) {
                    i = c796902xA.a;
                } else {
                    i = 0;
                }
                layoutParams.height = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                if (c796902xA != null && (num = c796902xA.b) != null) {
                    this.e.setBackgroundColor(num.intValue());
                } else {
                    this.e.setBackground(null);
                }
            }
        };
    }
}
