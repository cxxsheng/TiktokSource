package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class ChallengeCoverRoomData implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChallengeCoverRoomData> CREATOR = new C445510HSg(ChallengeCoverRoomData.class);

    @SerializedName("packed_room_data")
    public String packedRoomData;

    @SerializedName("room_id")
    public String roomId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.roomId);
        parcel.writeString(this.packedRoomData);
    }

    public ChallengeCoverRoomData() {
    }

    public final String getPackedRoomData() {
        return this.packedRoomData;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final boolean isValid() {
        boolean z;
        String str = this.roomId;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final void setPackedRoomData(String str) {
        this.packedRoomData = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public ChallengeCoverRoomData(Parcel parcel) {
        this.roomId = parcel.readString();
        this.packedRoomData = parcel.readString();
    }
}
