package com.ss.android.ugc.aweme.shortvideo.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class RecordGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordGuideType[] $VALUES;
    public static final RecordGuideType Duration;
    public static final RecordGuideType RedPacket;

    public static EnumEntries<RecordGuideType> getEntries() {
        return $ENTRIES;
    }

    public static RecordGuideType[] values() {
        return (RecordGuideType[]) $VALUES.clone();
    }

    static {
        RecordGuideType recordGuideType = new RecordGuideType("Duration", 0);
        Duration = recordGuideType;
        RecordGuideType recordGuideType2 = new RecordGuideType("RedPacket", 1);
        RedPacket = recordGuideType2;
        RecordGuideType[] recordGuideTypeArr = {recordGuideType, recordGuideType2};
        $VALUES = recordGuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordGuideTypeArr);
    }

    public static RecordGuideType valueOf(String str) {
        return (RecordGuideType) Enum.valueOf(RecordGuideType.class, str);
    }

    public RecordGuideType(String str, int i) {
    }
}
