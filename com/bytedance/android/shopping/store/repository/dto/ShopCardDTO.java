package com.bytedance.android.shopping.store.repository.dto;

import X.C600780Nab;
import X.C604900NhF;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ShopCardDTO implements Serializable {

    @SerializedName("brand_tag")
    public final ECUrlModel brandTag;

    @SerializedName("living")
    public final Boolean living;

    @SerializedName("log_extra")
    public final Map<String, String> logExtra;

    @SerializedName("products")
    public final List<C604900NhF> products;

    @SerializedName("reputation")
    public final AuthorReputationDTO reputation;

    @SerializedName("shop_logo")
    public final ECUrlModel shopLogo;

    @SerializedName("shop_name")
    public final String shopName;

    @SerializedName("shop_xzg_info")
    public final C600780Nab shopXzgInfo;

    @SerializedName("store_url")
    public final String storeUrl;

    @SerializedName("tag_list")
    public final List<ECUrlModel> tagList;

    public final ECUrlModel getBrandTag() {
        return this.brandTag;
    }

    public final Boolean getLiving() {
        return this.living;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final List<C604900NhF> getProducts() {
        return this.products;
    }

    public final AuthorReputationDTO getReputation() {
        return this.reputation;
    }

    public final ECUrlModel getShopLogo() {
        return this.shopLogo;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final C600780Nab getShopXzgInfo() {
        return this.shopXzgInfo;
    }

    public final String getStoreUrl() {
        return this.storeUrl;
    }

    public final List<ECUrlModel> getTagList() {
        return this.tagList;
    }
}
