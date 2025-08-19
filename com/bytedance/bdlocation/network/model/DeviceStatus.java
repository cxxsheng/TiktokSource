package com.bytedance.bdlocation.network.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes41.dex */
public class DeviceStatus {

    @SerializedName("bluetooth_permission")
    public int bluetoothPermission;

    @SerializedName("is_bluetooth_open")
    public boolean bluetoothSwitch;

    @SerializedName("device_type")
    public int deviceType;

    @SerializedName("is_strict_restricted_mode")
    public boolean isStrictRestrictedMode;

    @SerializedName("is_wifi_cache")
    public String isWifiCache = "unknown";

    @SerializedName("is_wifi_open")
    public boolean isWifiOpen;

    @SerializedName("system_language")
    public String language;

    @SerializedName("locale")
    public String locale;

    @SerializedName("location_mode")
    public int locationMode;

    @SerializedName("mccmnc")
    public String mccmnc;

    @SerializedName("permission")
    public int permission;

    @SerializedName("system_region")
    public String region;

    @SerializedName("restricted_mode")
    public int restrictedMode;

    public static final class DiffDimension {
    }

    public int diffWith(DeviceStatus deviceStatus) {
        int i;
        if (deviceStatus == null) {
            return -1;
        }
        if (!TextUtils.equals(this.mccmnc, deviceStatus.mccmnc)) {
            i = 8;
        } else {
            i = 0;
        }
        if (!TextUtils.equals(this.region, deviceStatus.region)) {
            i |= 16;
        }
        if (!TextUtils.equals(this.language, deviceStatus.language)) {
            i |= 32;
        }
        if (!TextUtils.equals(this.locale, deviceStatus.locale)) {
            i |= 64;
        }
        if (this.permission != deviceStatus.permission) {
            i |= 1;
        }
        if (this.restrictedMode != deviceStatus.restrictedMode) {
            i |= 128;
        }
        if (this.locationMode != deviceStatus.locationMode) {
            i |= 256;
        }
        if (this.isStrictRestrictedMode != deviceStatus.isStrictRestrictedMode) {
            i |= 512;
        }
        if (this.bluetoothSwitch != deviceStatus.bluetoothSwitch) {
            i |= 2;
        }
        if (this.isWifiOpen != deviceStatus.isWifiOpen) {
            i |= 4;
        }
        if (this.bluetoothPermission != deviceStatus.bluetoothPermission) {
            return i | 1024;
        }
        return i;
    }
}
