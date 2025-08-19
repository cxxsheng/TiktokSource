package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class RoomSpecificSceneTypeInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<RoomSpecificSceneTypeInfo> CREATOR = new C445510HSg(RoomSpecificSceneTypeInfo.class);

    @SerializedName("is_life")
    public boolean isLife;

    @SerializedName("is_union_live_room")
    public boolean isUnionLiveRoom;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isUnionLiveRoom ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLife ? (byte) 1 : (byte) 0);
    }

    public RoomSpecificSceneTypeInfo() {
    }

    public final boolean isLife() {
        return this.isLife;
    }

    public final boolean isUnionLiveRoom() {
        return this.isUnionLiveRoom;
    }

    public final void setLife(boolean z) {
        this.isLife = z;
    }

    public final void setUnionLiveRoom(boolean z) {
        this.isUnionLiveRoom = z;
    }

    public RoomSpecificSceneTypeInfo(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isUnionLiveRoom = z;
        this.isLife = parcel.readByte() != 0;
    }
}
