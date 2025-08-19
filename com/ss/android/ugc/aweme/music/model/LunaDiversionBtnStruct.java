package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class LunaDiversionBtnStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LunaDiversionBtnStruct> CREATOR = new C445510HSg(LunaDiversionBtnStruct.class);
    public static final Companion Companion = new Companion();

    @SerializedName("btn_key")
    public String btnKey;

    @SerializedName("btn_schema")
    public String btnSchema;

    @SerializedName("btn_value")
    public String btnValue;

    @SerializedName("pop_up")
    public PopUpStruct popUp;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.btnKey);
        parcel.writeString(this.btnValue);
        parcel.writeString(this.btnSchema);
        parcel.writeParcelable(this.popUp, i);
    }

    public LunaDiversionBtnStruct() {
    }

    public final String getBtnKey() {
        return this.btnKey;
    }

    public final String getBtnSchema() {
        return this.btnSchema;
    }

    public final String getBtnValue() {
        return this.btnValue;
    }

    public final PopUpStruct getPopUp() {
        return this.popUp;
    }

    public final void setBtnKey(String str) {
        this.btnKey = str;
    }

    public final void setBtnSchema(String str) {
        this.btnSchema = str;
    }

    public final void setBtnValue(String str) {
        this.btnValue = str;
    }

    public final void setPopUp(PopUpStruct popUpStruct) {
        this.popUp = popUpStruct;
    }

    public LunaDiversionBtnStruct(Parcel parcel) {
        this.btnKey = parcel.readString();
        this.btnValue = parcel.readString();
        this.btnSchema = parcel.readString();
        this.popUp = (PopUpStruct) parcel.readParcelable(PopUpStruct.class.getClassLoader());
    }
}
