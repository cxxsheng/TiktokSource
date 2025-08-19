package com.ss.android.ugc.aweme.face2face.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareStatusStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;

/* loaded from: classes24.dex */
public class Face2FaceUser implements Serializable {

    @SerializedName("can_share")
    public int canShare;

    @SerializedName("f2f_invite_status")
    public int face2FaceInviteStatus;

    @SerializedName("label_text")
    public String labelText;

    @SerializedName("share_status")
    public InstantShareStatusStruct shareStatus;

    @SerializedName("user_info")
    public User user;

    @SerializedName("user_type")
    public int userType;

    @SerializedName("user_type_24h_desc")
    public String userType24hDesc;

    public int getCanShare() {
        return this.canShare;
    }

    public String getLabelText() {
        return this.labelText;
    }

    public InstantShareStatusStruct getShareStatus() {
        return this.shareStatus;
    }

    public int getUserType() {
        return this.userType;
    }

    public String getUserType24hDesc() {
        return this.userType24hDesc;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Face2FaceUser m832clone() {
        Face2FaceUser face2FaceUser = new Face2FaceUser();
        face2FaceUser.user = this.user;
        face2FaceUser.face2FaceInviteStatus = this.face2FaceInviteStatus;
        return face2FaceUser;
    }

    public User getUser() {
        User user = this.user;
        if (user == null) {
            return new User();
        }
        return user;
    }

    public int hashCode() {
        User user = this.user;
        if (user != null) {
            return user.hashCode() + this.face2FaceInviteStatus;
        }
        return 0;
    }

    public void setLabelText(String str) {
        this.labelText = str;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setUserType(int i) {
        this.userType = i;
    }

    public void setUserType24hDesc(String str) {
        this.userType24hDesc = str;
    }

    public boolean equals(Object obj) {
        User user;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Face2FaceUser face2FaceUser = (Face2FaceUser) obj;
        if (this.face2FaceInviteStatus == face2FaceUser.face2FaceInviteStatus && (user = this.user) != null) {
            return user.equals(face2FaceUser.user);
        }
        if (face2FaceUser.user == null) {
            return true;
        }
        return false;
    }
}
