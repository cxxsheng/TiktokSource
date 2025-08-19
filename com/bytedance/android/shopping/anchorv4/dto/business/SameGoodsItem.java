package com.bytedance.android.shopping.anchorv4.dto.business;

import X.C322740CeD;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SameGoodsItem implements Serializable {

    @SerializedName("product")
    public final C322740CeD product;

    @SerializedName("type")
    public final Integer type = 0;

    @SerializedName("id")
    public final String id = "";

    public final String getId() {
        return this.id;
    }

    public final C322740CeD getProduct() {
        return this.product;
    }

    public final Integer getType() {
        return this.type;
    }
}
