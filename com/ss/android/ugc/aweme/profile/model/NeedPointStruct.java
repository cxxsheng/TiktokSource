package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class NeedPointStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<NeedPointStruct> CREATOR = new C445510HSg(NeedPointStruct.class);

    @SerializedName("point_type")
    public int pointType;

    @SerializedName("time_stamp")
    public long timeStamp;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.pointType);
        parcel.writeLong(this.timeStamp);
    }

    public NeedPointStruct() {
    }

    public final int getPointType() {
        return this.pointType;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final void setPointType(int i) {
        this.pointType = i;
    }

    public final void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public NeedPointStruct(Parcel parcel) {
        this.pointType = parcel.readInt();
        this.timeStamp = parcel.readLong();
    }
}
