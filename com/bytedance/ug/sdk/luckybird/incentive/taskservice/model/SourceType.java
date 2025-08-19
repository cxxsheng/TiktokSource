package com.bytedance.ug.sdk.luckybird.incentive.taskservice.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SourceType[] $VALUES;
    public static final SourceType COLD_START;
    public static final SourceType DEFAULT;
    public static final SourceType PLAYLET;

    public static EnumEntries<SourceType> getEntries() {
        return $ENTRIES;
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    static {
        SourceType sourceType = new SourceType("DEFAULT", 0);
        DEFAULT = sourceType;
        SourceType sourceType2 = new SourceType("COLD_START", 1);
        COLD_START = sourceType2;
        SourceType sourceType3 = new SourceType("PLAYLET", 2);
        PLAYLET = sourceType3;
        SourceType[] sourceTypeArr = {sourceType, sourceType2, sourceType3};
        $VALUES = sourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceTypeArr);
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }

    public SourceType(String str, int i) {
    }
}
