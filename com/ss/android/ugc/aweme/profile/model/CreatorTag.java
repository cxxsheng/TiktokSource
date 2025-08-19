package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public class CreatorTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<CreatorTag> CREATOR = new C445510HSg(CreatorTag.class);

    @SerializedName("tag_type")
    public int tagType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.tagType);
    }

    public CreatorTag() {
    }

    public int getTagType() {
        return this.tagType;
    }

    public void setTagType(int i) {
        this.tagType = i;
    }

    public CreatorTag(Parcel parcel) {
        this.tagType = parcel.readInt();
    }
}
