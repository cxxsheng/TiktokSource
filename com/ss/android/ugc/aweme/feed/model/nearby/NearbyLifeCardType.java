package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyLifeCardType implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyLifeCardType[] $VALUES;
    public static final Parcelable.Creator<NearbyLifeCardType> CREATOR = new C445510HSg(NearbyLifeCardType.class);
    public static final NearbyLifeCardType LIFE_CARD_MULTI_POI_DETAIL;
    public static final NearbyLifeCardType LIFE_CARD_POI_DETAIL;
    public static final NearbyLifeCardType LIFE_CARD_POI_RANK;
    public static final NearbyLifeCardType NOTHING;
    public final int type;

    public NearbyLifeCardType(Parcel parcel) {
        this.type = parcel.readInt();
    }

    public static EnumEntries<NearbyLifeCardType> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
    }

    public final int getType() {
        return this.type;
    }

    public static NearbyLifeCardType[] values() {
        return (NearbyLifeCardType[]) $VALUES.clone();
    }

    static {
        NearbyLifeCardType nearbyLifeCardType = new NearbyLifeCardType("NOTHING", 0, 0);
        NOTHING = nearbyLifeCardType;
        NearbyLifeCardType nearbyLifeCardType2 = new NearbyLifeCardType("LIFE_CARD_POI_RANK", 1, 1);
        LIFE_CARD_POI_RANK = nearbyLifeCardType2;
        NearbyLifeCardType nearbyLifeCardType3 = new NearbyLifeCardType("LIFE_CARD_POI_DETAIL", 2, 2);
        LIFE_CARD_POI_DETAIL = nearbyLifeCardType3;
        NearbyLifeCardType nearbyLifeCardType4 = new NearbyLifeCardType("LIFE_CARD_MULTI_POI_DETAIL", 3, 3);
        LIFE_CARD_MULTI_POI_DETAIL = nearbyLifeCardType4;
        NearbyLifeCardType[] nearbyLifeCardTypeArr = {nearbyLifeCardType, nearbyLifeCardType2, nearbyLifeCardType3, nearbyLifeCardType4};
        $VALUES = nearbyLifeCardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyLifeCardTypeArr);
    }

    public static NearbyLifeCardType valueOf(String str) {
        return (NearbyLifeCardType) Enum.valueOf(NearbyLifeCardType.class, str);
    }

    public NearbyLifeCardType(String str, int i, int i2) {
        this.type = i2;
    }
}
