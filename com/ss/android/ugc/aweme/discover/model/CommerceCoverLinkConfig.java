package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class CommerceCoverLinkConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommerceCoverLinkConfig> CREATOR = new C445510HSg(CommerceCoverLinkConfig.class);
    public static final Companion Companion = new Companion();

    @SerializedName("cover_link_schema")
    public String coverLinkSchema;

    @SerializedName("cover_link_type")
    public Integer coverLinkType;

    @SerializedName("room_data")
    public ChallengeCoverRoomData roomData;

    @SerializedName("shop_data")
    public ChallengeCoverShopData shopData;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.coverLinkType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.coverLinkType.intValue());
        }
        parcel.writeString(this.coverLinkSchema);
        parcel.writeParcelable(this.roomData, i);
        parcel.writeParcelable(this.shopData, i);
    }

    public CommerceCoverLinkConfig() {
    }

    public final String getCoverLinkSchema() {
        return this.coverLinkSchema;
    }

    public final Integer getCoverLinkType() {
        return this.coverLinkType;
    }

    public final ChallengeCoverRoomData getRoomData() {
        return this.roomData;
    }

    public final ChallengeCoverShopData getShopData() {
        return this.shopData;
    }

    public final boolean isRoomDataValid() {
        ChallengeCoverRoomData challengeCoverRoomData = this.roomData;
        boolean z = false;
        if (challengeCoverRoomData == null) {
            return false;
        }
        String roomId = challengeCoverRoomData.getRoomId();
        if (roomId == null || roomId.length() == 0) {
            z = true;
        }
        return !z;
    }

    public final void setCoverLinkSchema(String str) {
        this.coverLinkSchema = str;
    }

    public final void setCoverLinkType(Integer num) {
        this.coverLinkType = num;
    }

    public final void setRoomData(ChallengeCoverRoomData challengeCoverRoomData) {
        this.roomData = challengeCoverRoomData;
    }

    public final void setShopData(ChallengeCoverShopData challengeCoverShopData) {
        this.shopData = challengeCoverShopData;
    }

    public CommerceCoverLinkConfig(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.coverLinkType = numValueOf;
        this.coverLinkSchema = parcel.readString();
        this.roomData = (ChallengeCoverRoomData) parcel.readParcelable(ChallengeCoverRoomData.class.getClassLoader());
        this.shopData = (ChallengeCoverShopData) parcel.readParcelable(ChallengeCoverShopData.class.getClassLoader());
    }
}
