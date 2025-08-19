package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class FontStyleStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FontStyleStruct> CREATOR = new C445510HSg(FontStyleStruct.class);

    @SerializedName("color")
    public final String color;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.color);
    }

    public FontStyleStruct() {
    }

    public final String getColor() {
        return this.color;
    }

    public FontStyleStruct(Parcel parcel) {
        this.color = parcel.readString();
    }
}
