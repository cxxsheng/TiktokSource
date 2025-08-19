package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PoiAddress implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiAddress> CREATOR = new C445510HSg(PoiAddress.class);

    @SerializedName("address")
    public String address;

    @SerializedName("city")
    public String city;

    @SerializedName("city_code")
    public String cityCode;

    @SerializedName("district")
    public String district;

    @SerializedName("province")
    public String province;

    @SerializedName("simple_addr")
    public String simple_addr;

    public PoiAddress(Parcel parcel) {
        this.province = parcel.readString();
        this.city = parcel.readString();
        this.simple_addr = parcel.readString();
        this.district = parcel.readString();
        this.cityCode = parcel.readString();
        this.address = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.province);
        parcel.writeString(this.city);
        parcel.writeString(this.simple_addr);
        parcel.writeString(this.district);
        parcel.writeString(this.cityCode);
        parcel.writeString(this.address);
    }

    public String getAddress() {
        return this.address;
    }

    public String getSimpleAddress() {
        return this.simple_addr;
    }

    public Address toAddress() {
        Address address = new Address();
        address.cityCode = this.cityCode;
        address.city = this.city;
        address.district = this.district;
        address.simpleAddr = this.simple_addr;
        address.province = this.province;
        return address;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setSimpleAddress(String str) {
        this.simple_addr = str;
    }

    public PoiAddress(String str) {
        this.city = str;
    }

    public PoiAddress(String str, String str2) {
        this.city = str;
        this.cityCode = str2;
    }
}
