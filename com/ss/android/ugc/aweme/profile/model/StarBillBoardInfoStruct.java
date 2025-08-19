package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class StarBillBoardInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<StarBillBoardInfoStruct> CREATOR = new C445510HSg(StarBillBoardInfoStruct.class);

    @SerializedName("rank")
    public int rank;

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
        parcel.writeInt(this.rank);
        parcel.writeString(this.schema);
        parcel.writeString(this.text);
    }

    public StarBillBoardInfoStruct() {
    }

    public int getRank() {
        return this.rank;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getText() {
        return this.text;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public StarBillBoardInfoStruct(Parcel parcel) {
        this.rank = parcel.readInt();
        this.schema = parcel.readString();
        this.text = parcel.readString();
    }
}
