package com.bytedance.bdlocation;

import android.location.Address;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;

/* loaded from: classes41.dex */
public class BDAddress extends Address {
    public float accuracy;
    public double altitude;
    public float horizontalAccuracy;
    public float speed;
    public float verticalAccuracy;

    /* renamed from: com_bytedance_bdlocation_BDAddress_-1848126040_android_location_Address_getCountryCode, reason: not valid java name */
    public static String m345x509074bf(Address address) {
        if (HeliosOptimize.shouldSkip(100043, address)) {
            return address.getCountryCode();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100043, address, objArr)) {
            return address.getCountryCode();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1848126040);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100043, "android/location/Address", "getCountryCode", address, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : address.getCountryCode();
    }

    /* renamed from: com_bytedance_bdlocation_BDAddress_-1848126040_android_location_Address_getCountryName, reason: not valid java name */
    public static String m346x5095415d(Address address) {
        if (HeliosOptimize.shouldSkip(100044, address)) {
            return address.getCountryName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100044, address, objArr)) {
            return address.getCountryName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1848126040);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100044, "android/location/Address", "getCountryName", address, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : address.getCountryName();
    }

    /* renamed from: com_bytedance_bdlocation_BDAddress_-1848126040_android_location_Address_getLatitude, reason: not valid java name */
    public static double m347x65ae0bd0(Address address) {
        if (HeliosOptimize.shouldSkip(100045, address)) {
            return address.getLatitude();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100045, address, objArr)) {
            return address.getLatitude();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()D");
        extraInfo.setHashTokenValue(-1848126040);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100045, "android/location/Address", "getLatitude", address, objArr, "double", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Double) resultPreInvoke.getReturnValue()).doubleValue() : address.getLatitude();
    }

    /* renamed from: com_bytedance_bdlocation_BDAddress_-1848126040_android_location_Address_getLongitude, reason: not valid java name */
    public static double m348xbcf996cb(Address address) {
        if (HeliosOptimize.shouldSkip(100046, address)) {
            return address.getLongitude();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100046, address, objArr)) {
            return address.getLongitude();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()D");
        extraInfo.setHashTokenValue(-1848126040);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100046, "android/location/Address", "getLongitude", address, objArr, "double", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Double) resultPreInvoke.getReturnValue()).doubleValue() : address.getLongitude();
    }

    public float getAccuracy() {
        return this.accuracy;
    }

    public double getAltitude() {
        return this.altitude;
    }

    public float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public float getSpeed() {
        return this.speed;
    }

    public float getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    @Override // android.location.Address
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDAddress{speed=");
        sb.append(this.speed);
        sb.append(", accuracy=");
        sb.append(this.accuracy);
        sb.append(", altitude=");
        sb.append(this.altitude);
        sb.append(", verticalAccuracy=");
        sb.append(this.verticalAccuracy);
        sb.append(", horizontalAccuracy=");
        sb.append(this.horizontalAccuracy);
        sb.append(", addr= ");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BDAddress(Locale locale) {
        super(locale);
    }

    public void setAccuracy(float f) {
        this.accuracy = f;
    }

    public void setAltitude(double d) {
        this.altitude = d;
    }

    public void setHorizontalAccuracy(float f) {
        this.horizontalAccuracy = f;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setVerticalAccuracy(float f) {
        this.verticalAccuracy = f;
    }

    public BDAddress(Address address) {
        super(address.getLocale());
        setFeatureName(address.getFeatureName());
        for (int i = 0; i <= address.getMaxAddressLineIndex(); i++) {
            setAddressLine(i, address.getAddressLine(i));
        }
        setAdminArea(address.getAdminArea());
        setSubAdminArea(address.getSubAdminArea());
        setLocality(address.getLocality());
        setSubLocality(address.getSubLocality());
        setThoroughfare(address.getThoroughfare());
        setSubThoroughfare(address.getSubThoroughfare());
        setPremises(address.getPremises());
        setPostalCode(address.getPostalCode());
        setCountryCode(m345x509074bf(address));
        setCountryName(m346x5095415d(address));
        setLatitude(m347x65ae0bd0(address));
        setLongitude(m348xbcf996cb(address));
        setUrl(address.getUrl());
        setExtras(address.getExtras());
    }
}
