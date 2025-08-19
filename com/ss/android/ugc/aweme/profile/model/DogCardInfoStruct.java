package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class DogCardInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<DogCardInfoStruct> CREATOR = new C445510HSg(DogCardInfoStruct.class);

    @SerializedName("dog_card_id")
    public int dogCardId;

    @SerializedName("dog_card_text")
    public String dogCardText;

    @SerializedName("rank")
    public int rank;

    @SerializedName("rank_schema")
    public String rankSchema;

    @SerializedName("rank_type")
    public String rankType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.dogCardText);
        parcel.writeInt(this.rank);
        parcel.writeString(this.rankType);
        parcel.writeString(this.rankSchema);
        parcel.writeInt(this.dogCardId);
    }

    public DogCardInfoStruct() {
    }

    public int getDogCardId() {
        return this.dogCardId;
    }

    public String getDogCardText() {
        return this.dogCardText;
    }

    public int getRank() {
        return this.rank;
    }

    public String getRankSchema() {
        return this.rankSchema;
    }

    public String getRankType() {
        return this.rankType;
    }

    public DogCardInfoStruct(Parcel parcel) {
        this.dogCardText = parcel.readString();
        this.rank = parcel.readInt();
        this.rankType = parcel.readString();
        this.rankSchema = parcel.readString();
        this.dogCardId = parcel.readInt();
    }
}
