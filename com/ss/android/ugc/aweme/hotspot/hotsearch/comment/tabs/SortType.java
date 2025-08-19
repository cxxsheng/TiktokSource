package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SortType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SortType[] $VALUES;
    public static final SortType MIX;
    public static final SortType REALTIME;

    public static EnumEntries<SortType> getEntries() {
        return $ENTRIES;
    }

    public static SortType[] values() {
        return (SortType[]) $VALUES.clone();
    }

    static {
        SortType sortType = new SortType("MIX", 0);
        MIX = sortType;
        SortType sortType2 = new SortType("REALTIME", 1);
        REALTIME = sortType2;
        SortType[] sortTypeArr = {sortType, sortType2};
        $VALUES = sortTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sortTypeArr);
    }

    public static SortType valueOf(String str) {
        return (SortType) Enum.valueOf(SortType.class, str);
    }

    public SortType(String str, int i) {
    }
}
