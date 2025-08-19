package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIRecordMarkPointType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIRecordMarkPointType[] $VALUES;
    public static final AIRecordMarkPointType COMPLETE;
    public static final AIRecordMarkPointType GENERATING;
    public final String value;

    public static EnumEntries<AIRecordMarkPointType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AIRecordMarkPointType[] values() {
        return (AIRecordMarkPointType[]) $VALUES.clone();
    }

    static {
        AIRecordMarkPointType aIRecordMarkPointType = new AIRecordMarkPointType("GENERATING", 0, "generating");
        GENERATING = aIRecordMarkPointType;
        AIRecordMarkPointType aIRecordMarkPointType2 = new AIRecordMarkPointType("COMPLETE", 1, "not_read");
        COMPLETE = aIRecordMarkPointType2;
        AIRecordMarkPointType[] aIRecordMarkPointTypeArr = {aIRecordMarkPointType, aIRecordMarkPointType2};
        $VALUES = aIRecordMarkPointTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIRecordMarkPointTypeArr);
    }

    public static AIRecordMarkPointType valueOf(String str) {
        return (AIRecordMarkPointType) Enum.valueOf(AIRecordMarkPointType.class, str);
    }

    public AIRecordMarkPointType(String str, int i, String str2) {
        this.value = str2;
    }
}
