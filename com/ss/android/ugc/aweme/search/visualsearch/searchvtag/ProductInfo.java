package com.ss.android.ugc.aweme.search.visualsearch.searchvtag;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class ProductInfo implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("cover_image_url")
    public String imageUrl;

    @SerializedName("product_id")
    public Long productId;

    @SerializedName("rel_score")
    public Float realScore;
}
