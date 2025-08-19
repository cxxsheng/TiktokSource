package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.model.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class AIFusionKeywordType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIFusionKeywordType[] $VALUES;
    public static final AIFusionKeywordType CUSTOMIZED;
    public static final AIFusionKeywordType SERVER;
    public final int value;

    public static EnumEntries<AIFusionKeywordType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AIFusionKeywordType[] values() {
        return (AIFusionKeywordType[]) $VALUES.clone();
    }

    static {
        AIFusionKeywordType aIFusionKeywordType = new AIFusionKeywordType("SERVER", 0, 1);
        SERVER = aIFusionKeywordType;
        AIFusionKeywordType aIFusionKeywordType2 = new AIFusionKeywordType("CUSTOMIZED", 1, 2);
        CUSTOMIZED = aIFusionKeywordType2;
        AIFusionKeywordType[] aIFusionKeywordTypeArr = {aIFusionKeywordType, aIFusionKeywordType2};
        $VALUES = aIFusionKeywordTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIFusionKeywordTypeArr);
    }

    public static AIFusionKeywordType valueOf(String str) {
        return (AIFusionKeywordType) Enum.valueOf(AIFusionKeywordType.class, str);
    }

    public AIFusionKeywordType(String str, int i, int i2) {
        this.value = i2;
    }
}
