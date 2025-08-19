package com.bytedance.android.xr.xrsdk_api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CameraOffStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraOffStatus[] $VALUES;
    public static final CameraOffStatus OFF;
    public static final CameraOffStatus ON;
    public final int value;

    public static EnumEntries<CameraOffStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CameraOffStatus[] values() {
        return (CameraOffStatus[]) $VALUES.clone();
    }

    static {
        CameraOffStatus cameraOffStatus = new CameraOffStatus("OFF", 0, 0);
        OFF = cameraOffStatus;
        CameraOffStatus cameraOffStatus2 = new CameraOffStatus("ON", 1, 1);
        ON = cameraOffStatus2;
        CameraOffStatus[] cameraOffStatusArr = {cameraOffStatus, cameraOffStatus2};
        $VALUES = cameraOffStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraOffStatusArr);
    }

    public static CameraOffStatus valueOf(String str) {
        return (CameraOffStatus) Enum.valueOf(CameraOffStatus.class, str);
    }

    public CameraOffStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
