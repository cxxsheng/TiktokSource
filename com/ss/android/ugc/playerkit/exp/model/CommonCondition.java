package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class CommonCondition {

    @SerializedName("consider_battery_charging")
    public final boolean considerCharging;

    @SerializedName("forbid_first_n_videos")
    public final int forbidFirstNVV;

    @SerializedName("is_separate_ad")
    public final boolean isSeparateAd;

    @SerializedName("max_battery_temperature")
    public final int maxBatteryTemperature;

    @SerializedName("max_battery_temperature_ad")
    public final int maxBatteryTemperatureAd;

    @SerializedName("max_battery_temperature_charging")
    public final int maxBatteryTemperatureCharging;

    @SerializedName("max_battery_temperature_charging_ad")
    public final int maxBatteryTemperatureChargingAd;

    @SerializedName("max_temperature")
    public final int maxTemperatureStatus;

    @SerializedName("min_battery")
    public final double minBattery;

    @SerializedName("min_battery_ad")
    public final double minBatteryAd;

    @SerializedName("min_device_cpu_score")
    public final double minDeviceCpuScore;

    @SerializedName("min_device_gpu_score")
    public final double minDeviceGpuScore;

    @SerializedName("min_device_score")
    public final double minDeviceScore;

    @SerializedName("min_instance_run_time_score")
    public final double minRunTimeScore;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isSeparateAd), Double.valueOf(this.minDeviceScore), Double.valueOf(this.minDeviceGpuScore), Double.valueOf(this.minDeviceCpuScore), Double.valueOf(this.minRunTimeScore), Boolean.valueOf(this.considerCharging), Double.valueOf(this.minBattery), Double.valueOf(this.minBatteryAd), Integer.valueOf(this.maxTemperatureStatus), Integer.valueOf(this.maxBatteryTemperature), Integer.valueOf(this.maxBatteryTemperatureCharging), Integer.valueOf(this.maxBatteryTemperatureAd), Integer.valueOf(this.maxBatteryTemperatureChargingAd), Integer.valueOf(this.forbidFirstNVV)};
    }

    public final CommonCondition copy(boolean z, double d, double d2, double d3, double d4, boolean z2, double d5, double d6, int i, int i2, int i3, int i4, int i5, int i6) {
        return new CommonCondition(z, d, d2, d3, d4, z2, d5, d6, i, i2, i3, i4, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonCondition) {
            return CheckNpe.checkEqual(((CommonCondition) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonCondition:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getConsiderCharging() {
        return this.considerCharging;
    }

    public final int getForbidFirstNVV() {
        return this.forbidFirstNVV;
    }

    public final int getMaxBatteryTemperature() {
        return this.maxBatteryTemperature;
    }

    public final int getMaxBatteryTemperatureAd() {
        return this.maxBatteryTemperatureAd;
    }

    public final int getMaxBatteryTemperatureCharging() {
        return this.maxBatteryTemperatureCharging;
    }

    public final int getMaxBatteryTemperatureChargingAd() {
        return this.maxBatteryTemperatureChargingAd;
    }

    public final int getMaxTemperatureStatus() {
        return this.maxTemperatureStatus;
    }

    public final double getMinBattery() {
        return this.minBattery;
    }

    public final double getMinBatteryAd() {
        return this.minBatteryAd;
    }

    public final double getMinDeviceCpuScore() {
        return this.minDeviceCpuScore;
    }

    public final double getMinDeviceGpuScore() {
        return this.minDeviceGpuScore;
    }

    public final double getMinDeviceScore() {
        return this.minDeviceScore;
    }

    public final double getMinRunTimeScore() {
        return this.minRunTimeScore;
    }

    public final boolean isSeparateAd() {
        return this.isSeparateAd;
    }

    public CommonCondition() {
        this(false, -2.0d, -2.0d, -2.0d, -2.0d, false, 0.2d, 0.2d, 6, 100, 100, 100, 100, 1);
    }

    public CommonCondition(boolean z, double d, double d2, double d3, double d4, boolean z2, double d5, double d6, int i, int i2, int i3, int i4, int i5, int i6) {
        this.isSeparateAd = z;
        this.minDeviceScore = d;
        this.minDeviceGpuScore = d2;
        this.minDeviceCpuScore = d3;
        this.minRunTimeScore = d4;
        this.considerCharging = z2;
        this.minBattery = d5;
        this.minBatteryAd = d6;
        this.maxTemperatureStatus = i;
        this.maxBatteryTemperature = i2;
        this.maxBatteryTemperatureCharging = i3;
        this.maxBatteryTemperatureAd = i4;
        this.maxBatteryTemperatureChargingAd = i5;
        this.forbidFirstNVV = i6;
    }
}
