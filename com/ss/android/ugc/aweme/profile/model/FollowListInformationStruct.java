package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class FollowListInformationStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FollowListInformationStruct> CREATOR = new C445510HSg(FollowListInformationStruct.class);

    @SerializedName("user_info_follow_label_list")
    public final List<UserInfoFollowLabel> followLabelList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.followLabelList);
    }

    public FollowListInformationStruct() {
    }

    public final List<UserInfoFollowLabel> getFollowLabelList() {
        return this.followLabelList;
    }

    public FollowListInformationStruct(Parcel parcel) {
        this.followLabelList = parcel.createTypedArrayList(UserInfoFollowLabel.CREATOR);
    }
}
