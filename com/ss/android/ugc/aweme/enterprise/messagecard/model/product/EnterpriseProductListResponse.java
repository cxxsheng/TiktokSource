package com.ss.android.ugc.aweme.enterprise.messagecard.model.product;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes45.dex */
public final class EnterpriseProductListResponse implements Serializable {

    @SerializedName("data_list")
    public final List<ShopProduct> productList;

    @SerializedName("status_code")
    public final String statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("total")
    public final Integer total;

    public final List<ShopProduct> getProductList() {
        return this.productList;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public EnterpriseProductListResponse() {
        this(null, CollectionsKt__CollectionsKt.emptyList(), null, null);
    }

    public EnterpriseProductListResponse(Integer num, List<ShopProduct> list, String str, String str2) {
        this.total = num;
        this.productList = list;
        this.statusCode = str;
        this.statusMsg = str2;
    }
}
