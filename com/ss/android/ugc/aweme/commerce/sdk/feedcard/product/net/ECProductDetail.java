package com.ss.android.ugc.aweme.commerce.sdk.feedcard.product.net;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes18.dex */
public final class ECProductDetail {

    @SerializedName("aweme_type")
    public final Integer awemeType;

    @SerializedName("bgm_transition_time")
    public final List<Long> bgmTransitionTime;

    @SerializedName("bgm_url")
    public final String bgmUrl;

    @SerializedName("bgm_vid")
    public final String bgmVid;

    @SerializedName("bkg_img_url")
    public final ImageUrl bkgImgUrl;

    @SerializedName("business_id")
    public final String businessId;

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("request_id")
    public final String logId;

    @SerializedName("mall_button_text")
    public final String mallButtonText;

    @SerializedName("mall_button_url")
    public final String mallButtonUrl;

    @SerializedName("prod_cards")
    public final List<ECProductCard> prodCards;

    @SerializedName("theme_url")
    public final String themeUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("trend_id")
    public final String trendId;

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final List<Long> getBgmTransitionTime() {
        return this.bgmTransitionTime;
    }

    public final String getBgmUrl() {
        return this.bgmUrl;
    }

    public final String getBgmVid() {
        return this.bgmVid;
    }

    public final ImageUrl getBkgImgUrl() {
        return this.bkgImgUrl;
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getMallButtonText() {
        return this.mallButtonText;
    }

    public final String getMallButtonUrl() {
        return this.mallButtonUrl;
    }

    public final List<ECProductCard> getProdCards() {
        return this.prodCards;
    }

    public final String getThemeUrl() {
        return this.themeUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrendId() {
        return this.trendId;
    }
}
