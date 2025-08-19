package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AiPortraitTaskStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiPortraitTaskStatusEnum[] $VALUES;
    public static final AiPortraitTaskStatusEnum AiPortraitFailed;
    public static final AiPortraitTaskStatusEnum AiPortraitFinished;
    public static final AiPortraitTaskStatusEnum AiPortraitRunning;
    public final int value;

    public static EnumEntries<AiPortraitTaskStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AiPortraitTaskStatusEnum[] values() {
        return (AiPortraitTaskStatusEnum[]) $VALUES.clone();
    }

    static {
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum = new AiPortraitTaskStatusEnum("AiPortraitRunning", 0, 1);
        AiPortraitRunning = aiPortraitTaskStatusEnum;
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum2 = new AiPortraitTaskStatusEnum("AiPortraitFinished", 1, 2);
        AiPortraitFinished = aiPortraitTaskStatusEnum2;
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum3 = new AiPortraitTaskStatusEnum("AiPortraitFailed", 2, 3);
        AiPortraitFailed = aiPortraitTaskStatusEnum3;
        AiPortraitTaskStatusEnum[] aiPortraitTaskStatusEnumArr = {aiPortraitTaskStatusEnum, aiPortraitTaskStatusEnum2, aiPortraitTaskStatusEnum3};
        $VALUES = aiPortraitTaskStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiPortraitTaskStatusEnumArr);
    }

    public static AiPortraitTaskStatusEnum valueOf(String str) {
        return (AiPortraitTaskStatusEnum) Enum.valueOf(AiPortraitTaskStatusEnum.class, str);
    }

    public AiPortraitTaskStatusEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
