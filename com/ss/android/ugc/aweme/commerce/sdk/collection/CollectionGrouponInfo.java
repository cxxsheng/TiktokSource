package com.ss.android.ugc.aweme.commerce.sdk.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class CollectionGrouponInfo implements Serializable {

    @SerializedName("actual_amount")
    public final Integer actualAmount;

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName("favorite_tag")
    public final String favoriteTag;

    @SerializedName("groupon_id")
    public final Long grouponId;

    @SerializedName("groupon_tag")
    public final String grouponTag;

    @SerializedName("origin_amount")
    public final Integer originAmount;

    @SerializedName("product_type")
    public final String productType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("url")
    public final String url;

    public final Integer getActualAmount() {
        return this.actualAmount;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getFavoriteTag() {
        return this.favoriteTag;
    }

    public final Long getGrouponId() {
        return this.grouponId;
    }

    public final String getGrouponTag() {
        return this.grouponTag;
    }

    public final Integer getOriginAmount() {
        return this.originAmount;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }
}
