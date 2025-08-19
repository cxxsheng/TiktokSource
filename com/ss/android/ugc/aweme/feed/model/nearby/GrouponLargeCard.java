package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GrouponLargeCard implements Serializable, Parcelable {
    public static final Parcelable.Creator<GrouponLargeCard> CREATOR = new C445510HSg(GrouponLargeCard.class);

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("room_info")
    public final RoomInfo roomInfo;

    public GrouponLargeCard(Parcel parcel) {
        this.cardType = parcel.readInt();
        this.roomInfo = (RoomInfo) parcel.readParcelable(RoomInfo.class.getClassLoader());
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.cardType), this.roomInfo};
    }

    public final GrouponLargeCard copy(int i, RoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        return new GrouponLargeCard(i, roomInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GrouponLargeCard) {
            return CheckNpe.checkEqual(((GrouponLargeCard) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GrouponLargeCard:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.cardType);
        parcel.writeParcelable(this.roomInfo, i);
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final RoomInfo getRoomInfo() {
        return this.roomInfo;
    }

    public GrouponLargeCard(int i, RoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.cardType = i;
        this.roomInfo = roomInfo;
    }
}
