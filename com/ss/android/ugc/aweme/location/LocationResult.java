package com.ss.android.ugc.aweme.location;

import com.bytedance.bdlocation.BDLocation;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LocationResult implements Serializable {
    public transient BDLocation a;
    public float accuracy;
    public String adCode;
    public String address;
    public String city;
    public String cityCode;
    public String country;
    public String district;
    public String districtCode;
    public boolean isFromCache;
    public boolean isGaode;
    public boolean isReachingPoi;
    public double latitude;
    public int locateType;
    public long locationServerTime;
    public String logId;
    public double longitude;
    public String province;
    public String provinceCode;
    public long time;

    public final float getAccuracy() {
        return this.accuracy;
    }

    public final String getAdCode() {
        return this.adCode;
    }

    public final String getAddress() {
        return this.address;
    }

    public final BDLocation getBdLocation() {
        return this.a;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDistrict() {
        return this.district;
    }

    public final String getDistrictCode() {
        return this.districtCode;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final int getLocateType() {
        return this.locateType;
    }

    public final long getLocationServerTime() {
        return this.locationServerTime;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getProvince() {
        return this.province;
    }

    public final String getProvinceCode() {
        return this.provinceCode;
    }

    public final long getTime() {
        return this.time;
    }

    public final boolean isFromCache() {
        return this.isFromCache;
    }

    public final boolean isGaode() {
        return this.isGaode;
    }

    public final boolean isReachingPoi() {
        return this.isReachingPoi;
    }

    public String toString() {
        String json = GsonUtil.toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final boolean isValid() {
        if (this.latitude != 0.0d && this.longitude != 0.0d) {
            return true;
        }
        return false;
    }

    public final void setAccuracy(float f) {
        this.accuracy = f;
    }

    public final void setAdCode(String str) {
        this.adCode = str;
    }

    public final void setAddress(String str) {
        this.address = str;
    }

    public final void setBdLocation(BDLocation bDLocation) {
        this.a = bDLocation;
    }

    public final void setCity(String str) {
        this.city = str;
    }

    public final void setCityCode(String str) {
        this.cityCode = str;
    }

    public final void setCountry(String str) {
        this.country = str;
    }

    public final void setDistrict(String str) {
        this.district = str;
    }

    public final void setDistrictCode(String str) {
        this.districtCode = str;
    }

    public final void setFromCache(boolean z) {
        this.isFromCache = z;
    }

    public final void setGaode(boolean z) {
        this.isGaode = z;
    }

    public final void setLatitude(double d) {
        this.latitude = d;
    }

    public final void setLocateType(int i) {
        this.locateType = i;
    }

    public final void setLocationServerTime(long j) {
        this.locationServerTime = j;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setLongitude(double d) {
        this.longitude = d;
    }

    public final void setProvince(String str) {
        this.province = str;
    }

    public final void setProvinceCode(String str) {
        this.provinceCode = str;
    }

    public final void setReachingPoi(boolean z) {
        this.isReachingPoi = z;
    }

    public final void setTime(long j) {
        this.time = j;
    }
}
