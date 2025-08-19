package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes12.dex */
public final class ProfileLimitInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileLimitInfo> CREATOR = new C445510HSg(ProfileLimitInfo.class);

    @SerializedName("alternative_nick_name_list")
    public final List<String> alternativeNicknameList;

    @SerializedName("avatar_edit_limit_toast")
    public String avatarEditLimitToast;

    @SerializedName("nickname_edit_limit_toast")
    public String nicknameEditLimitToast;

    @SerializedName("profile_edit_limit")
    public Boolean profileEditLimit;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        if (this.profileEditLimit == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.profileEditLimit.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.nicknameEditLimitToast);
        parcel.writeString(this.avatarEditLimitToast);
        parcel.writeStringList(this.alternativeNicknameList);
    }

    public ProfileLimitInfo() {
    }

    public final List<String> getAlternativeNicknameList() {
        return this.alternativeNicknameList;
    }

    public final String getAvatarEditLimitToast() {
        return this.avatarEditLimitToast;
    }

    public final String getNicknameEditLimitToast() {
        return this.nicknameEditLimitToast;
    }

    public final Boolean getProfileEditLimit() {
        return this.profileEditLimit;
    }

    public final void setAvatarEditLimitToast(String str) {
        this.avatarEditLimitToast = str;
    }

    public final void setNicknameEditLimitToast(String str) {
        this.nicknameEditLimitToast = str;
    }

    public final void setProfileEditLimit(Boolean bool) {
        this.profileEditLimit = bool;
    }

    public ProfileLimitInfo(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.profileEditLimit = boolValueOf;
        this.nicknameEditLimitToast = parcel.readString();
        this.avatarEditLimitToast = parcel.readString();
        this.alternativeNicknameList = parcel.createStringArrayList();
    }
}
