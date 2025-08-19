package com.bytedance.android.shopping.feed.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes52.dex */
public final class RecReason implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("cover")
    public final ECUrlModel cover;

    @SerializedName("link")
    public final String link;

    @SerializedName("rank_id")
    public final String rankId;

    @SerializedName("rank_no")
    public final Long rankNo;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("type_name")
    public final String typeName;

    @SerializedName("uid")
    public final String uid;

    public final String getContent() {
        return this.content;
    }

    public final ECUrlModel getCover() {
        return this.cover;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getRankId() {
        return this.rankId;
    }

    public final Long getRankNo() {
        return this.rankNo;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public final String getUid() {
        return this.uid;
    }
}
