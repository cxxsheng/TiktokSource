package com.ss.android.ugc.aweme.services.composer.editor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PreCropType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreCropType[] $VALUES;
    public static final PreCropType NO_CROP = new PreCropType("NO_CROP", 0);
    public static final PreCropType CROP_3TO4 = new PreCropType("CROP_3TO4", 1);
    public static final PreCropType CROP_4TO3 = new PreCropType("CROP_4TO3", 2);
    public static final PreCropType AS_FREE = new PreCropType("AS_FREE", 3);
    public static final PreCropType ORIGIN = new PreCropType("ORIGIN", 4);

    public static final /* synthetic */ PreCropType[] $values() {
        return new PreCropType[]{NO_CROP, CROP_3TO4, CROP_4TO3, AS_FREE, ORIGIN};
    }

    public static EnumEntries<PreCropType> getEntries() {
        return $ENTRIES;
    }

    public static PreCropType[] values() {
        return (PreCropType[]) $VALUES.clone();
    }

    static {
        PreCropType[] preCropTypeArr$values = $values();
        $VALUES = preCropTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(preCropTypeArr$values);
    }

    public static PreCropType valueOf(String str) {
        return (PreCropType) Enum.valueOf(PreCropType.class, str);
    }

    public PreCropType(String str, int i) {
    }
}
