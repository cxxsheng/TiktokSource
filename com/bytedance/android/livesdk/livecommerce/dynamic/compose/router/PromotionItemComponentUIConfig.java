package com.bytedance.android.livesdk.livecommerce.dynamic.compose.router;

import com.bytedance.android.ec.common.api.NewPromotionListItemModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PromotionItemComponentUIConfig {
    public static final int LIZIZ(JSONObject jSONObject, NewPromotionListItemModuleName newPromotionListItemModuleName) {
        int i = 0;
        if (jSONObject != null && jSONObject.optBoolean(newPromotionListItemModuleName.getModuleName(), true)) {
            i = 1;
        }
        return i ^ 1;
    }

    public static void LIZ(ILivePromotionCard promotionCard, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(promotionCard, "promotionCard");
        IPromotionUIConfig.Companion.getClass();
        promotionCard.updateUIConfig(new UIConfigFactory(IPromotionUIConfig.Companion.LIZ().a).module(PromotionCardModuleName.InfoAreaModule, new ALambdaS898S0100000_14(jSONObject, 47)).module(PromotionCardModuleName.BottomModule, new ALambdaS898S0100000_14(jSONObject, 48)).module(PromotionCardModuleName.ImageAreaBottomTip, new ALambdaS898S0100000_14(jSONObject, 49)).module(PromotionCardModuleName.Parent, AFLambdaS368S0000000_14.get$arr$(33)).build());
    }
}
