package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes14.dex */
public class CoverAndHeadImageInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<CoverAndHeadImageInfo> CREATOR = new C445510HSg(CoverAndHeadImageInfo.class);

    @SerializedName("profile_cover_list")
    public List<ProfileUrlModel> coverList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.coverList);
    }

    public CoverAndHeadImageInfo() {
    }

    public List<ProfileUrlModel> getCoverList() {
        return this.coverList;
    }

    public void setCoverList(List<ProfileUrlModel> list) {
        this.coverList = list;
    }

    public CoverAndHeadImageInfo(Parcel parcel) {
        this.coverList = parcel.createTypedArrayList(ProfileUrlModel.CREATOR);
    }
}
