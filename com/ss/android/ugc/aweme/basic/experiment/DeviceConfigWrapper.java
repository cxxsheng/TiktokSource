package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DeviceConfigWrapper {

    @SerializedName("device_name")
    public final String deviceName;

    @SerializedName("manufacturer")
    public final String manufacturer;

    @SerializedName("version")
    public final int version;

    public final DeviceConfigWrapper copy(String str, String str2, int i) {
        return new DeviceConfigWrapper(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceConfigWrapper)) {
            return false;
        }
        DeviceConfigWrapper deviceConfigWrapper = (DeviceConfigWrapper) obj;
        return Intrinsics.areEqual(this.deviceName, deviceConfigWrapper.deviceName) && Intrinsics.areEqual(this.manufacturer, deviceConfigWrapper.manufacturer) && this.version == deviceConfigWrapper.version;
    }

    public int hashCode() {
        String str = this.deviceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.manufacturer;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.version;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceConfigWrapper(deviceName=");
        sb.append(this.deviceName);
        sb.append(", manufacturer=");
        sb.append(this.manufacturer);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final int getVersion() {
        return this.version;
    }

    public DeviceConfigWrapper() {
        this(null, null, 29);
    }

    public DeviceConfigWrapper(String str, String str2, int i) {
        this.deviceName = str;
        this.manufacturer = str2;
        this.version = i;
    }
}
