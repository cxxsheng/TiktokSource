package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class LifePoiFeedButtonStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifePoiFeedButtonStruct> CREATOR = new C445510HSg(LifePoiFeedButtonStruct.class);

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
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public LifePoiFeedButtonStruct() {
        this(null, null);
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public LifePoiFeedButtonStruct(Parcel parcel) {
        this(null, null);
        this.text = parcel.readString();
        this.schema = parcel.readString();
    }

    public LifePoiFeedButtonStruct(String str, String str2) {
        this.text = str;
        this.schema = str2;
    }
}
