package com.ss.android.ugc.aweme.search.generalabstract;

import X.AbstractC878530YRs;
import X.C2425031Jpq;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class GeneralAbstractAILabelCardFactory extends AbstractC878530YRs<C2425031Jpq> {
    public static volatile GeneralAbstractAILabelCardFactory LIZIZ;

    public static GeneralAbstractAILabelCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (GeneralAbstractAILabelCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GeneralAbstractAILabelCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "local_ai_label";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractCachalotCard<C2425031Jpq>(parent, cachalotContext) { // from class: X.03fB
            public final ViewGroup e;
            public ImageView f;
            public SmartImageView g;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() throws Throwable {
                String str2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext().LIZJ), R.layout.__res_0x7f0d3017, this.e, false);
                if (C0Z8X.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext())) {
                    str2 = "#80FFFFFF";
                } else {
                    str2 = "#FF73747B";
                }
                this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._h_res_0x7f0a0659);
                this.g = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._i_res_0x7f0a065a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._j_res_0x7f0a065b);
                ImageView imageView = this.f;
                if (imageView != null) {
                    imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
                this.e = parent;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                SmartImageView smartImageView = this.g;
                if (smartImageView != null) {
                    smartImageView.setVisibility(8);
                }
                ImageView imageView = this.f;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            }
        };
    }
}
