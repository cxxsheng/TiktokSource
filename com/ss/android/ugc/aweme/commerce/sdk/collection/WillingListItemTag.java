package com.ss.android.ugc.aweme.commerce.sdk.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class WillingListItemTag implements Serializable {

    @SerializedName("count")
    public final Long count;

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("tag_id")
    public final String tagId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final Long getCount() {
        return this.count;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTagId() {
        return this.tagId;
    }

    public final String getTitle() {
        return this.title;
    }
}
