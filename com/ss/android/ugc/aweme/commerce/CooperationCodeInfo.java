package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class CooperationCodeInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<CooperationCodeInfo> CREATOR = new C445510HSg(CooperationCodeInfo.class);

    @SerializedName("cooperation_code_schema")
    public final String cooperationCodeSchema;

    @SerializedName("show_cooperation_code")
    public final boolean showCooperationCode;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.showCooperationCode ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cooperationCodeSchema);
    }

    public CooperationCodeInfo() {
    }

    public final String getCooperationCodeSchema() {
        return this.cooperationCodeSchema;
    }

    public final boolean getShowCooperationCode() {
        return this.showCooperationCode;
    }

    public CooperationCodeInfo(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showCooperationCode = z;
        this.cooperationCodeSchema = parcel.readString();
    }
}
