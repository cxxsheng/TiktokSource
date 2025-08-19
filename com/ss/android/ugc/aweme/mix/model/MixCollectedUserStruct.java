package com.ss.android.ugc.aweme.mix.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class MixCollectedUserStruct implements Serializable {

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("follower_status")
    public Integer followerStatus;

    @SerializedName("is_from_notice")
    public boolean isFromNotice;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("uid")
    public String uid;

    @SerializedName("follow_status")
    public Integer followStatus = 0;

    @SerializedName("user_not_see")
    public Integer userNotSee = -1;

    @SerializedName("secret")
    public Integer secret = 0;

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final Integer getFollowerStatus() {
        return this.followerStatus;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Integer getSecret() {
        return this.secret;
    }

    public final String getUid() {
        return this.uid;
    }

    public final Integer getUserNotSee() {
        return this.userNotSee;
    }

    public final boolean isFromNotice() {
        return this.isFromNotice;
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public final void setFollowStatus(Integer num) {
        this.followStatus = num;
    }

    public final void setFollowerStatus(Integer num) {
        this.followerStatus = num;
    }

    public final void setFromNotice(boolean z) {
        this.isFromNotice = z;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setSecret(Integer num) {
        this.secret = num;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setUserNotSee(Integer num) {
        this.userNotSee = num;
    }
}
