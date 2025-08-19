package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes17.dex */
public class GeneralPermission implements Serializable, Parcelable {

    @SerializedName("fans_page_toast")
    public int fansPageToast;

    @SerializedName("following_follower_list_toast")
    public int followingFollowerListToast;

    @SerializedName("is_hit_active_fans_grayed")
    public boolean isHitActiveFansGrayed;

    @SerializedName("follow_toast")
    public int mFollowToast;

    @SerializedName("follow_toast_type")
    public int mFollowToastType;

    @SerializedName("original_list")
    public int mOriginalList;

    @SerializedName("profile_toast")
    public String mProfileToast;

    @SerializedName("share_profile_toast")
    public String mShareProfileToast;

    @SerializedName("share_toast")
    public int mShareToast;

    @SerializedName("shop_toast")
    public int mShopToast;
    public static final Parcelable.Creator<GeneralPermission> CREATOR = new C445510HSg(GeneralPermission.class);
    public static final ProtoAdapter<GeneralPermission> ADAPTER = new ProtobufPermissionStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mFollowToast);
        parcel.writeInt(this.mOriginalList);
        parcel.writeInt(this.mShopToast);
        parcel.writeInt(this.mShareToast);
        parcel.writeInt(this.mFollowToastType);
        parcel.writeString(this.mProfileToast);
        parcel.writeString(this.mShareProfileToast);
        parcel.writeInt(this.followingFollowerListToast);
        parcel.writeByte(this.isHitActiveFansGrayed ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.fansPageToast);
    }

    public GeneralPermission() {
    }

    public int getFansPageToast() {
        return this.fansPageToast;
    }

    public int getFollowToast() {
        return this.mFollowToast;
    }

    public int getFollowToastType() {
        return this.mFollowToastType;
    }

    public int getFollowingFollowerListToast() {
        return this.followingFollowerListToast;
    }

    public boolean getIsHitActiveFansGrayed() {
        return this.isHitActiveFansGrayed;
    }

    public int getOriginalList() {
        return this.mOriginalList;
    }

    public String getProfileToast() {
        return this.mProfileToast;
    }

    public String getShareProfileToast() {
        return this.mShareProfileToast;
    }

    public int getShareToast() {
        return this.mShareToast;
    }

    public int getShopToast() {
        return this.mShopToast;
    }

    public void setFansPageToast(int i) {
        this.fansPageToast = i;
    }

    public void setIsHitActiveFansGrayed(boolean z) {
        this.isHitActiveFansGrayed = z;
    }

    public GeneralPermission(Parcel parcel) {
        boolean z;
        this.mFollowToast = parcel.readInt();
        this.mOriginalList = parcel.readInt();
        this.mShopToast = parcel.readInt();
        this.mShareToast = parcel.readInt();
        this.mFollowToastType = parcel.readInt();
        this.mProfileToast = parcel.readString();
        this.mShareProfileToast = parcel.readString();
        this.followingFollowerListToast = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isHitActiveFansGrayed = z;
        this.fansPageToast = parcel.readInt();
    }
}
