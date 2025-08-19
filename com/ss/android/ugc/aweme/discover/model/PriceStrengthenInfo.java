package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PriceStrengthenInfo implements Serializable {

    @SerializedName("price_grab_icon")
    public UrlModel priceGrabIcon;

    @SerializedName("price_prefix")
    public CommonText pricePrefix;

    @SerializedName("price_suffix")
    public CommonText priceSuffix;

    @SerializedName("price_tag")
    public UrlModel priceTag;

    @SerializedName("price_trend_bg")
    public UrlModel priceTrendBg;

    @SerializedName("price_under_line")
    public CommonText priceUnderline;

    public final UrlModel getPriceGrabIcon() {
        return this.priceGrabIcon;
    }

    public final CommonText getPricePrefix() {
        return this.pricePrefix;
    }

    public final CommonText getPriceSuffix() {
        return this.priceSuffix;
    }

    public final UrlModel getPriceTag() {
        return this.priceTag;
    }

    public final UrlModel getPriceTrendBg() {
        return this.priceTrendBg;
    }

    public final CommonText getPriceUnderline() {
        return this.priceUnderline;
    }

    public final void setPriceGrabIcon(UrlModel urlModel) {
        this.priceGrabIcon = urlModel;
    }

    public final void setPricePrefix(CommonText commonText) {
        this.pricePrefix = commonText;
    }

    public final void setPriceSuffix(CommonText commonText) {
        this.priceSuffix = commonText;
    }

    public final void setPriceTag(UrlModel urlModel) {
        this.priceTag = urlModel;
    }

    public final void setPriceTrendBg(UrlModel urlModel) {
        this.priceTrendBg = urlModel;
    }

    public final void setPriceUnderline(CommonText commonText) {
        this.priceUnderline = commonText;
    }
}
