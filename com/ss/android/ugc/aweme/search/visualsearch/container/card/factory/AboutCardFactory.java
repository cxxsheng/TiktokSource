package com.ss.android.ugc.aweme.search.visualsearch.container.card.factory;

import X.AbstractC878530YRs;
import X.C0YI6;
import X.C351501Hy;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class AboutCardFactory extends AbstractC878530YRs<C351501Hy> {
    public static volatile AboutCardFactory LIZJ;
    public final String LIZIZ = "6144512";

    public static AboutCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (AboutCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new AboutCardFactory();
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
        return new C0YI6<C351501Hy>(parent, cachalotContext) { // from class: X.03fA
            public final View g;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.g;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                String strLIZ;
                C351501Hy c351501Hy = (C351501Hy) obj;
                View view = this.g;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) view;
                if (c351501Hy != null) {
                    strLIZ = c351501Hy.LIZ();
                } else {
                    strLIZ = null;
                }
                textView.setText(strLIZ);
            }

            {
                super(cachalotContext);
                TextView textView = new TextView(parent.getContext());
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.topMargin = (int) C850710XIs.LIZIZ(16);
                marginLayoutParams.leftMargin = (int) C850710XIs.LIZIZ(8);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
                textView.setTextSize(17.0f);
                this.g = textView;
            }
        };
    }
}
