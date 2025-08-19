package com.ss.android.ugc.aweme.services.external.ability.camera;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AVCameraFacing {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AVCameraFacing[] $VALUES;
    public static final AVCameraFacing BACK = new AVCameraFacing("BACK", 0);
    public static final AVCameraFacing FRONT = new AVCameraFacing("FRONT", 1);
    public static final AVCameraFacing WIDE = new AVCameraFacing("WIDE", 2);

    public static final /* synthetic */ AVCameraFacing[] $values() {
        return new AVCameraFacing[]{BACK, FRONT, WIDE};
    }

    public static EnumEntries<AVCameraFacing> getEntries() {
        return $ENTRIES;
    }

    public static AVCameraFacing[] values() {
        return (AVCameraFacing[]) $VALUES.clone();
    }

    static {
        AVCameraFacing[] aVCameraFacingArr$values = $values();
        $VALUES = aVCameraFacingArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(aVCameraFacingArr$values);
    }

    public static AVCameraFacing valueOf(String str) {
        return (AVCameraFacing) Enum.valueOf(AVCameraFacing.class, str);
    }

    public AVCameraFacing(String str, int i) {
    }
}
