package com.ss.android.ugc.aweme.homepage.antiburn.ab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DeviceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeviceType[] $VALUES;
    public static final DeviceType ALL_DEVICE;
    public static final DeviceType ONLY_MODIFIED_DEVICE;
    public final int value;

    public static EnumEntries<DeviceType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DeviceType[] values() {
        return (DeviceType[]) $VALUES.clone();
    }

    static {
        DeviceType deviceType = new DeviceType("ALL_DEVICE", 0, 0);
        ALL_DEVICE = deviceType;
        DeviceType deviceType2 = new DeviceType("ONLY_MODIFIED_DEVICE", 1, 1);
        ONLY_MODIFIED_DEVICE = deviceType2;
        DeviceType[] deviceTypeArr = {deviceType, deviceType2};
        $VALUES = deviceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceTypeArr);
    }

    public static DeviceType valueOf(String str) {
        return (DeviceType) Enum.valueOf(DeviceType.class, str);
    }

    public DeviceType(String str, int i, int i2) {
        this.value = i2;
    }
}
