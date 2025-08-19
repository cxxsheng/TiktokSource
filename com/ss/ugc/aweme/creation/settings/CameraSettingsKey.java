package com.ss.ugc.aweme.creation.settings;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CameraSettingsKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraSettingsKey[] $VALUES;
    public static final CameraSettingsKey LivePhotoDefaultOpen;
    public static final CameraSettingsKey PublishDemo;
    public static final CameraSettingsKey RecordCameraPosition;
    public static final CameraSettingsKey RecordFrontCameraMirror;
    public static final CameraSettingsKey RecordMaxDuration;
    public static final CameraSettingsKey RecordMultiCameraZoom;
    public static final CameraSettingsKey RecordNetSetting;
    public static final CameraSettingsKey RecordRatio;
    public static final CameraSettingsKey RecordTakePhotoMode;
    public static final CameraSettingsKey RecordVolumeKeyRecord;
    public static final CameraSettingsKey TextStickerColor;

    public static EnumEntries<CameraSettingsKey> getEntries() {
        return $ENTRIES;
    }

    public static CameraSettingsKey[] values() {
        return (CameraSettingsKey[]) $VALUES.clone();
    }

    static {
        CameraSettingsKey cameraSettingsKey = new CameraSettingsKey("RecordCameraPosition", 0);
        RecordCameraPosition = cameraSettingsKey;
        CameraSettingsKey cameraSettingsKey2 = new CameraSettingsKey("LivePhotoDefaultOpen", 1);
        LivePhotoDefaultOpen = cameraSettingsKey2;
        CameraSettingsKey cameraSettingsKey3 = new CameraSettingsKey("RecordRatio", 2);
        RecordRatio = cameraSettingsKey3;
        CameraSettingsKey cameraSettingsKey4 = new CameraSettingsKey("RecordMaxDuration", 3);
        RecordMaxDuration = cameraSettingsKey4;
        CameraSettingsKey cameraSettingsKey5 = new CameraSettingsKey("RecordTakePhotoMode", 4);
        RecordTakePhotoMode = cameraSettingsKey5;
        CameraSettingsKey cameraSettingsKey6 = new CameraSettingsKey("RecordFrontCameraMirror", 5);
        RecordFrontCameraMirror = cameraSettingsKey6;
        CameraSettingsKey cameraSettingsKey7 = new CameraSettingsKey("RecordNetSetting", 6);
        RecordNetSetting = cameraSettingsKey7;
        CameraSettingsKey cameraSettingsKey8 = new CameraSettingsKey("RecordVolumeKeyRecord", 7);
        RecordVolumeKeyRecord = cameraSettingsKey8;
        CameraSettingsKey cameraSettingsKey9 = new CameraSettingsKey("RecordMultiCameraZoom", 8);
        RecordMultiCameraZoom = cameraSettingsKey9;
        CameraSettingsKey cameraSettingsKey10 = new CameraSettingsKey("TextStickerColor", 9);
        TextStickerColor = cameraSettingsKey10;
        CameraSettingsKey cameraSettingsKey11 = new CameraSettingsKey("PublishDemo", 10);
        PublishDemo = cameraSettingsKey11;
        CameraSettingsKey[] cameraSettingsKeyArr = {cameraSettingsKey, cameraSettingsKey2, cameraSettingsKey3, cameraSettingsKey4, cameraSettingsKey5, cameraSettingsKey6, cameraSettingsKey7, cameraSettingsKey8, cameraSettingsKey9, cameraSettingsKey10, cameraSettingsKey11};
        $VALUES = cameraSettingsKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraSettingsKeyArr);
    }

    public static CameraSettingsKey valueOf(String str) {
        return (CameraSettingsKey) Enum.valueOf(CameraSettingsKey.class, str);
    }

    public CameraSettingsKey(String str, int i) {
    }
}
