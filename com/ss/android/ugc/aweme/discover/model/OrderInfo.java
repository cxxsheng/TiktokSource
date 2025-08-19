package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class OrderInfo implements Serializable {

    @SerializedName("id")
    public String id;

    @SerializedName("product_list")
    public List<Commodity> productList;

    @SerializedName("schema")
    public String schema;

    @SerializedName("total_text")
    public String totalText;

    public final String getId() {
        return this.id;
    }

    public final List<Commodity> getProductList() {
        return this.productList;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTotalText() {
        return this.totalText;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setProductList(List<Commodity> list) {
        this.productList = list;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTotalText(String str) {
        this.totalText = str;
    }
}
