package com.ss.android.ugc.aweme.im.face2face.group.api;

import com.google.common.base.Objects;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Face2FaceInviteUser implements Serializable {

    @SerializedName("avatar_medium")
    public UrlModel avatarMedium;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("follower_status")
    public int followerStatus;

    @SerializedName("sec_uid")
    public String mSecUid;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("remark_name")
    public String remarkName;

    @SerializedName("task_token")
    public String taskToken;

    @SerializedName("uid")
    public String uId;

    public final UrlModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final int getFollowerStatus() {
        return this.followerStatus;
    }

    public final String getMSecUid() {
        return this.mSecUid;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getRemarkName() {
        return this.remarkName;
    }

    public final String getTaskToken() {
        return this.taskToken;
    }

    public final String getUId() {
        return this.uId;
    }

    public int hashCode() {
        return Objects.hashCode(this.uId);
    }

    public final void setAvatarMedium(UrlModel urlModel) {
        this.avatarMedium = urlModel;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setFollowerStatus(int i) {
        this.followerStatus = i;
    }

    public final void setMSecUid(String str) {
        this.mSecUid = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setRemarkName(String str) {
        this.remarkName = str;
    }

    public final void setTaskToken(String str) {
        this.taskToken = str;
    }

    public final void setUId(String str) {
        this.uId = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(Face2FaceInviteUser.class, obj.getClass())) {
            return Objects.equal(this.uId, ((Face2FaceInviteUser) obj).uId);
        }
        return false;
    }
}
