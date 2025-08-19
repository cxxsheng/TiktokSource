package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2198051Atc;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.BitRateInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BitRateInfo implements Parcelable {
    public static final C2198051Atc CREATOR = new Parcelable.Creator<BitRateInfo>() { // from class: X.1Atc
        @Override // android.os.Parcelable.Creator
        public final BitRateInfo[] newArray(int i) {
            return new BitRateInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BitRateInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BitRateInfo(parcel);
        }
    };

    @SerializedName("br")
    public Integer br;

    @SerializedName("quality")
    public String quality;

    @SerializedName("size")
    public Integer size;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BitRateInfo() {
    }

    public final Integer getBr() {
        return this.br;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final void setBr(Integer num) {
        this.br = num;
    }

    public final void setQuality(String str) {
        this.quality = str;
    }

    public final void setSize(Integer num) {
        this.size = num;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BitRateInfo(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.br = Integer.valueOf(parcel.readInt());
        this.size = Integer.valueOf(parcel.readInt());
        this.quality = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Integer num = this.br;
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        parcel.writeInt(iIntValue);
        Integer num2 = this.size;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        parcel.writeInt(iIntValue2);
        parcel.writeString(this.quality);
    }
}
