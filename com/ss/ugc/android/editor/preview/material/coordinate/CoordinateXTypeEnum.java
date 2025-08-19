package com.ss.ugc.android.editor.preview.material.coordinate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class CoordinateXTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoordinateXTypeEnum[] $VALUES;
    public static final CoordinateXTypeEnum LEFT;
    public static final CoordinateXTypeEnum RIGHT;

    public static EnumEntries<CoordinateXTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public static CoordinateXTypeEnum[] values() {
        return (CoordinateXTypeEnum[]) $VALUES.clone();
    }

    static {
        CoordinateXTypeEnum coordinateXTypeEnum = new CoordinateXTypeEnum("RIGHT", 0);
        RIGHT = coordinateXTypeEnum;
        CoordinateXTypeEnum coordinateXTypeEnum2 = new CoordinateXTypeEnum("LEFT", 1);
        LEFT = coordinateXTypeEnum2;
        CoordinateXTypeEnum[] coordinateXTypeEnumArr = {coordinateXTypeEnum, coordinateXTypeEnum2};
        $VALUES = coordinateXTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coordinateXTypeEnumArr);
    }

    public static CoordinateXTypeEnum valueOf(String str) {
        return (CoordinateXTypeEnum) Enum.valueOf(CoordinateXTypeEnum.class, str);
    }

    public CoordinateXTypeEnum(String str, int i) {
    }
}
