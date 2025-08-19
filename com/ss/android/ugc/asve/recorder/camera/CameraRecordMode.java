package com.ss.android.ugc.asve.recorder.camera;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class CameraRecordMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraRecordMode[] $VALUES;
    public static final CameraRecordMode DISABLE;
    public static final CameraRecordMode DUET;
    public static final CameraRecordMode LIVE;
    public static final CameraRecordMode LIVE_PHOTO;
    public static final CameraRecordMode NOW;
    public static final CameraRecordMode PHOTO;
    public static final CameraRecordMode QUICK_SHOOT;
    public static final CameraRecordMode SCAN;
    public static final CameraRecordMode SPLIT_SHOOT;

    public static EnumEntries<CameraRecordMode> getEntries() {
        return $ENTRIES;
    }

    public static CameraRecordMode[] values() {
        return (CameraRecordMode[]) $VALUES.clone();
    }

    static {
        CameraRecordMode cameraRecordMode = new CameraRecordMode("QUICK_SHOOT", 0);
        QUICK_SHOOT = cameraRecordMode;
        CameraRecordMode cameraRecordMode2 = new CameraRecordMode("SPLIT_SHOOT", 1);
        SPLIT_SHOOT = cameraRecordMode2;
        CameraRecordMode cameraRecordMode3 = new CameraRecordMode("DUET", 2);
        DUET = cameraRecordMode3;
        CameraRecordMode cameraRecordMode4 = new CameraRecordMode("NOW", 3);
        NOW = cameraRecordMode4;
        CameraRecordMode cameraRecordMode5 = new CameraRecordMode("PHOTO", 4);
        PHOTO = cameraRecordMode5;
        CameraRecordMode cameraRecordMode6 = new CameraRecordMode("SCAN", 5);
        SCAN = cameraRecordMode6;
        CameraRecordMode cameraRecordMode7 = new CameraRecordMode("LIVE", 6);
        LIVE = cameraRecordMode7;
        CameraRecordMode cameraRecordMode8 = new CameraRecordMode("LIVE_PHOTO", 7);
        LIVE_PHOTO = cameraRecordMode8;
        CameraRecordMode cameraRecordMode9 = new CameraRecordMode("DISABLE", 8);
        DISABLE = cameraRecordMode9;
        CameraRecordMode[] cameraRecordModeArr = {cameraRecordMode, cameraRecordMode2, cameraRecordMode3, cameraRecordMode4, cameraRecordMode5, cameraRecordMode6, cameraRecordMode7, cameraRecordMode8, cameraRecordMode9};
        $VALUES = cameraRecordModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraRecordModeArr);
    }

    public static CameraRecordMode valueOf(String str) {
        return (CameraRecordMode) Enum.valueOf(CameraRecordMode.class, str);
    }

    public CameraRecordMode(String str, int i) {
    }
}
