package com.bytedance.bdp.appbase.service.protocol.device;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RegularDeviceInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Lazy LJI;

    public final String getBrand() {
        return this.LIZLLL;
    }

    public final String getManufacturer() {
        return this.LIZJ;
    }

    public final String getModel() {
        return this.LJ;
    }

    public final String getOsName() {
        return this.LIZ;
    }

    public final String getOsVersion() {
        return this.LIZIZ;
    }

    public final String getTimezoneOffset() {
        return this.LJFF;
    }

    public final String getOfficialSystem() {
        return (String) this.LJI.getValue();
    }

    public RegularDeviceInfo(String osName, String osVersion, String manufacturer, String brand, String model, String str) {
        Intrinsics.checkNotNullParameter(osName, "osName");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = osName;
        this.LIZIZ = osVersion;
        this.LIZJ = manufacturer;
        this.LIZLLL = brand;
        this.LJ = model;
        this.LJFF = str;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 253));
    }
}
