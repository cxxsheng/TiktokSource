package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CameraState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraState[] $VALUES;
    public static final CameraState CLOSE;
    public static final CameraState OPEN;
    public final int state;

    public static EnumEntries<CameraState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static CameraState[] values() {
        return (CameraState[]) $VALUES.clone();
    }

    static {
        CameraState cameraState = new CameraState("OPEN", 0, 0);
        OPEN = cameraState;
        CameraState cameraState2 = new CameraState("CLOSE", 1, 1);
        CLOSE = cameraState2;
        CameraState[] cameraStateArr = {cameraState, cameraState2};
        $VALUES = cameraStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraStateArr);
    }

    public static CameraState valueOf(String str) {
        return (CameraState) Enum.valueOf(CameraState.class, str);
    }

    public CameraState(String str, int i, int i2) {
        this.state = i2;
    }
}
