package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class AiPortraitTaskDetailEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiPortraitTaskDetailEnum[] $VALUES;
    public static final AiPortraitTaskDetailEnum AiPortraitTaskDetailModelFailed;
    public static final AiPortraitTaskDetailEnum AiPortraitTaskDetailStyleFailed;
    public final int value;

    public static EnumEntries<AiPortraitTaskDetailEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AiPortraitTaskDetailEnum[] values() {
        return (AiPortraitTaskDetailEnum[]) $VALUES.clone();
    }

    static {
        AiPortraitTaskDetailEnum aiPortraitTaskDetailEnum = new AiPortraitTaskDetailEnum("AiPortraitTaskDetailModelFailed", 0, 1);
        AiPortraitTaskDetailModelFailed = aiPortraitTaskDetailEnum;
        AiPortraitTaskDetailEnum aiPortraitTaskDetailEnum2 = new AiPortraitTaskDetailEnum("AiPortraitTaskDetailStyleFailed", 1, 2);
        AiPortraitTaskDetailStyleFailed = aiPortraitTaskDetailEnum2;
        AiPortraitTaskDetailEnum[] aiPortraitTaskDetailEnumArr = {aiPortraitTaskDetailEnum, aiPortraitTaskDetailEnum2};
        $VALUES = aiPortraitTaskDetailEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiPortraitTaskDetailEnumArr);
    }

    public static AiPortraitTaskDetailEnum valueOf(String str) {
        return (AiPortraitTaskDetailEnum) Enum.valueOf(AiPortraitTaskDetailEnum.class, str);
    }

    public AiPortraitTaskDetailEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
