package com.ss.android.ugc.aweme.friends.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ShownDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShownDataType[] $VALUES;
    public static final ShownDataType SHOWN_DATA_TYPE_NORMAL;
    public static final ShownDataType SHOWN_DATA_TYPE_PREPARE_TO_SEARCH;
    public static final ShownDataType SHOWN_DATA_TYPE_SEARCHING;
    public static final ShownDataType SHOWN_DATA_TYPE_UNKNOWN;

    public static EnumEntries<ShownDataType> getEntries() {
        return $ENTRIES;
    }

    public static ShownDataType[] values() {
        return (ShownDataType[]) $VALUES.clone();
    }

    static {
        ShownDataType shownDataType = new ShownDataType("SHOWN_DATA_TYPE_UNKNOWN", 0);
        SHOWN_DATA_TYPE_UNKNOWN = shownDataType;
        ShownDataType shownDataType2 = new ShownDataType("SHOWN_DATA_TYPE_NORMAL", 1);
        SHOWN_DATA_TYPE_NORMAL = shownDataType2;
        ShownDataType shownDataType3 = new ShownDataType("SHOWN_DATA_TYPE_PREPARE_TO_SEARCH", 2);
        SHOWN_DATA_TYPE_PREPARE_TO_SEARCH = shownDataType3;
        ShownDataType shownDataType4 = new ShownDataType("SHOWN_DATA_TYPE_SEARCHING", 3);
        SHOWN_DATA_TYPE_SEARCHING = shownDataType4;
        ShownDataType[] shownDataTypeArr = {shownDataType, shownDataType2, shownDataType3, shownDataType4};
        $VALUES = shownDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shownDataTypeArr);
    }

    public static ShownDataType valueOf(String str) {
        return (ShownDataType) Enum.valueOf(ShownDataType.class, str);
    }

    public ShownDataType(String str, int i) {
    }
}
