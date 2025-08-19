package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class EffectArtistDetail implements Serializable, Parcelable {

    @SerializedName("total")
    public int total;
    public static final Parcelable.Creator<EffectArtistDetail> CREATOR = new C445510HSg(EffectArtistDetail.class);
    public static final ProtoAdapter<EffectArtistDetail> ADAPTER = new ProtobufEffectArtistStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.total);
    }

    public EffectArtistDetail() {
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public EffectArtistDetail(Parcel parcel) {
        this.total = parcel.readInt();
    }
}
