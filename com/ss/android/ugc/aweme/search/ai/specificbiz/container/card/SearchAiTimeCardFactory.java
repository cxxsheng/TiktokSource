package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.AbstractC878530YRs;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchAiTimeCardFactory extends AbstractC878530YRs<String> {
    public static volatile SearchAiTimeCardFactory LIZIZ;

    public static SearchAiTimeCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiTimeCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiTimeCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "666987";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractCachalotCard<String>(cachalotContext) { // from class: X.03eg
            public final TextView e;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext);
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
                TextView textView = new TextView(cachalotContext.LIZJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, -2));
                textView.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                textView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(cachalotContext.LIZJ.getResources(), R.color.__res_0x7f060198));
                textView.setGravity(17);
                this.e = textView;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                String str2 = (String) obj;
                TextView textView = this.e;
                if (str2 == null) {
                    str2 = "";
                }
                textView.setText(str2);
            }
        };
    }
}
