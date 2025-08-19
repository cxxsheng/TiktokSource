package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class TVStationRoomStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<TVStationRoomStruct> CREATOR = new C445510HSg(TVStationRoomStruct.class);

    @SerializedName("is_idle")
    public boolean isIdle;

    @SerializedName("state_desc")
    public String statesDesc;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isIdle ? (byte) 1 : (byte) 0);
        parcel.writeString(this.statesDesc);
    }

    public TVStationRoomStruct() {
    }

    public TVStationRoomStruct(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isIdle = z;
        this.statesDesc = parcel.readString();
    }
}
