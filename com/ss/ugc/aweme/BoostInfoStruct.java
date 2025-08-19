package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class BoostInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<BoostInfoStruct> CREATOR = new C445510HSg(BoostInfoStruct.class);
    public static final long serialVersionUID = 0;

    @SerializedName("boost_count")
    public int boostCount;

    @SerializedName("finish_time")
    public long finishTime;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("result")
    public String result;

    @SerializedName("schema")
    public String schema;

    @SerializedName("status")
    public int status;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.status);
        parcel.writeInt(this.boostCount);
        parcel.writeLong(this.finishTime);
        parcel.writeString(this.result);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.schema);
    }

    public BoostInfoStruct() {
        this.result = "";
        this.schema = "";
    }

    public BoostInfoStruct(Parcel parcel) {
        this.result = "";
        this.schema = "";
        this.status = parcel.readInt();
        this.boostCount = parcel.readInt();
        this.finishTime = parcel.readLong();
        this.result = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.schema = parcel.readString();
    }
}
