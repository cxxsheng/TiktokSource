package com.ss.android.ugc.aweme.im.service.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public class IBusinessData implements Parcelable {
    public static final Parcelable.Creator<IBusinessData> CREATOR = new C445510HSg(IBusinessData.class);

    @SerializedName("config_name")
    public String configName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.configName);
    }

    public final String getConfigName() {
        return this.configName;
    }

    public IBusinessData() {
        this.configName = "";
    }

    public final void setConfigName(String str) {
        this.configName = str;
    }

    public IBusinessData(Parcel parcel) {
        this.configName = "";
        this.configName = parcel.readString();
    }
}
