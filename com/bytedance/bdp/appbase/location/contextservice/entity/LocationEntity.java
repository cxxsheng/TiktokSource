package com.bytedance.bdp.appbase.location.contextservice.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LocationEntity {
    public final double accuracy;
    public final double altitude;
    public final String city;
    public final String district;
    public final String from;
    public final double horizontalAccuracy;
    public final boolean isHighAccuracy;
    public final double latitude;
    public final long locateTime;
    public final double longitude;
    public final String province;
    public final double speed;
    public final double verticalAccuracy;

    public enum FailType {
        LOCATE_FAIL,
        INVALID_LAT_LNG
    }

    public LocationEntity(double d, double d2, double d3, double d4, double d5, double d6, double d7, String province, String city, String district, boolean z, String from, long j) {
        Intrinsics.checkNotNullParameter(province, "province");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(district, "district");
        Intrinsics.checkNotNullParameter(from, "from");
        this.latitude = d;
        this.longitude = d2;
        this.speed = d3;
        this.accuracy = d4;
        this.altitude = d5;
        this.verticalAccuracy = d6;
        this.horizontalAccuracy = d7;
        this.province = province;
        this.city = city;
        this.district = district;
        this.isHighAccuracy = z;
        this.from = from;
        this.locateTime = j;
    }
}
