package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class MixStatusStruct implements Serializable, Parcelable {

    @SerializedName("is_collected")
    public int isCollected;

    @SerializedName("status")
    public int status;

    @SerializedName("viewed_in_mix")
    public int viewedInMix;
    public static final Parcelable.Creator<MixStatusStruct> CREATOR = new C445510HSg(MixStatusStruct.class);
    public static final ProtoAdapter<MixStatusStruct> ADAPTER = new ProtobufMixStatusStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.status);
        parcel.writeInt(this.isCollected);
        parcel.writeInt(this.viewedInMix);
    }

    public MixStatusStruct() {
    }

    public int getStatus() {
        return this.status;
    }

    public int getViewedInMix() {
        return this.viewedInMix;
    }

    public int isCollected() {
        return this.isCollected;
    }

    public void setCollected(int i) {
        this.isCollected = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setViewedInMix(int i) {
        this.viewedInMix = i;
    }

    public MixStatusStruct(Parcel parcel) {
        this.status = parcel.readInt();
        this.isCollected = parcel.readInt();
        this.viewedInMix = parcel.readInt();
    }

    public MixStatusStruct(int i, int i2, int i3) {
        this.status = i;
        this.isCollected = i2;
        this.viewedInMix = i3;
    }
}
