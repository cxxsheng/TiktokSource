package com.ss.android.ugc.aweme.commerce.sdk.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class WillingListItemSeed implements Serializable {

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("seed_id")
    public final String seedId;

    @SerializedName("seed_tag")
    public final String seedTag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("url")
    public final String url;

    @SerializedName("views")
    public final String views;

    public final UrlModel getCover() {
        return this.cover;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getSeedId() {
        return this.seedId;
    }

    public final String getSeedTag() {
        return this.seedTag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getViews() {
        return this.views;
    }
}
