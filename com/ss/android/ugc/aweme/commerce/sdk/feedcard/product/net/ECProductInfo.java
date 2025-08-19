package com.ss.android.ugc.aweme.commerce.sdk.feedcard.product.net;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes12.dex */
public final class ECProductInfo {

    @SerializedName("interested_products")
    public final List<InterestedProducts> interestedProducts;

    @SerializedName("uid_time")
    public final String uidTime;

    public final List<InterestedProducts> getInterestedProducts() {
        return this.interestedProducts;
    }

    public final String getUidTime() {
        return this.uidTime;
    }
}
