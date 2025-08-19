package com.bytedance.android.livesdk.livecommerce.utils;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECLiveDegradeConfig implements Serializable {

    @SerializedName("hot_atmosphere_degrade")
    public Integer enableHotAtmosphereDegrade;

    @SerializedName("live_marketing_short_touch")
    public Integer enableLiveMarketingShortTouch;

    @SerializedName("promotion_list_card_explaining_anim_degrade")
    public Integer enablePromotionListCardExplainingAnimDegrade;

    @SerializedName("promotion_list_card_sale_point_degrade")
    public Integer enablePromotionListCardSalePointDegrade;

    @SerializedName("promotion_list_interaction_msg_degrade")
    public Integer enablePromotionListInteractionMsgDegrade;

    @SerializedName("promotion_list_loading_degrade")
    public Integer enablePromotionListLoadingDegrade;

    @SerializedName("shopping_card_animation_degrade")
    public Integer enableShoppingCardAnimationDegrade;

    @SerializedName("shopping_card_bottom_anim_degrade")
    public Integer enableShoppingCardBottomAnimDegrade;

    @SerializedName("promotion_list_fling_max_velocity")
    public Integer liveListFlingMaxVelocity;

    public final Integer getEnableHotAtmosphereDegrade() {
        return this.enableHotAtmosphereDegrade;
    }

    public final Integer getEnableLiveMarketingShortTouch() {
        return this.enableLiveMarketingShortTouch;
    }

    public final Integer getEnablePromotionListCardExplainingAnimDegrade() {
        return this.enablePromotionListCardExplainingAnimDegrade;
    }

    public final Integer getEnablePromotionListCardSalePointDegrade() {
        return this.enablePromotionListCardSalePointDegrade;
    }

    public final Integer getEnablePromotionListInteractionMsgDegrade() {
        return this.enablePromotionListInteractionMsgDegrade;
    }

    public final Integer getEnablePromotionListLoadingDegrade() {
        return this.enablePromotionListLoadingDegrade;
    }

    public final Integer getEnableShoppingCardAnimationDegrade() {
        return this.enableShoppingCardAnimationDegrade;
    }

    public final Integer getEnableShoppingCardBottomAnimDegrade() {
        return this.enableShoppingCardBottomAnimDegrade;
    }

    public final Integer getLiveListFlingMaxVelocity() {
        return this.liveListFlingMaxVelocity;
    }

    public final void setEnableHotAtmosphereDegrade(Integer num) {
        this.enableHotAtmosphereDegrade = num;
    }

    public final void setEnableLiveMarketingShortTouch(Integer num) {
        this.enableLiveMarketingShortTouch = num;
    }

    public final void setEnablePromotionListCardExplainingAnimDegrade(Integer num) {
        this.enablePromotionListCardExplainingAnimDegrade = num;
    }

    public final void setEnablePromotionListCardSalePointDegrade(Integer num) {
        this.enablePromotionListCardSalePointDegrade = num;
    }

    public final void setEnablePromotionListInteractionMsgDegrade(Integer num) {
        this.enablePromotionListInteractionMsgDegrade = num;
    }

    public final void setEnablePromotionListLoadingDegrade(Integer num) {
        this.enablePromotionListLoadingDegrade = num;
    }

    public final void setEnableShoppingCardAnimationDegrade(Integer num) {
        this.enableShoppingCardAnimationDegrade = num;
    }

    public final void setEnableShoppingCardBottomAnimDegrade(Integer num) {
        this.enableShoppingCardBottomAnimDegrade = num;
    }

    public final void setLiveListFlingMaxVelocity(Integer num) {
        this.liveListFlingMaxVelocity = num;
    }
}
