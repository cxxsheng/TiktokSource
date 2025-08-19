package com.ss.ugc.aweme;

import X.C1918530zuq;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class MixVipInfoStruct implements Serializable, Parcelable {

    @SerializedName("vip_count")
    public Integer vipCount;
    public static final Parcelable.Creator<MixVipInfoStruct> CREATOR = new C445510HSg(MixVipInfoStruct.class);
    public static final C1918530zuq Companion = new Object() { // from class: X.0zuq
    };
    public static final ProtoAdapter<MixVipInfoStruct> ADAPTER = new ProtoAdapter_MixVipStruct();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.vipCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.vipCount.intValue());
        }
    }

    public MixVipInfoStruct() {
    }

    public final Integer getVipCount() {
        return this.vipCount;
    }

    public final void setVipCount(Integer num) {
        this.vipCount = num;
    }

    public MixVipInfoStruct(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.vipCount = numValueOf;
    }
}
