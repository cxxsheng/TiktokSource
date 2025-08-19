package com.ss.android.ugc.aweme.location.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class AVPoiInfo {
    public final String adCode;
    public final String city;
    public final String cityCode;
    public final String country;
    public final String district;
    public final String province;

    public final AVPoiInfo copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new AVPoiInfo(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVPoiInfo)) {
            return false;
        }
        AVPoiInfo aVPoiInfo = (AVPoiInfo) obj;
        return Intrinsics.areEqual(this.country, aVPoiInfo.country) && Intrinsics.areEqual(this.province, aVPoiInfo.province) && Intrinsics.areEqual(this.city, aVPoiInfo.city) && Intrinsics.areEqual(this.cityCode, aVPoiInfo.cityCode) && Intrinsics.areEqual(this.district, aVPoiInfo.district) && Intrinsics.areEqual(this.adCode, aVPoiInfo.adCode);
    }

    public int hashCode() {
        String str = this.country;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.province;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.city;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cityCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.district;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.adCode;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPoiInfo(country=");
        sb.append(this.country);
        sb.append(", province=");
        sb.append(this.province);
        sb.append(", city=");
        sb.append(this.city);
        sb.append(", cityCode=");
        sb.append(this.cityCode);
        sb.append(", district=");
        sb.append(this.district);
        sb.append(", adCode=");
        sb.append(this.adCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAdCode() {
        return this.adCode;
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

    public final String getProvince() {
        return this.province;
    }

    public AVPoiInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.country = str;
        this.province = str2;
        this.city = str3;
        this.cityCode = str4;
        this.district = str5;
        this.adCode = str6;
    }
}
