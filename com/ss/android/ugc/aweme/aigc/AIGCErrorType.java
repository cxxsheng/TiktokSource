package com.ss.android.ugc.aweme.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIGCErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCErrorType[] $VALUES;
    public static final AIGCErrorType EffectError;
    public static final AIGCErrorType Other;
    public static final AIGCErrorType ServerError;
    public final int value;

    public static EnumEntries<AIGCErrorType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AIGCErrorType[] values() {
        return (AIGCErrorType[]) $VALUES.clone();
    }

    static {
        AIGCErrorType aIGCErrorType = new AIGCErrorType("EffectError", 0, 0);
        EffectError = aIGCErrorType;
        AIGCErrorType aIGCErrorType2 = new AIGCErrorType("ServerError", 1, 1);
        ServerError = aIGCErrorType2;
        AIGCErrorType aIGCErrorType3 = new AIGCErrorType("Other", 2, 2);
        Other = aIGCErrorType3;
        AIGCErrorType[] aIGCErrorTypeArr = {aIGCErrorType, aIGCErrorType2, aIGCErrorType3};
        $VALUES = aIGCErrorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCErrorTypeArr);
    }

    public static AIGCErrorType valueOf(String str) {
        return (AIGCErrorType) Enum.valueOf(AIGCErrorType.class, str);
    }

    public AIGCErrorType(String str, int i, int i2) {
        this.value = i2;
    }
}
