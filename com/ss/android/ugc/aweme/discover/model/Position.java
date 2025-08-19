package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class Position implements Serializable, Parcelable {

    @SerializedName("begin")
    public int begin;

    @SerializedName("end")
    public int end;
    public static final Parcelable.Creator<Position> CREATOR = new C445510HSg(Position.class);
    public static final ProtoAdapter<Position> ADAPTER = new ProtobufPositionStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.begin);
        parcel.writeInt(this.end);
    }

    public Position() {
    }

    public int getBegin() {
        return this.begin;
    }

    public int getEnd() {
        return this.end;
    }

    public void setBegin(int i) {
        this.begin = i;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public Position(Parcel parcel) {
        this.begin = parcel.readInt();
        this.end = parcel.readInt();
    }
}
