package com.bytedance.android.shopping.anchorv3.guessulike.model;

import X.C334510CxC;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class ItemCardLiveStruct implements Serializable {
    public static final C334510CxC Companion = new Object() { // from class: X.0CxC
    };

    @SerializedName("avatar")
    public final ECUrlModel avatar;

    @SerializedName("cover")
    public final ECUrlModel cover;

    @SerializedName("follow_status")
    public final Integer followStatus;

    @SerializedName("link")
    public final ItemCardLiveLink link;

    @SerializedName("live_description")
    public final String liveDescription;

    @SerializedName("live_icon")
    public final ECUrlModel liveIcon;

    @SerializedName("nick_name")
    public final String nickName;

    @SerializedName("number")
    public final Long number;

    @SerializedName("product_count")
    public final Long productCount;

    @SerializedName("relation_tags")
    public final List<String> relationTags;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("status")
    public final Integer status;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("total_number")
    public final Long totalNumber;

    @SerializedName("uid")
    public final String uid;

    public final ECUrlModel getAvatar() {
        return this.avatar;
    }

    public final ECUrlModel getCover() {
        return this.cover;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final ItemCardLiveLink getLink() {
        return this.link;
    }

    public final String getLiveDescription() {
        return this.liveDescription;
    }

    public final ECUrlModel getLiveIcon() {
        return this.liveIcon;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final Long getNumber() {
        return this.number;
    }

    public final Long getProductCount() {
        return this.productCount;
    }

    public final List<String> getRelationTags() {
        return this.relationTags;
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
