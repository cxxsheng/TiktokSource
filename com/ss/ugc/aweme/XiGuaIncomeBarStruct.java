package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class XiGuaIncomeBarStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<XiGuaIncomeBarStruct> CREATOR = new C445510HSg(XiGuaIncomeBarStruct.class);
    public static final long serialVersionUID = 0;

    @SerializedName("income")
    public Double income;

    @SerializedName("increment_play")
    public Long incrementPlay;

    @SerializedName("schema")
    public String schema;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.income == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.income.doubleValue());
        }
        parcel.writeString(this.schema);
        if (this.incrementPlay == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.incrementPlay.longValue());
        }
    }

    public XiGuaIncomeBarStruct() {
        this(Double.valueOf(0.0d), "", 0L);
    }

    public XiGuaIncomeBarStruct(Parcel parcel) {
        this(Double.valueOf(0.0d), "", 0L);
        if (parcel.readByte() == 0) {
            this.income = null;
        } else {
            this.income = Double.valueOf(parcel.readDouble());
        }
        this.schema = parcel.readString();
        if (parcel.readByte() == 0) {
            this.incrementPlay = null;
        } else {
            this.incrementPlay = Long.valueOf(parcel.readLong());
        }
    }

    public XiGuaIncomeBarStruct(Double d, String str, Long l) {
        this.income = d;
        this.schema = str;
        this.incrementPlay = l;
    }
}
