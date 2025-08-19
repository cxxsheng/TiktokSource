package com.ss.ugc.aweme.creation.camera;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CameraPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraPosition[] $VALUES;
    public static final CameraPosition CAMERA_POSITION_TYPE_BACK;
    public static final CameraPosition CAMERA_POSITION_TYPE_DEFAULT;
    public static final CameraPosition CAMERA_POSITION_TYPE_FRONT;
    public final int value;

    public static EnumEntries<CameraPosition> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CameraPosition[] values() {
        return (CameraPosition[]) $VALUES.clone();
    }

    static {
        CameraPosition cameraPosition = new CameraPosition("CAMERA_POSITION_TYPE_DEFAULT", 0, 0);
        CAMERA_POSITION_TYPE_DEFAULT = cameraPosition;
        CameraPosition cameraPosition2 = new CameraPosition("CAMERA_POSITION_TYPE_BACK", 1, 1);
        CAMERA_POSITION_TYPE_BACK = cameraPosition2;
        CameraPosition cameraPosition3 = new CameraPosition("CAMERA_POSITION_TYPE_FRONT", 2, 2);
        CAMERA_POSITION_TYPE_FRONT = cameraPosition3;
        CameraPosition[] cameraPositionArr = {cameraPosition, cameraPosition2, cameraPosition3};
        $VALUES = cameraPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraPositionArr);
    }

    public static CameraPosition valueOf(String str) {
        return (CameraPosition) Enum.valueOf(CameraPosition.class, str);
    }

    public CameraPosition(String str, int i, int i2) {
        this.value = i2;
    }
}
