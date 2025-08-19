package com.ss.android.ugc.aweme.face2face.net;

import com.google.common.base.Objects;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes24.dex */
public class Face2FaceInviteUser implements Serializable {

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

    public String getTaskToken() {
        return this.taskToken;
    }

    public int hashCode() {
        return Objects.hashCode(this.uId);
    }

    public void setTaskToken(String str) {
        this.taskToken = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Objects.equal(this.uId, ((Face2FaceInviteUser) obj).uId);
        }
        return false;
    }
}
