package com.bytedance.android.shopping.store.home.preload.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class AIPreloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIPreloadType[] $VALUES;
    public static final AIPreloadType AI_PRELOAD_EXPIRED;
    public static final AIPreloadType AI_PRELOAD_SUCCESS;
    public static final AIPreloadType NO_PRELOAD;
    public final int value;

    public static EnumEntries<AIPreloadType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AIPreloadType[] values() {
        return (AIPreloadType[]) $VALUES.clone();
    }

    static {
        AIPreloadType aIPreloadType = new AIPreloadType("NO_PRELOAD", 0, 0);
        NO_PRELOAD = aIPreloadType;
        AIPreloadType aIPreloadType2 = new AIPreloadType("AI_PRELOAD_EXPIRED", 1, 1);
        AI_PRELOAD_EXPIRED = aIPreloadType2;
        AIPreloadType aIPreloadType3 = new AIPreloadType("AI_PRELOAD_SUCCESS", 2, 2);
        AI_PRELOAD_SUCCESS = aIPreloadType3;
        AIPreloadType[] aIPreloadTypeArr = {aIPreloadType, aIPreloadType2, aIPreloadType3};
        $VALUES = aIPreloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIPreloadTypeArr);
    }

    public static AIPreloadType valueOf(String str) {
        return (AIPreloadType) Enum.valueOf(AIPreloadType.class, str);
    }

    public AIPreloadType(String str, int i, int i2) {
        this.value = i2;
    }
}
