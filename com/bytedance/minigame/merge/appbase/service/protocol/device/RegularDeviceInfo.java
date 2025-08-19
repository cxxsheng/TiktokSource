package com.bytedance.minigame.merge.appbase.service.protocol.device;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RegularDeviceInfo {
    public final String brand;
    public final String manufacturer;
    public final String model;
    public final String osName;
    public final String osVersion;
    public final String timezoneOffset;

    public final String getBrand() {
        return this.brand;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOsName() {
        return this.osName;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getTimezoneOffset() {
        return this.timezoneOffset;
    }

    public RegularDeviceInfo(String osName, String osVersion, String manufacturer, String brand, String model, String str) {
        Intrinsics.checkNotNullParameter(osName, "osName");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(model, "model");
        this.osName = osName;
        this.osVersion = osVersion;
        this.manufacturer = manufacturer;
        this.brand = brand;
        this.model = model;
        this.timezoneOffset = str;
    }
}
