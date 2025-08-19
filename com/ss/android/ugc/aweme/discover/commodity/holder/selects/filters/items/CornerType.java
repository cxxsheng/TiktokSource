package com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CornerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CornerType[] $VALUES;
    public static final CornerType CUSTOM_CORNER;
    public static final CornerType DEFAULT_CORNER;

    public static EnumEntries<CornerType> getEntries() {
        return $ENTRIES;
    }

    public static CornerType[] values() {
        return (CornerType[]) $VALUES.clone();
    }

    static {
        CornerType cornerType = new CornerType("CUSTOM_CORNER", 0);
        CUSTOM_CORNER = cornerType;
        CornerType cornerType2 = new CornerType("DEFAULT_CORNER", 1);
        DEFAULT_CORNER = cornerType2;
        CornerType[] cornerTypeArr = {cornerType, cornerType2};
        $VALUES = cornerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cornerTypeArr);
    }

    public static CornerType valueOf(String str) {
        return (CornerType) Enum.valueOf(CornerType.class, str);
    }

    public CornerType(String str, int i) {
    }
}
