package com.bytedance.creativex.camerakit.camera.bytebench;

import X.C706760Rh9;
import X.InterfaceC1377400lq3;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class CameraFacingFactor implements InterfaceC1377400lq3 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraFacingFactor[] $VALUES;
    public static final CameraFacingFactor FRONT;
    public static final CameraFacingFactor REAR;
    public static final CameraFacingFactor REAR_WIDE;
    public final String desc;

    public static EnumEntries<CameraFacingFactor> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC1377400lq3
    public String getBtcUniqueId() {
        return "camera_facing";
    }

    public final String getDesc() {
        return this.desc;
    }

    @Override // X.InterfaceC1377400lq3
    public DynamicFactorType getType() {
        return DynamicFactorType.FLOAT;
    }

    public static CameraFacingFactor[] values() {
        return (CameraFacingFactor[]) $VALUES.clone();
    }

    @Override // X.InterfaceC1377400lq3
    public Object getBtcValue() {
        int i = C706760Rh9.LIZ[ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    i2 = 2;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        } else {
            i2 = 0;
        }
        return Integer.valueOf(i2);
    }

    static {
        CameraFacingFactor cameraFacingFactor = new CameraFacingFactor("FRONT", 0, "front");
        FRONT = cameraFacingFactor;
        CameraFacingFactor cameraFacingFactor2 = new CameraFacingFactor("REAR", 1, "rear");
        REAR = cameraFacingFactor2;
        CameraFacingFactor cameraFacingFactor3 = new CameraFacingFactor("REAR_WIDE", 2, "rear_wide");
        REAR_WIDE = cameraFacingFactor3;
        CameraFacingFactor[] cameraFacingFactorArr = {cameraFacingFactor, cameraFacingFactor2, cameraFacingFactor3};
        $VALUES = cameraFacingFactorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraFacingFactorArr);
    }

    public static CameraFacingFactor valueOf(String str) {
        return (CameraFacingFactor) Enum.valueOf(CameraFacingFactor.class, str);
    }

    public CameraFacingFactor(String str, int i, String str2) {
        this.desc = str2;
    }
}
