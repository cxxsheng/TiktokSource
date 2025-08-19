package com.huawei.hms.kit.awareness.capture;

import android.location.Address;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.Objects;

/* loaded from: classes41.dex */
public class WeatherPosition implements Parcelable {
    public static final Parcelable.Creator<WeatherPosition> CREATOR = new Parcelable.Creator<WeatherPosition>() { // from class: com.huawei.hms.kit.awareness.capture.WeatherPosition.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WeatherPosition createFromParcel(Parcel parcel) {
            return new WeatherPosition(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WeatherPosition[] newArray(int i) {
            return new WeatherPosition[i];
        }
    };
    public String mCity;
    public String mCountry;
    public String mCounty;
    public String mDistrict;
    public String mLocale;
    public String mProvince;

    public WeatherPosition() {
    }

    public WeatherPosition(Parcel parcel) {
        this.mCountry = parcel.readString();
        this.mProvince = parcel.readString();
        this.mCity = parcel.readString();
        this.mDistrict = parcel.readString();
        this.mCounty = parcel.readString();
        this.mLocale = parcel.readString();
    }

    public static WeatherPosition build(Address address) {
        WeatherPosition weatherPosition = new WeatherPosition();
        weatherPosition.setCounty(m706x131217bb(address));
        weatherPosition.setProvince(address.getAdminArea());
        weatherPosition.setCity(address.getLocality());
        weatherPosition.setLocale(address.getLocale().toString());
        return weatherPosition;
    }

    /* renamed from: com_huawei_hms_kit_awareness_capture_WeatherPosition_-604334679_android_location_Address_getCountryName, reason: not valid java name */
    public static String m706x131217bb(Address address) {
        if (HeliosOptimize.shouldSkip(100044, address)) {
            return address.getCountryName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100044, address, objArr)) {
            return address.getCountryName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-604334679);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100044, "android/location/Address", "getCountryName", address, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : address.getCountryName();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeatherPosition)) {
            return false;
        }
        WeatherPosition weatherPosition = (WeatherPosition) obj;
        return Objects.equals(this.mCountry, weatherPosition.mCountry) && Objects.equals(this.mProvince, weatherPosition.mProvince) && Objects.equals(this.mCity, weatherPosition.mCity) && Objects.equals(this.mDistrict, weatherPosition.mDistrict) && Objects.equals(this.mCounty, weatherPosition.mCounty) && Objects.equals(this.mLocale, weatherPosition.mLocale);
    }

    public String getCity() {
        return this.mCity;
    }

    public String getCountry() {
        return this.mCountry;
    }

    public String getCounty() {
        return this.mCounty;
    }

    public String getDistrict() {
        return this.mDistrict;
    }

    public String getLocale() {
        return this.mLocale;
    }

    public String getProvince() {
        return this.mProvince;
    }

    public int hashCode() {
        return Objects.hash(this.mCountry, this.mProvince, this.mCity, this.mDistrict, this.mCounty, this.mLocale);
    }

    public void setCity(String str) {
        this.mCity = str;
    }

    public void setCountry(String str) {
        this.mCountry = str;
    }

    public void setCounty(String str) {
        this.mCounty = str;
    }

    public void setDistrict(String str) {
        this.mDistrict = str;
    }

    public void setLocale(String str) {
        this.mLocale = str;
    }

    public void setProvince(String str) {
        this.mProvince = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mCountry);
        parcel.writeString(this.mProvince);
        parcel.writeString(this.mCity);
        parcel.writeString(this.mDistrict);
        parcel.writeString(this.mCounty);
        parcel.writeString(this.mLocale);
    }
}
