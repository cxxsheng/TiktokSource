package com.ss.android.ugc.aweme.common.follow;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class FollowUserButtonTextCombinedConfig implements Serializable {

    @SerializedName("contact_list")
    public final FollowUserButtonTextConfig contactList;

    /* renamed from: default, reason: not valid java name */
    @SerializedName("default")
    public final FollowUserButtonTextConfig f29default;

    @SerializedName("recommend_big_card")
    public final FollowUserButtonTextConfig recommendUserBigCard;

    @SerializedName("recommend_card_horizontal")
    public final FollowUserButtonTextConfig recommendUserHorizontal;

    @SerializedName("recommend_card_vertical")
    public final FollowUserButtonTextConfig recommendUserVertical;

    public final FollowUserButtonTextConfig getContactList() {
        return this.contactList;
    }

    public final FollowUserButtonTextConfig getDefault() {
        return this.f29default;
    }

    public final FollowUserButtonTextConfig getRecommendUserBigCard() {
        return this.recommendUserBigCard;
    }

    public final FollowUserButtonTextConfig getRecommendUserHorizontal() {
        return this.recommendUserHorizontal;
    }

    public final FollowUserButtonTextConfig getRecommendUserVertical() {
        return this.recommendUserVertical;
    }
}
