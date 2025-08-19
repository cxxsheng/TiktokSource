package com.bytedance.locallife.model.poi.resp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PoiAddress implements Serializable {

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
