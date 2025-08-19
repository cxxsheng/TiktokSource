package com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HistoryCardDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HistoryCardDataType[] $VALUES;
    public static final HistoryCardDataType AWEME;
    public static final HistoryCardDataType LONG_VIDEO;
    public final int value;

    public static EnumEntries<HistoryCardDataType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static HistoryCardDataType[] values() {
        return (HistoryCardDataType[]) $VALUES.clone();
    }

    static {
        HistoryCardDataType historyCardDataType = new HistoryCardDataType("LONG_VIDEO", 0, 1);
        LONG_VIDEO = historyCardDataType;
        HistoryCardDataType historyCardDataType2 = new HistoryCardDataType("AWEME", 1, 2);
        AWEME = historyCardDataType2;
        HistoryCardDataType[] historyCardDataTypeArr = {historyCardDataType, historyCardDataType2};
        $VALUES = historyCardDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(historyCardDataTypeArr);
    }

    public static HistoryCardDataType valueOf(String str) {
        return (HistoryCardDataType) Enum.valueOf(HistoryCardDataType.class, str);
    }

    public HistoryCardDataType(String str, int i, int i2) {
        this.value = i2;
    }
}
