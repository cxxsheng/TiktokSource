package com.ss.ugc.android.editor.preview.material.coordinate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class CoordinateYTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoordinateYTypeEnum[] $VALUES;
    public static final CoordinateYTypeEnum DOWN;
    public static final CoordinateYTypeEnum UP;

    public static EnumEntries<CoordinateYTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public static CoordinateYTypeEnum[] values() {
        return (CoordinateYTypeEnum[]) $VALUES.clone();
    }

    static {
        CoordinateYTypeEnum coordinateYTypeEnum = new CoordinateYTypeEnum("DOWN", 0);
        DOWN = coordinateYTypeEnum;
        CoordinateYTypeEnum coordinateYTypeEnum2 = new CoordinateYTypeEnum("UP", 1);
        UP = coordinateYTypeEnum2;
        CoordinateYTypeEnum[] coordinateYTypeEnumArr = {coordinateYTypeEnum, coordinateYTypeEnum2};
        $VALUES = coordinateYTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coordinateYTypeEnumArr);
    }

    public static CoordinateYTypeEnum valueOf(String str) {
        return (CoordinateYTypeEnum) Enum.valueOf(CoordinateYTypeEnum.class, str);
    }

    public CoordinateYTypeEnum(String str, int i) {
    }
}
