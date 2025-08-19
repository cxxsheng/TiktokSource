package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes12.dex */
public final class PaidLivePriceInfoV2 implements Parcelable {
    public static final Parcelable.Creator<PaidLivePriceInfoV2> CREATOR = new C445510HSg(PaidLivePriceInfoV2.class);

    @SerializedName("amount")
    public String amount;

    @SerializedName("currency")
    public String currency;

    @SerializedName("pay_type")
    public List<Integer> payTypeList;

    @SerializedName("pos")
    public Long unitPosition;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.amount);
        parcel.writeString(this.currency);
        if (this.unitPosition == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.unitPosition.longValue());
        }
        parcel.writeList(this.payTypeList);
    }

    public PaidLivePriceInfoV2() {
    }

    public PaidLivePriceInfoV2(Parcel parcel) {
        Long lValueOf;
        this.amount = parcel.readString();
        this.currency = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.unitPosition = lValueOf;
        this.payTypeList = parcel.readArrayList(PaidLivePriceInfoV2.class.getClassLoader());
    }
}
