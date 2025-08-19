package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes12.dex */
public final class RecommendGroupInfo implements Parcelable {
    public static final Parcelable.Creator<RecommendGroupInfo> CREATOR = new C445510HSg(RecommendGroupInfo.class);

    @SerializedName("group_icon")
    public String a;

    @SerializedName("recommend_group_ids")
    public List<Long> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeList(this.b);
    }

    public RecommendGroupInfo() {
    }

    public RecommendGroupInfo(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readArrayList(RecommendGroupInfo.class.getClassLoader());
    }
}
