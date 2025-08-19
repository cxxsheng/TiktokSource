package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class CameraState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraState[] $VALUES;
    public static final CameraState DONE;
    public static final CameraState NORMAL;
    public static final CameraState RESET;
    public static final CameraState RETAKE;

    public static EnumEntries<CameraState> getEntries() {
        return $ENTRIES;
    }

    public static CameraState[] values() {
        return (CameraState[]) $VALUES.clone();
    }

    static {
        CameraState cameraState = new CameraState("NORMAL", 0);
        NORMAL = cameraState;
        CameraState cameraState2 = new CameraState("RETAKE", 1);
        RETAKE = cameraState2;
        CameraState cameraState3 = new CameraState("DONE", 2);
        DONE = cameraState3;
        CameraState cameraState4 = new CameraState("RESET", 3);
        RESET = cameraState4;
        CameraState[] cameraStateArr = {cameraState, cameraState2, cameraState3, cameraState4};
        $VALUES = cameraStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraStateArr);
    }

    public static CameraState valueOf(String str) {
        return (CameraState) Enum.valueOf(CameraState.class, str);
    }

    public CameraState(String str, int i) {
    }
}
