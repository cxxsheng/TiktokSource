package com.ss.android.ugc.aweme.tools.infini.core.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class AreaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AreaType[] $VALUES;
    public static final AreaType EDITOR_BOTTOM;
    public static final AreaType EDITOR_PUBLISH;
    public static final AreaType EDITOR_RIGHT;
    public static final AreaType EDITOR_TOP;
    public static final AreaType EDITOR_WINDOW;
    public static final AreaType UNKNOWN;
    public final int value;

    public static EnumEntries<AreaType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AreaType[] values() {
        return (AreaType[]) $VALUES.clone();
    }

    static {
        AreaType areaType = new AreaType("UNKNOWN", 0, -1);
        UNKNOWN = areaType;
        AreaType areaType2 = new AreaType("EDITOR_TOP", 1, 1);
        EDITOR_TOP = areaType2;
        AreaType areaType3 = new AreaType("EDITOR_RIGHT", 2, 2);
        EDITOR_RIGHT = areaType3;
        AreaType areaType4 = new AreaType("EDITOR_BOTTOM", 3, 3);
        EDITOR_BOTTOM = areaType4;
        AreaType areaType5 = new AreaType("EDITOR_PUBLISH", 4, 4);
        EDITOR_PUBLISH = areaType5;
        AreaType areaType6 = new AreaType("EDITOR_WINDOW", 5, 5);
        EDITOR_WINDOW = areaType6;
        AreaType[] areaTypeArr = {areaType, areaType2, areaType3, areaType4, areaType5, areaType6};
        $VALUES = areaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(areaTypeArr);
    }

    public static AreaType valueOf(String str) {
        return (AreaType) Enum.valueOf(AreaType.class, str);
    }

    public AreaType(String str, int i, int i2) {
        this.value = i2;
    }
}
