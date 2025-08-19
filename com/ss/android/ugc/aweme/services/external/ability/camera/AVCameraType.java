package com.ss.android.ugc.aweme.services.external.ability.camera;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AVCameraType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AVCameraType[] $VALUES;
    public static final AVCameraType NULL = new AVCameraType("NULL", 0);
    public static final AVCameraType TYPE1 = new AVCameraType("TYPE1", 1);
    public static final AVCameraType TYPE2 = new AVCameraType("TYPE2", 2);

    public static final /* synthetic */ AVCameraType[] $values() {
        return new AVCameraType[]{NULL, TYPE1, TYPE2};
    }

    public static EnumEntries<AVCameraType> getEntries() {
        return $ENTRIES;
    }

    public static AVCameraType[] values() {
        return (AVCameraType[]) $VALUES.clone();
    }

    static {
        AVCameraType[] aVCameraTypeArr$values = $values();
        $VALUES = aVCameraTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(aVCameraTypeArr$values);
    }

    public static AVCameraType valueOf(String str) {
        return (AVCameraType) Enum.valueOf(AVCameraType.class, str);
    }

    public AVCameraType(String str, int i) {
    }
}
