package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class PostFilterStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PostFilterStruct> CREATOR = new C445510HSg(PostFilterStruct.class);

    @SerializedName("filter_name")
    public String filterName;

    @SerializedName("filter_type")
    public int filterType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.filterType);
        parcel.writeString(this.filterName);
    }

    public final String getFilterName() {
        return this.filterName;
    }

    public final int getFilterType() {
        return this.filterType;
    }

    public PostFilterStruct() {
        this.filterName = "";
    }

    public final void setFilterName(String str) {
        this.filterName = str;
    }

    public final void setFilterType(int i) {
        this.filterType = i;
    }

    public PostFilterStruct(Parcel parcel) {
        this.filterName = "";
        this.filterType = parcel.readInt();
        this.filterName = parcel.readString();
    }
}
