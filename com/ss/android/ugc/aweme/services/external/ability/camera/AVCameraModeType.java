package com.ss.android.ugc.aweme.services.external.ability.camera;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AVCameraModeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AVCameraModeType[] $VALUES;
    public static final AVCameraModeType VIDEO_MODE = new AVCameraModeType("VIDEO_MODE", 0);
    public static final AVCameraModeType IMAGE_MODE = new AVCameraModeType("IMAGE_MODE", 1);
    public static final AVCameraModeType AR_MODE = new AVCameraModeType("AR_MODE", 2);

    public static final /* synthetic */ AVCameraModeType[] $values() {
        return new AVCameraModeType[]{VIDEO_MODE, IMAGE_MODE, AR_MODE};
    }

    public static EnumEntries<AVCameraModeType> getEntries() {
        return $ENTRIES;
    }

    public static AVCameraModeType[] values() {
        return (AVCameraModeType[]) $VALUES.clone();
    }

    static {
        AVCameraModeType[] aVCameraModeTypeArr$values = $values();
        $VALUES = aVCameraModeTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(aVCameraModeTypeArr$values);
    }

    public static AVCameraModeType valueOf(String str) {
        return (AVCameraModeType) Enum.valueOf(AVCameraModeType.class, str);
    }

    public AVCameraModeType(String str, int i) {
    }
}
