package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.AbstractC878530YRs;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchAiDividerCardFactory extends AbstractC878530YRs<String> {
    public static volatile SearchAiDividerCardFactory LIZIZ;

    public static SearchAiDividerCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiDividerCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiDividerCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999663";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractCachalotCard<String>(cachalotContext) { // from class: X.03cT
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
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                float f = 0;
                float f2 = 12;
                marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cachalotContext.LIZJ, R.color.__res_0x7f06001d));
                this.e = view;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final /* bridge */ /* synthetic */ void onBindData(Object obj, JSONObject jSONObject) {
            }
        };
    }
}
