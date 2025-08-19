package com.ss.android.ugc.aweme.face2face.net;

import com.google.common.base.Objects;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.F2fCouponInfo;
import java.io.Serializable;

/* loaded from: classes24.dex */
public class Face2FaceNotice implements Serializable {

    @SerializedName("ad")
    public AdStruct adStruct;

    @SerializedName("card_type")
    public int cardType;

    @SerializedName("coupon_info")
    public F2fCouponInfo couponInfo;

    @SerializedName("coupon_status")
    public int couponStatus;

    @SerializedName("from_user_info")
    public Face2FaceInviteUser fromInviteUser;

    @SerializedName("id")
    public String id;

    @SerializedName("sub_type")
    public int subType;

    public Face2FaceInviteUser getFroInviteUser() {
        Face2FaceInviteUser face2FaceInviteUser = this.fromInviteUser;
        if (face2FaceInviteUser == null) {
            return new Face2FaceInviteUser();
        }
        return face2FaceInviteUser;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.subType), this.fromInviteUser);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Face2FaceNotice face2FaceNotice = (Face2FaceNotice) obj;
        if (this.subType == face2FaceNotice.subType && Objects.equal(this.fromInviteUser, face2FaceNotice.fromInviteUser)) {
            return true;
        }
        return false;
    }
}
