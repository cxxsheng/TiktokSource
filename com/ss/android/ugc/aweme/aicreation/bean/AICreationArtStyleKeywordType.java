package com.ss.android.ugc.aweme.aicreation.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class AICreationArtStyleKeywordType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AICreationArtStyleKeywordType[] $VALUES;
    public static final AICreationArtStyleKeywordType CUSTOMIZED;
    public static final AICreationArtStyleKeywordType SERVER;
    public final int value;

    public static EnumEntries<AICreationArtStyleKeywordType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AICreationArtStyleKeywordType[] values() {
        return (AICreationArtStyleKeywordType[]) $VALUES.clone();
    }

    static {
        AICreationArtStyleKeywordType aICreationArtStyleKeywordType = new AICreationArtStyleKeywordType("SERVER", 0, 1);
        SERVER = aICreationArtStyleKeywordType;
        AICreationArtStyleKeywordType aICreationArtStyleKeywordType2 = new AICreationArtStyleKeywordType("CUSTOMIZED", 1, 2);
        CUSTOMIZED = aICreationArtStyleKeywordType2;
        AICreationArtStyleKeywordType[] aICreationArtStyleKeywordTypeArr = {aICreationArtStyleKeywordType, aICreationArtStyleKeywordType2};
        $VALUES = aICreationArtStyleKeywordTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aICreationArtStyleKeywordTypeArr);
    }

    public static AICreationArtStyleKeywordType valueOf(String str) {
        return (AICreationArtStyleKeywordType) Enum.valueOf(AICreationArtStyleKeywordType.class, str);
    }

    public AICreationArtStyleKeywordType(String str, int i, int i2) {
        this.value = i2;
    }
}
