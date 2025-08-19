package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CarAdaptationLocation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CarAdaptationLocation[] $VALUES;
    public static final CarAdaptationLocation Logistics;
    public static final CarAdaptationLocation SKU;
    public final String moduleLocation;

    public static EnumEntries<CarAdaptationLocation> getEntries() {
        return $ENTRIES;
    }

    public final String getModuleLocation() {
        return this.moduleLocation;
    }

    public static CarAdaptationLocation[] values() {
        return (CarAdaptationLocation[]) $VALUES.clone();
    }

    static {
        CarAdaptationLocation carAdaptationLocation = new CarAdaptationLocation("Logistics", 0, ProfileManager.VERSION);
        Logistics = carAdaptationLocation;
        CarAdaptationLocation carAdaptationLocation2 = new CarAdaptationLocation("SKU", 1, "2");
        SKU = carAdaptationLocation2;
        CarAdaptationLocation[] carAdaptationLocationArr = {carAdaptationLocation, carAdaptationLocation2};
        $VALUES = carAdaptationLocationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(carAdaptationLocationArr);
    }

    public static CarAdaptationLocation valueOf(String str) {
        return (CarAdaptationLocation) Enum.valueOf(CarAdaptationLocation.class, str);
    }

    public CarAdaptationLocation(String str, int i, String str2) {
        this.moduleLocation = str2;
    }
}
