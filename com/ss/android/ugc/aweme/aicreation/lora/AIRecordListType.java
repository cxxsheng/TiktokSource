package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIRecordListType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIRecordListType[] $VALUES;
    public static final AIRecordListType LORA;
    public static final AIRecordListType STICKER;
    public final String value;

    public static EnumEntries<AIRecordListType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AIRecordListType[] values() {
        return (AIRecordListType[]) $VALUES.clone();
    }

    static {
        AIRecordListType aIRecordListType = new AIRecordListType("LORA", 0, "generate_image");
        LORA = aIRecordListType;
        AIRecordListType aIRecordListType2 = new AIRecordListType("STICKER", 1, "ai_effect");
        STICKER = aIRecordListType2;
        AIRecordListType[] aIRecordListTypeArr = {aIRecordListType, aIRecordListType2};
        $VALUES = aIRecordListTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIRecordListTypeArr);
    }

    public static AIRecordListType valueOf(String str) {
        return (AIRecordListType) Enum.valueOf(AIRecordListType.class, str);
    }

    public AIRecordListType(String str, int i, String str2) {
        this.value = str2;
    }
}
