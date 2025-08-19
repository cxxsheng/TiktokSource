package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PersonalCenterStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PersonalCenterStruct> CREATOR = new C445510HSg(PersonalCenterStruct.class);

    @SerializedName("diamond_card")
    public final Card diamondCard;

    @SerializedName("digital_area")
    public final List<DigitalArea> digitalArea;

    @SerializedName("left_capsule_title")
    public final String leftCapsuleTitle;

    @SerializedName("right_capsule_title")
    public final String rightCapsuleTitle;

    public final PersonalCenterStruct copy(String str, String str2, List<DigitalArea> list, Card card) {
        return new PersonalCenterStruct(str, str2, list, card);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonalCenterStruct)) {
            return false;
        }
        PersonalCenterStruct personalCenterStruct = (PersonalCenterStruct) obj;
        return Intrinsics.areEqual(this.leftCapsuleTitle, personalCenterStruct.leftCapsuleTitle) && Intrinsics.areEqual(this.rightCapsuleTitle, personalCenterStruct.rightCapsuleTitle) && Intrinsics.areEqual(this.digitalArea, personalCenterStruct.digitalArea) && Intrinsics.areEqual(this.diamondCard, personalCenterStruct.diamondCard);
    }

    public int hashCode() {
        String str = this.leftCapsuleTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rightCapsuleTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<DigitalArea> list = this.digitalArea;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Card card = this.diamondCard;
        return iHashCode3 + (card != null ? card.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PersonalCenterStruct(leftCapsuleTitle=");
        sb.append(this.leftCapsuleTitle);
        sb.append(", rightCapsuleTitle=");
        sb.append(this.rightCapsuleTitle);
        sb.append(", digitalArea=");
        sb.append(this.digitalArea);
        sb.append(", diamondCard=");
        sb.append(this.diamondCard);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.leftCapsuleTitle);
        parcel.writeString(this.rightCapsuleTitle);
        parcel.writeTypedList(this.digitalArea);
        parcel.writeParcelable(this.diamondCard, i);
    }

    public final Card getDiamondCard() {
        return this.diamondCard;
    }

    public final List<DigitalArea> getDigitalArea() {
        return this.digitalArea;
    }

    public final String getLeftCapsuleTitle() {
        return this.leftCapsuleTitle;
    }

    public final String getRightCapsuleTitle() {
        return this.rightCapsuleTitle;
    }

    public PersonalCenterStruct() {
        this(null, null, null, null);
    }

    public PersonalCenterStruct(Parcel parcel) {
        this(null, null, null, null);
        this.leftCapsuleTitle = parcel.readString();
        this.rightCapsuleTitle = parcel.readString();
        this.digitalArea = parcel.createTypedArrayList(DigitalArea.CREATOR);
        this.diamondCard = (Card) parcel.readParcelable(Card.class.getClassLoader());
    }

    public PersonalCenterStruct(String str, String str2, List<DigitalArea> list, Card card) {
        this.leftCapsuleTitle = str;
        this.rightCapsuleTitle = str2;
        this.digitalArea = list;
        this.diamondCard = card;
    }
}
