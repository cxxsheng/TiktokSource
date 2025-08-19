package com.bytedance.android.shopping.feed.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class FeedLiveStruct implements Serializable {

    @SerializedName("cover")
    public final ECUrlModel cover;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    @SerializedName("like_count")
    public final Long likeCount;

    @SerializedName("link")
    public final String link;

    @SerializedName("link_with_product")
    public final String linkWithProduct;

    @SerializedName("live_description")
    public final String liveDescription;

    @SerializedName("live_icon")
    public final ECUrlModel liveIcon;

    @SerializedName("number")
    public final Long number;

    @SerializedName("product_count")
    public final Long productCount;

    @SerializedName("rec_reason")
    public final RecReason recReason;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("stream_data")
    public final String streamData;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("total_number")
    public final Long totalNumber;

    @SerializedName("uid")
    public final String uid;

    public final ECUrlModel getCover() {
        return this.cover;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Long getLikeCount() {
        return this.likeCount;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getLinkWithProduct() {
        return this.linkWithProduct;
    }

    public final String getLiveDescription() {
        return this.liveDescription;
    }

    public final ECUrlModel getLiveIcon() {
        return this.liveIcon;
    }

    public final Long getNumber() {
        return this.number;
    }

    public final Long getProductCount() {
        return this.productCount;
    }

    public final RecReason getRecReason() {
        return this.recReason;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getStreamData() {
        return this.streamData;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getTotalNumber() {
        return this.totalNumber;
    }

    public final String getUid() {
        return this.uid;
    }
}
