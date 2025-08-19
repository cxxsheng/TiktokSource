package com.ss.android.ugc.aweme.privacy.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SortSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SortSourceType[] $VALUES;
    public static final SortSourceType INTIMACY;

    public static EnumEntries<SortSourceType> getEntries() {
        return $ENTRIES;
    }

    public static SortSourceType[] values() {
        return (SortSourceType[]) $VALUES.clone();
    }

    static {
        SortSourceType sortSourceType = new SortSourceType();
        INTIMACY = sortSourceType;
        SortSourceType[] sortSourceTypeArr = {sortSourceType};
        $VALUES = sortSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sortSourceTypeArr);
    }

    public static SortSourceType valueOf(String str) {
        return (SortSourceType) Enum.valueOf(SortSourceType.class, str);
    }
}
