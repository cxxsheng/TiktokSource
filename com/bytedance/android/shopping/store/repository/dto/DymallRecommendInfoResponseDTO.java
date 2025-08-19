package com.bytedance.android.shopping.store.repository.dto;

import X.C604900NhF;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class DymallRecommendInfoResponseDTO extends CommerceBaseResponse {

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName("card_background_pic")
    public final ECUrlModel cardBackgroundPic;

    @SerializedName("guess_you_like")
    public final ShopBottomGuessYouLikeDTO guessYouLike;

    @SerializedName("has_next_page")
    public final Boolean hasNextPage;

    @SerializedName("log_extra")
    public final LogExtraDTO logExtra;

    @SerializedName("mall_url")
    public final String mallUrl;

    @SerializedName("module_type")
    public final Integer moduleType;

    @SerializedName("next_page_param")
    public final String nextPageParam;

    @SerializedName("products")
    public final List<C604900NhF> products;

    @SerializedName("recommend_text")
    public final String recommendText;

    @SerializedName("recommend_sub_text")
    public final String subTitle;

    @SerializedName("recommend_text_pic")
    public final ECUrlModel titlePic;

    public final String getButtonText() {
        return this.buttonText;
    }

    public final ECUrlModel getCardBackgroundPic() {
        return this.cardBackgroundPic;
    }

    public final ShopBottomGuessYouLikeDTO getGuessYouLike() {
        return this.guessYouLike;
    }

    public final Boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public final LogExtraDTO getLogExtra() {
        return this.logExtra;
    }

    public final String getMallUrl() {
        return this.mallUrl;
    }

    public final Integer getModuleType() {
        return this.moduleType;
    }

    public final String getNextPageParam() {
        return this.nextPageParam;
    }

    public final List<C604900NhF> getProducts() {
        return this.products;
    }

    public final String getRecommendText() {
        return this.recommendText;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final ECUrlModel getTitlePic() {
        return this.titlePic;
    }
}
