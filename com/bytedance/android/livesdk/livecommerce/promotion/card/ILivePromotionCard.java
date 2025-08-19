package com.bytedance.android.livesdk.livecommerce.promotion.card;

import android.view.View;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import java.util.Map;

/* loaded from: classes7.dex */
public interface ILivePromotionCard {
    void LLLIL(PromotionParams promotionParams, UpdateType updateType);

    PromotionParams getPromotion();

    Map<PromotionCardModuleName, IPromotionUIConfig.Style> getUIConfig();

    View getView(PromotionCardModuleName promotionCardModuleName);

    void release();

    void updateUIConfig(Map<PromotionCardModuleName, IPromotionUIConfig.Style> map);

    public static final class DefaultImpls {
        public static /* synthetic */ View getView$default(ILivePromotionCard iLivePromotionCard, PromotionCardModuleName promotionCardModuleName, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    promotionCardModuleName = PromotionCardModuleName.Parent;
                }
                return iLivePromotionCard.getView(promotionCardModuleName);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getView");
        }
    }
}
