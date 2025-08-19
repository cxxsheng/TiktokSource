package com.ss.android.ugc.aweme.commerce.sdk.search;

import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionListItemHolderUIConfig {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ILivePromotionCard promotionCard, boolean z) {
        Intrinsics.checkNotNullParameter(promotionCard, "promotionCard");
        IPromotionUIConfig.Companion.getClass();
        UIConfigFactory uIConfigFactory = new UIConfigFactory(IPromotionUIConfig.Companion.LIZ().a);
        uIConfigFactory.module(PromotionCardModuleName.ImageAreaBottomTip, AFLambdaS368S0000000_14.get$arr$(262));
        if (z) {
            uIConfigFactory.module(PromotionCardModuleName.Parent, AFLambdaS368S0000000_14.get$arr$(264));
            uIConfigFactory.module(PromotionCardModuleName.Title, AFLambdaS368S0000000_14.get$arr$(266));
        }
        promotionCard.updateUIConfig(uIConfigFactory.build());
    }
}
