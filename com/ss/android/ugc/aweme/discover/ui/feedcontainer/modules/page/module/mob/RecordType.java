package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RecordType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordType[] $VALUES;
    public static final RecordType BEFORE_SEND;
    public static final RecordType LOAD_MORE;
    public static final RecordType ON_PAUSE;
    public static final RecordType REFRESH;

    public static EnumEntries<RecordType> getEntries() {
        return $ENTRIES;
    }

    public static RecordType[] values() {
        return (RecordType[]) $VALUES.clone();
    }

    static {
        RecordType recordType = new RecordType("REFRESH", 0);
        REFRESH = recordType;
        RecordType recordType2 = new RecordType("LOAD_MORE", 1);
        LOAD_MORE = recordType2;
        RecordType recordType3 = new RecordType("ON_PAUSE", 2);
        ON_PAUSE = recordType3;
        RecordType recordType4 = new RecordType("BEFORE_SEND", 3);
        BEFORE_SEND = recordType4;
        RecordType[] recordTypeArr = {recordType, recordType2, recordType3, recordType4};
        $VALUES = recordTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordTypeArr);
    }

    public static RecordType valueOf(String str) {
        return (RecordType) Enum.valueOf(RecordType.class, str);
    }

    public RecordType(String str, int i) {
    }
}
