package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class CardTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<CardTag> CREATOR = new C445510HSg(CardTag.class);

    @SerializedName("tag_des")
    public String tagDes;

    @SerializedName("tag_type")
    public String tagType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tagType);
        parcel.writeString(this.tagDes);
    }

    public CardTag() {
    }

    public final String getTagDes() {
        return this.tagDes;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final void setTagDes(String str) {
        this.tagDes = str;
    }

    public final void setTagType(String str) {
        this.tagType = str;
    }

    public CardTag(Parcel parcel) {
        this.tagType = parcel.readString();
        this.tagDes = parcel.readString();
    }
}
