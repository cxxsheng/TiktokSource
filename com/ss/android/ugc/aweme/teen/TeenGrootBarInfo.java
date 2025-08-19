package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class TeenGrootBarInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenGrootBarInfo> CREATOR = new C445510HSg(TeenGrootBarInfo.class);

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("species_id")
    public final String speciesId;

    @SerializedName("species_name")
    public final String speciesName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.speciesId);
        parcel.writeString(this.description);
        parcel.writeString(this.schema);
        parcel.writeString(this.speciesName);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSpeciesId() {
        return this.speciesId;
    }

    public final String getSpeciesName() {
        return this.speciesName;
    }

    public TeenGrootBarInfo() {
        this("", "", "", "");
    }

    public TeenGrootBarInfo(Parcel parcel) {
        this("", "", "", "");
        this.speciesId = parcel.readString();
        this.description = parcel.readString();
        this.schema = parcel.readString();
        this.speciesName = parcel.readString();
    }

    public TeenGrootBarInfo(String str, String str2, String str3, String str4) {
        this.speciesId = str;
        this.description = str2;
        this.schema = str3;
        this.speciesName = str4;
    }
}
