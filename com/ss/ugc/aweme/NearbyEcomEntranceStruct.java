package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class NearbyEcomEntranceStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyEcomEntranceStruct> CREATOR = new C445510HSg(NearbyEcomEntranceStruct.class);

    @SerializedName("category")
    public int category;

    @SerializedName("schema")
    public String schema;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.category);
        parcel.writeString(this.schema);
        parcel.writeString(this.text);
    }

    public NearbyEcomEntranceStruct() {
    }

    public NearbyEcomEntranceStruct(Parcel parcel) {
        this.category = parcel.readInt();
        this.schema = parcel.readString();
        this.text = parcel.readString();
    }
}
