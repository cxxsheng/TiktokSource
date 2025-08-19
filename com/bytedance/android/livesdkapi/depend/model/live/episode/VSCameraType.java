package com.bytedance.android.livesdkapi.depend.model.live.episode;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class VSCameraType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VSCameraType[] $VALUES;
    public static final VSCameraType CAMERA_TYPE_EXPLICATION;
    public static final VSCameraType CAMERA_TYPE_MATCH;
    public static final VSCameraType CAMERA_TYPE_UNKNOWN;
    public final int value;

    public static EnumEntries<VSCameraType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static VSCameraType[] values() {
        return (VSCameraType[]) $VALUES.clone();
    }

    static {
        VSCameraType vSCameraType = new VSCameraType("CAMERA_TYPE_UNKNOWN", 0, 0);
        CAMERA_TYPE_UNKNOWN = vSCameraType;
        VSCameraType vSCameraType2 = new VSCameraType("CAMERA_TYPE_EXPLICATION", 1, 1);
        CAMERA_TYPE_EXPLICATION = vSCameraType2;
        VSCameraType vSCameraType3 = new VSCameraType("CAMERA_TYPE_MATCH", 2, 2);
        CAMERA_TYPE_MATCH = vSCameraType3;
        VSCameraType[] vSCameraTypeArr = {vSCameraType, vSCameraType2, vSCameraType3};
        $VALUES = vSCameraTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vSCameraTypeArr);
    }

    public static VSCameraType valueOf(String str) {
        return (VSCameraType) Enum.valueOf(VSCameraType.class, str);
    }

    public VSCameraType(String str, int i, int i2) {
        this.value = i2;
    }
}
