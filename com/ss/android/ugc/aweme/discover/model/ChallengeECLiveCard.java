package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class ChallengeECLiveCard implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChallengeECLiveCard> CREATOR = new C445510HSg(ChallengeECLiveCard.class);
    public static final Companion Companion = new Companion();

    @SerializedName("card_cover")
    public String cardCoverUrl;

    @SerializedName("card_type")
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
        parcel.writeString(this.cardCoverUrl);
        parcel.writeParcelable(this.shopData, i);
        parcel.writeParcelable(this.roomData, i);
    }

    public ChallengeECLiveCard() {
    }

    public final String getCardCoverUrl() {
        return this.cardCoverUrl;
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

    public final void setCardCoverUrl(String str) {
        this.cardCoverUrl = str;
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

    public ChallengeECLiveCard(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.coverLinkType = numValueOf;
        this.cardCoverUrl = parcel.readString();
        this.shopData = (ChallengeCoverShopData) parcel.readParcelable(ChallengeCoverShopData.class.getClassLoader());
        this.roomData = (ChallengeCoverRoomData) parcel.readParcelable(ChallengeCoverRoomData.class.getClassLoader());
    }
}
