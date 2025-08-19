package com.ss.android.ugc.aweme.port.in.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class RecordListType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordListType[] $VALUES;
    public static final RecordListType COMPLETE_UNREAD;
    public static final RecordListType FAIL_UNREAD;
    public static final RecordListType UNREAD;

    public static EnumEntries<RecordListType> getEntries() {
        return $ENTRIES;
    }

    public static RecordListType[] values() {
        return (RecordListType[]) $VALUES.clone();
    }

    static {
        RecordListType recordListType = new RecordListType("UNREAD", 0);
        UNREAD = recordListType;
        RecordListType recordListType2 = new RecordListType("COMPLETE_UNREAD", 1);
        COMPLETE_UNREAD = recordListType2;
        RecordListType recordListType3 = new RecordListType("FAIL_UNREAD", 2);
        FAIL_UNREAD = recordListType3;
        RecordListType[] recordListTypeArr = {recordListType, recordListType2, recordListType3};
        $VALUES = recordListTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordListTypeArr);
    }

    public static RecordListType valueOf(String str) {
        return (RecordListType) Enum.valueOf(RecordListType.class, str);
    }

    public RecordListType(String str, int i) {
    }
}
