package com.bytedance.android.shopping.anchorv3.anchorv3.repository.dto;

import com.bytedance.android.ec.model.response.anchorv3.CountryItemStruct;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionProductHaiNanStruct implements Serializable {

    @SerializedName("brand_country")
    public final CountryItemStruct brandCountry;

    @SerializedName("purchase_qualification")
    public final PurchaseQualificationStruct purchaseQualification;

    public static final class PurchaseQualificationStruct implements Serializable {

        @SerializedName("text")
        public final String text;

        @SerializedName("url")
        public final String url;

        public final String getText() {
            return this.text;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    public final CountryItemStruct getBrandCountry() {
        return this.brandCountry;
    }

    public final PurchaseQualificationStruct getPurchaseQualification() {
        return this.purchaseQualification;
    }
}
