package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class RoomStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<RoomStruct> CREATOR = new C445510HSg(RoomStruct.class);

    @SerializedName("height")
    public int height;

    @SerializedName("live_type_audio")
    public boolean liveTypeAudio;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("tv_station_room")
    public TVStationRoomStruct tvStationRoomStruct;

    @SerializedName("user_count")
    public int userCount;

    @SerializedName("width")
    public int width;

    @SerializedName("with_linkmic")
    public boolean withLinkmic;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.userCount);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeLong(this.roomId);
        parcel.writeByte(this.liveTypeAudio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.withLinkmic ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.tvStationRoomStruct, i);
    }

    public RoomStruct() {
    }

    public int getUserCount() {
        return this.userCount;
    }

    public void setUserCount(int i) {
        this.userCount = i;
    }

    public RoomStruct(Parcel parcel) {
        boolean z;
        this.userCount = parcel.readInt();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.roomId = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.liveTypeAudio = z;
        this.withLinkmic = parcel.readByte() != 0;
        this.tvStationRoomStruct = (TVStationRoomStruct) parcel.readParcelable(TVStationRoomStruct.class.getClassLoader());
    }
}
