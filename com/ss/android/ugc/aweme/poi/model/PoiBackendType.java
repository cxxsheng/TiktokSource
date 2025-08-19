package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PoiBackendType implements Serializable, Parcelable {

    @SerializedName("code")
    public String code;

    @SerializedName("desc")
    public String desc;

    @SerializedName("name")
    public String name;
    public static final Parcelable.Creator<PoiBackendType> CREATOR = new C445510HSg(PoiBackendType.class);
    public static final ProtoAdapter<PoiBackendType> ADAPTER = new ProtobufPoiBackendTypeStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.code);
        parcel.writeString(this.name);
        parcel.writeString(this.desc);
    }

    public PoiBackendType() {
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public PoiBackendType(Parcel parcel) {
        this.code = parcel.readString();
        this.name = parcel.readString();
        this.desc = parcel.readString();
    }

    public PoiBackendType(String str, String str2) {
        this.code = str;
        this.name = str2;
    }
}
