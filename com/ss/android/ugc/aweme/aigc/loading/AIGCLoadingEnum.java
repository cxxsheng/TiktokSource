package com.ss.android.ugc.aweme.aigc.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIGCLoadingEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCLoadingEnum[] $VALUES;
    public static final AIGCLoadingEnum AIGC_CANCEL;
    public static final AIGCLoadingEnum AIGC_DOWNLOAD_EFFECT;
    public static final AIGCLoadingEnum AIGC_ERROR;
    public static final AIGCLoadingEnum AIGC_EXIT;
    public static final AIGCLoadingEnum AIGC_GENERATE;
    public static final AIGCLoadingEnum AIGC_PROGRESS;
    public static final AIGCLoadingEnum AIGC_SET_BUSINESS;

    public static EnumEntries<AIGCLoadingEnum> getEntries() {
        return $ENTRIES;
    }

    public static AIGCLoadingEnum[] values() {
        return (AIGCLoadingEnum[]) $VALUES.clone();
    }

    static {
        AIGCLoadingEnum aIGCLoadingEnum = new AIGCLoadingEnum("AIGC_SET_BUSINESS", 0);
        AIGC_SET_BUSINESS = aIGCLoadingEnum;
        AIGCLoadingEnum aIGCLoadingEnum2 = new AIGCLoadingEnum("AIGC_DOWNLOAD_EFFECT", 1);
        AIGC_DOWNLOAD_EFFECT = aIGCLoadingEnum2;
        AIGCLoadingEnum aIGCLoadingEnum3 = new AIGCLoadingEnum("AIGC_PROGRESS", 2);
        AIGC_PROGRESS = aIGCLoadingEnum3;
        AIGCLoadingEnum aIGCLoadingEnum4 = new AIGCLoadingEnum("AIGC_CANCEL", 3);
        AIGC_CANCEL = aIGCLoadingEnum4;
        AIGCLoadingEnum aIGCLoadingEnum5 = new AIGCLoadingEnum("AIGC_ERROR", 4);
        AIGC_ERROR = aIGCLoadingEnum5;
        AIGCLoadingEnum aIGCLoadingEnum6 = new AIGCLoadingEnum("AIGC_GENERATE", 5);
        AIGC_GENERATE = aIGCLoadingEnum6;
        AIGCLoadingEnum aIGCLoadingEnum7 = new AIGCLoadingEnum("AIGC_EXIT", 6);
        AIGC_EXIT = aIGCLoadingEnum7;
        AIGCLoadingEnum[] aIGCLoadingEnumArr = {aIGCLoadingEnum, aIGCLoadingEnum2, aIGCLoadingEnum3, aIGCLoadingEnum4, aIGCLoadingEnum5, aIGCLoadingEnum6, aIGCLoadingEnum7};
        $VALUES = aIGCLoadingEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCLoadingEnumArr);
    }

    public static AIGCLoadingEnum valueOf(String str) {
        return (AIGCLoadingEnum) Enum.valueOf(AIGCLoadingEnum.class, str);
    }

    public AIGCLoadingEnum(String str, int i) {
    }
}
