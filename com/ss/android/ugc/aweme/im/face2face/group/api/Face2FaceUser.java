package com.ss.android.ugc.aweme.im.face2face.group.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Face2FaceUser implements Serializable, Cloneable {

    @SerializedName("f2f_invite_status")
    public int face2FaceInviteStatus;

    @SerializedName("label_text")
    public String labelText;

    @SerializedName("user_info")
    public User user;

    @SerializedName("user_type")
    public int userType;

    @SerializedName("user_type_24h_desc")
    public String userType24hDesc;

    public final int getFace2FaceInviteStatus() {
        return this.face2FaceInviteStatus;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final int getUserType() {
        return this.userType;
    }

    public final String getUserType24hDesc() {
        return this.userType24hDesc;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Face2FaceUser m902clone() {
        Face2FaceUser face2FaceUser = new Face2FaceUser();
        face2FaceUser.user = getUser();
        face2FaceUser.face2FaceInviteStatus = this.face2FaceInviteStatus;
        return face2FaceUser;
    }

    public final User getUser() {
        User user = this.user;
        if (user == null) {
            return new User();
        }
        Intrinsics.checkNotNull(user);
        return user;
    }

    public int hashCode() {
        int iHashCode = 0;
        if (getUser() == null) {
            return 0;
        }
        User user = getUser();
        if (user != null) {
            iHashCode = user.hashCode();
        }
        return iHashCode + this.face2FaceInviteStatus;
    }

    public final void setFace2FaceInviteStatus(int i) {
        this.face2FaceInviteStatus = i;
    }

    public final void setLabelText(String str) {
        this.labelText = str;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public final void setUserType(int i) {
        this.userType = i;
    }

    public final void setUserType24hDesc(String str) {
        this.userType24hDesc = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(Face2FaceUser.class, obj.getClass())) {
            return false;
        }
        Face2FaceUser face2FaceUser = (Face2FaceUser) obj;
        if (this.face2FaceInviteStatus == face2FaceUser.face2FaceInviteStatus && getUser() != null) {
            return Intrinsics.areEqual(getUser(), face2FaceUser.getUser());
        }
        if (face2FaceUser.getUser() == null) {
            return true;
        }
        return false;
    }
}
