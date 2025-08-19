package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PoiFeedDouInnerCardConf implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiFeedDouInnerCardConf> CREATOR = new C445510HSg(PoiFeedDouInnerCardConf.class);

    @SerializedName("ban_days")
    public final Integer banDays;

    @SerializedName("can_close")
    public final Boolean canCloseCard;

    @SerializedName("days")
    public final Integer days;

    @SerializedName("open_time_ms")
    public final Integer openTimeMS;

    @SerializedName("poi_card_schema")
    public final String poiCardSchema;

    @SerializedName("threshold")
    public final Integer thresHold;

    public final PoiFeedDouInnerCardConf copy(Boolean bool, String str, Integer num, Integer num2, Integer num3, Integer num4) {
        return new PoiFeedDouInnerCardConf(bool, str, num, num2, num3, num4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFeedDouInnerCardConf)) {
            return false;
        }
        PoiFeedDouInnerCardConf poiFeedDouInnerCardConf = (PoiFeedDouInnerCardConf) obj;
        return Intrinsics.areEqual(this.canCloseCard, poiFeedDouInnerCardConf.canCloseCard) && Intrinsics.areEqual(this.poiCardSchema, poiFeedDouInnerCardConf.poiCardSchema) && Intrinsics.areEqual(this.openTimeMS, poiFeedDouInnerCardConf.openTimeMS) && Intrinsics.areEqual(this.days, poiFeedDouInnerCardConf.days) && Intrinsics.areEqual(this.thresHold, poiFeedDouInnerCardConf.thresHold) && Intrinsics.areEqual(this.banDays, poiFeedDouInnerCardConf.banDays);
    }

    public int hashCode() {
        Boolean bool = this.canCloseCard;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.poiCardSchema;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.openTimeMS;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.days;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.thresHold;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.banDays;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFeedDouInnerCardConf(canCloseCard=");
        sb.append(this.canCloseCard);
        sb.append(", poiCardSchema=");
        sb.append(this.poiCardSchema);
        sb.append(", openTimeMS=");
        sb.append(this.openTimeMS);
        sb.append(", days=");
        sb.append(this.days);
        sb.append(", thresHold=");
        sb.append(this.thresHold);
        sb.append(", banDays=");
        sb.append(this.banDays);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.canCloseCard == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.canCloseCard.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.poiCardSchema);
        if (this.openTimeMS == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.openTimeMS.intValue());
        }
        if (this.days == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.days.intValue());
        }
        if (this.thresHold == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.thresHold.intValue());
        }
        if (this.banDays == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.banDays.intValue());
        }
    }

    public final Integer getBanDays() {
        return this.banDays;
    }

    public final Boolean getCanCloseCard() {
        return this.canCloseCard;
    }

    public final Integer getDays() {
        return this.days;
    }

    public final Integer getOpenTimeMS() {
        return this.openTimeMS;
    }

    public final String getPoiCardSchema() {
        return this.poiCardSchema;
    }

    public final Integer getThresHold() {
        return this.thresHold;
    }

    public PoiFeedDouInnerCardConf() {
        this(null, null, null, null, null, null);
    }

    public PoiFeedDouInnerCardConf(Parcel parcel) {
        boolean z;
        this(null, null, null, null, null, null);
        if (parcel.readByte() == 0) {
            this.canCloseCard = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.canCloseCard = Boolean.valueOf(z);
        }
        this.poiCardSchema = parcel.readString();
        if (parcel.readByte() == 0) {
            this.openTimeMS = null;
        } else {
            this.openTimeMS = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.days = null;
        } else {
            this.days = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.thresHold = null;
        } else {
            this.thresHold = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.banDays = null;
        } else {
            this.banDays = Integer.valueOf(parcel.readInt());
        }
    }

    public PoiFeedDouInnerCardConf(Boolean bool, String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this.canCloseCard = bool;
        this.poiCardSchema = str;
        this.openTimeMS = num;
        this.days = num2;
        this.thresHold = num3;
        this.banDays = num4;
    }
}
