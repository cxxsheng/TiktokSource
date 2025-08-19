package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes12.dex */
public final class DcmInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<DcmInfo> CREATOR = new C445510HSg(DcmInfo.class);

    @SerializedName("dcm")
    public final String dcm;

    @SerializedName("dcm_extra")
    public final Map<String, Object> dcmExtra;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.dcm);
        parcel.writeMap(this.dcmExtra);
    }

    public DcmInfo() {
    }

    public final String getDcm() {
        return this.dcm;
    }

    public final Map<String, Object> getDcmExtra() {
        return this.dcmExtra;
    }

    public DcmInfo(Parcel parcel) {
        this.dcm = parcel.readString();
        this.dcmExtra = parcel.readHashMap(DcmInfo.class.getClassLoader());
    }
}
