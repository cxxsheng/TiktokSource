package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchCommodityAwemeExtra implements Serializable {

    @SerializedName("display_text")
    public String displayText;

    @SerializedName("elastic_images")
    public List<SearchCommodityAwemeExtraImage> elasticImages;

    @SerializedName("main_image_tag")
    public MainImageTag mainImageTag;

    @SerializedName("origin_price_str")
    public String originPrice;

    @SerializedName("price")
    public Integer price;

    @SerializedName("price_style")
    public int priceStyle;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("sale_icon")
    public String saleIcon;

    @SerializedName("sale_text")
    public String saleText;

    @SerializedName("status_icon")
    public SearchCommodityAwemeExtraImage statusIcon;

    @SerializedName("strong_price_prefix")
    public CommonText strongPricePrefix;

    @SerializedName("tag_infos")
    public List<? extends SearchCommodityTagInfo> tagInfos;
    public String tagInfosJson;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getDisplayText() {
        return this.displayText;
    }

    public final List<SearchCommodityAwemeExtraImage> getElasticImages() {
        return this.elasticImages;
    }

    public final MainImageTag getMainImageTag() {
        return this.mainImageTag;
    }

    public final String getOriginPrice() {
        return this.originPrice;
    }

    public final Integer getPrice() {
        return this.price;
    }

    public final int getPriceStyle() {
        return this.priceStyle;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getSaleIcon() {
        return this.saleIcon;
    }

    public final String getSaleText() {
        return this.saleText;
    }

    public final SearchCommodityAwemeExtraImage getStatusIcon() {
        return this.statusIcon;
    }

    public final CommonText getStrongPricePrefix() {
        return this.strongPricePrefix;
    }

    public final List<SearchCommodityTagInfo> getTagInfos() {
        return this.tagInfos;
    }

    public final String getTagInfosJson() {
        return this.tagInfosJson;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDisplayText(String str) {
        this.displayText = str;
    }

    public final void setElasticImages(List<SearchCommodityAwemeExtraImage> list) {
        this.elasticImages = list;
    }

    public final void setMainImageTag(MainImageTag mainImageTag) {
        this.mainImageTag = mainImageTag;
    }

    public final void setOriginPrice(String str) {
        this.originPrice = str;
    }

    public final void setPrice(Integer num) {
        this.price = num;
    }

    public final void setPriceStyle(int i) {
        this.priceStyle = i;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setSaleIcon(String str) {
        this.saleIcon = str;
    }

    public final void setSaleText(String str) {
        this.saleText = str;
    }

    public final void setStatusIcon(SearchCommodityAwemeExtraImage searchCommodityAwemeExtraImage) {
        this.statusIcon = searchCommodityAwemeExtraImage;
    }

    public final void setStrongPricePrefix(CommonText commonText) {
        this.strongPricePrefix = commonText;
    }

    public final void setTagInfos(List<? extends SearchCommodityTagInfo> list) {
        this.tagInfos = list;
    }

    public final void setTagInfosJson(String str) {
        this.tagInfosJson = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
