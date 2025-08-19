package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class FansStruct implements Serializable, Parcelable {

    @SerializedName("fans_level")
    public int fansLevel;

    @SerializedName("fans_name")
    public String fansName;

    @SerializedName("is_fan")
    public boolean isFan;

    @SerializedName("light_up")
    public boolean lightUp;
    public static final Parcelable.Creator<FansStruct> CREATOR = new C445510HSg(FansStruct.class);
    public static final ProtoAdapter<FansStruct> ADAPTER = new ProtobufFansStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.fansName);
        parcel.writeInt(this.fansLevel);
        parcel.writeByte(this.isFan ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.lightUp ? (byte) 1 : (byte) 0);
    }

    public FansStruct() {
    }

    public int getFansLevel() {
        return this.fansLevel;
    }

    public String getFansName() {
        return this.fansName;
    }

    public boolean isFan() {
        return this.isFan;
    }

    public boolean isLightUp() {
        return this.lightUp;
    }

    public void setFan(boolean z) {
        this.isFan = z;
    }

    public void setFansLevel(int i) {
        this.fansLevel = i;
    }

    public void setFansName(String str) {
        this.fansName = str;
    }

    public void setLightUp(boolean z) {
        this.lightUp = z;
    }

    public FansStruct(Parcel parcel) {
        boolean z;
        this.fansName = parcel.readString();
        this.fansLevel = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isFan = z;
        this.lightUp = parcel.readByte() != 0;
    }
}
