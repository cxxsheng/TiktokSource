package com.ss.android.ugc.aweme.aicreation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIType[] $VALUES;
    public static final AIType AICreationModel;
    public static final AIType AIDance;
    public static final AIType AILora;
    public static final AIType AIUGCLora;
    public final String value;

    public static EnumEntries<AIType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AIType[] values() {
        return (AIType[]) $VALUES.clone();
    }

    static {
        AIType aIType = new AIType("AIDance", 0, "aidance");
        AIDance = aIType;
        AIType aIType2 = new AIType("AILora", 1, "lora_ai");
        AILora = aIType2;
        AIType aIType3 = new AIType("AIUGCLora", 2, "lora_ai_ugc");
        AIUGCLora = aIType3;
        AIType aIType4 = new AIType("AICreationModel", 3, "create_model");
        AICreationModel = aIType4;
        AIType[] aITypeArr = {aIType, aIType2, aIType3, aIType4};
        $VALUES = aITypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aITypeArr);
    }

    public static AIType valueOf(String str) {
        return (AIType) Enum.valueOf(AIType.class, str);
    }

    public AIType(String str, int i, String str2) {
        this.value = str2;
    }
}
