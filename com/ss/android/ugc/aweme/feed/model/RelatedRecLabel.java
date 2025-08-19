package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class RelatedRecLabel implements Serializable, Parcelable {
    public static final Parcelable.Creator<RelatedRecLabel> CREATOR = new C445510HSg(RelatedRecLabel.class);

    @SerializedName("relation_type")
    public int relationType;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeInt(this.relationType);
    }

    public RelatedRecLabel() {
    }

    public RelatedRecLabel(Parcel parcel) {
        this.text = parcel.readString();
        this.relationType = parcel.readInt();
    }
}
