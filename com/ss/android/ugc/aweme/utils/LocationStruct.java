package com.ss.android.ugc.aweme.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LocationStruct {
    public final String city;
    public final String country;
    public final String district;
    public final String province;

    public final LocationStruct copy(String str, String str2, String str3, String str4) {
        return new LocationStruct(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationStruct)) {
            return false;
        }
        LocationStruct locationStruct = (LocationStruct) obj;
        return Intrinsics.areEqual(this.country, locationStruct.country) && Intrinsics.areEqual(this.province, locationStruct.province) && Intrinsics.areEqual(this.city, locationStruct.city) && Intrinsics.areEqual(this.district, locationStruct.district);
    }

    public int hashCode() {
        String str = this.country;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.province;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.city;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.district;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationStruct(country=");
        sb.append(this.country);
        sb.append(", province=");
        sb.append(this.province);
        sb.append(", city=");
        sb.append(this.city);
        sb.append(", district=");
        sb.append(this.district);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCity() {
        return this.city;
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

    public LocationStruct() {
        this(null, null, null, null);
    }

    public LocationStruct(String str, String str2, String str3, String str4) {
        this.country = str;
        this.province = str2;
        this.city = str3;
        this.district = str4;
    }
}
