package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class RecordCacheType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordCacheType[] $VALUES;
    public static final RecordCacheType SCREEN_HEIGHT;
    public static final RecordCacheType SCREEN_WIDTH;
    public static final RecordCacheType STATUS_BAR;
    public static final RecordCacheType TOP_MARGIN;

    public static EnumEntries<RecordCacheType> getEntries() {
        return $ENTRIES;
    }

    public static RecordCacheType[] values() {
        return (RecordCacheType[]) $VALUES.clone();
    }

    static {
        RecordCacheType recordCacheType = new RecordCacheType("SCREEN_HEIGHT", 0);
        SCREEN_HEIGHT = recordCacheType;
        RecordCacheType recordCacheType2 = new RecordCacheType("SCREEN_WIDTH", 1);
        SCREEN_WIDTH = recordCacheType2;
        RecordCacheType recordCacheType3 = new RecordCacheType("TOP_MARGIN", 2);
        TOP_MARGIN = recordCacheType3;
        RecordCacheType recordCacheType4 = new RecordCacheType("STATUS_BAR", 3);
        STATUS_BAR = recordCacheType4;
        RecordCacheType[] recordCacheTypeArr = {recordCacheType, recordCacheType2, recordCacheType3, recordCacheType4};
        $VALUES = recordCacheTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordCacheTypeArr);
    }

    public static RecordCacheType valueOf(String str) {
        return (RecordCacheType) Enum.valueOf(RecordCacheType.class, str);
    }

    public RecordCacheType(String str, int i) {
    }
}
