package com.bytedance.android.shopping.inflow.product.model;

import X.C0DQG;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FeedCardUser implements Serializable {
    public static final C0DQG Companion = new Object() { // from class: X.0DQG
    };
    public static final long serialVersionUID = -21392;

    @SerializedName("avatar")
    public final ECUrlModel avatar;

    @SerializedName("follow_count")
    public final Long followCount;

    @SerializedName("follow_status")
    public final Integer followStatus;

    @SerializedName("id")
    public final String id;

    @SerializedName("is_live")
    public final boolean isLive;

    @SerializedName("link")
    public final String link;

    @SerializedName("name")
    public final String name;

    @SerializedName("room_id")
    public final Long roomId;

    @SerializedName("sec_uid")
    public final String secUid;

    public final ECUrlModel getAvatar() {
        return this.avatar;
    }

    public final Long getFollowCount() {
        return this.followCount;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final boolean isLive() {
        return this.isLive;
    }
}
