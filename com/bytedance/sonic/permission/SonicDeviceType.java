package com.bytedance.sonic.permission;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class SonicDeviceType {
    public static final /* synthetic */ SonicDeviceType[] $VALUES;
    public static final SonicDeviceType CAMERA;

    static {
        SonicDeviceType sonicDeviceType = new SonicDeviceType();
        CAMERA = sonicDeviceType;
        $VALUES = new SonicDeviceType[]{sonicDeviceType};
    }

    public static SonicDeviceType valueOf(String str) {
        return (SonicDeviceType) Enum.valueOf(SonicDeviceType.class, str);
    }

    public static SonicDeviceType[] values() {
        return (SonicDeviceType[]) $VALUES.clone();
    }
}
