package com.ss.android.ugc.aweme.im.face2face.group.api;

import com.google.common.base.Objects;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.F2fCouponInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Face2FaceNotice implements Serializable {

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

    public final AdStruct getAdStruct() {
        return this.adStruct;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final F2fCouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public final int getCouponStatus() {
        return this.couponStatus;
    }

    public final Face2FaceInviteUser getFromInviteUser() {
        return this.fromInviteUser;
    }

    public final String getId() {
        return this.id;
    }

    public final int getSubType() {
        return this.subType;
    }

    public final Face2FaceInviteUser getFroInviteUser() {
        Face2FaceInviteUser face2FaceInviteUser = this.fromInviteUser;
        if (face2FaceInviteUser == null) {
            return new Face2FaceInviteUser();
        }
        Intrinsics.checkNotNull(face2FaceInviteUser);
        return face2FaceInviteUser;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.subType), this.fromInviteUser);
    }

    public final void setAdStruct(AdStruct adStruct) {
        this.adStruct = adStruct;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setCouponInfo(F2fCouponInfo f2fCouponInfo) {
        this.couponInfo = f2fCouponInfo;
    }

    public final void setCouponStatus(int i) {
        this.couponStatus = i;
    }

    public final void setFromInviteUser(Face2FaceInviteUser face2FaceInviteUser) {
        this.fromInviteUser = face2FaceInviteUser;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setSubType(int i) {
        this.subType = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(Face2FaceNotice.class, obj.getClass())) {
            return false;
        }
        Face2FaceNotice face2FaceNotice = (Face2FaceNotice) obj;
        if (this.subType == face2FaceNotice.subType && Objects.equal(this.fromInviteUser, face2FaceNotice.fromInviteUser)) {
            return true;
        }
        return false;
    }
}
