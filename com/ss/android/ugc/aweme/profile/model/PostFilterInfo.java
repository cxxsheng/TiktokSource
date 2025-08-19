package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes12.dex */
public final class PostFilterInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PostFilterInfo> CREATOR = new C445510HSg(PostFilterInfo.class);

    @SerializedName("options")
    public List<PostFilterStruct> postFilterStructList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.postFilterStructList);
    }

    public PostFilterInfo() {
    }

    public final List<PostFilterStruct> getPostFilterStructList() {
        return this.postFilterStructList;
    }

    public final void setPostFilterStructList(List<PostFilterStruct> list) {
        this.postFilterStructList = list;
    }

    public PostFilterInfo(Parcel parcel) {
        this.postFilterStructList = parcel.createTypedArrayList(PostFilterStruct.CREATOR);
    }
}
