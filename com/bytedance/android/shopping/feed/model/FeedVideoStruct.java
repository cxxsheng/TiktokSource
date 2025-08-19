package com.bytedance.android.shopping.feed.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class FeedVideoStruct implements Serializable {

    @SerializedName("addr")
    public final ECUrlModel addr;

    @SerializedName("cover")
    public final ECUrlModel cover;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    @SerializedName("id")
    public final String id;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("link")
    public final String link;

    @SerializedName("link_with_product")
    public final String linkWithProduct;

    @SerializedName("rec_reason")
    public final RecReason recReason;

    @SerializedName("seconds")
    public final Long seconds;

    @SerializedName("uid")
    public final String uid;

    public final ECUrlModel getAddr() {
        return this.addr;
    }

    public final ECUrlModel getCover() {
        return this.cover;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getId() {
        return this.id;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getLinkWithProduct() {
        return this.linkWithProduct;
    }

    public final RecReason getRecReason() {
        return this.recReason;
    }

    public final Long getSeconds() {
        return this.seconds;
    }

    public final String getUid() {
        return this.uid;
    }
}
