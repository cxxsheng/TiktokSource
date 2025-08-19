package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class FansGroupOperationBannerInfo implements Parcelable {
    public static final Parcelable.Creator<FansGroupOperationBannerInfo> CREATOR = new C445510HSg(FansGroupOperationBannerInfo.class);

    @SerializedName("banner_type")
    public final Integer a;

    @SerializedName("text")
    public final String b;

    @SerializedName("schema")
    public final String c;

    @SerializedName("pic_url")
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.intValue());
        }
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public FansGroupOperationBannerInfo() {
    }

    public final String LIZ() {
        return this.d;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public FansGroupOperationBannerInfo(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.a = numValueOf;
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
    }
}
