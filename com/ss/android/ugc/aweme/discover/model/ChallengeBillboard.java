package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public class ChallengeBillboard implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChallengeBillboard> CREATOR = new C445510HSg(ChallengeBillboard.class);

    @SerializedName("rank")
    public int rank;

    @SerializedName("schema")
    public String schema;

    @SerializedName("version")
    public int version;

    public ChallengeBillboard(Parcel parcel) {
        this.rank = parcel.readInt();
        this.version = parcel.readInt();
        this.schema = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rank);
        parcel.writeInt(this.version);
        parcel.writeString(this.schema);
    }

    public int getRank() {
        return this.rank;
    }

    public String getSchema() {
        return this.schema;
    }

    public int getVersion() {
        return this.version;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public ChallengeBillboard(int i, int i2, String str) {
        this.rank = i;
        this.version = i2;
        this.schema = str;
    }
}
