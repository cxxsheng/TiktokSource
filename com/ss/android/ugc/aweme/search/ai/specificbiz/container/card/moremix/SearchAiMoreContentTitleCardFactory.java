package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.moremix;

import X.AbstractC878530YRs;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchAiMoreContentTitleCardFactory extends AbstractC878530YRs<SearchAiMoreContentTitleCardInfo> {
    public static volatile SearchAiMoreContentTitleCardFactory LIZIZ;

    public static SearchAiMoreContentTitleCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiMoreContentTitleCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiMoreContentTitleCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999889";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractCachalotCard<SearchAiMoreContentTitleCardInfo>(cachalotContext) { // from class: X.03eu
            public final View e;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.e;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext);
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
                TextView textView = new TextView(cachalotContext.LIZJ);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                textView.setTextSize(16.0f);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.leftMargin = (int) C938603ev.LIZ(20);
                marginLayoutParams.topMargin = (int) C938603ev.LIZ(20);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(cachalotContext.LIZJ.getResources(), R.color.TextPrimary));
                this.e = textView;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                String str2;
                Map<String, String> serverLogData;
                SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
                View view = this.e;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) view;
                if (searchMixFeed != null && (serverLogData = searchMixFeed.getServerLogData()) != null) {
                    str2 = serverLogData.get(MiPushMessage.KEY_TITLE);
                } else {
                    str2 = null;
                }
                textView.setText(str2);
            }
        };
    }
}
