package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AiGenerationTaskStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiGenerationTaskStatusEnum[] $VALUES;
    public static final AiGenerationTaskStatusEnum AiGenerationTaskGeneratedButNotReviewed;
    public static final AiGenerationTaskStatusEnum AiGenerationTaskStatusDeleted;
    public static final AiGenerationTaskStatusEnum AiGenerationTaskStatusFailed;
    public static final AiGenerationTaskStatusEnum AiGenerationTaskStatusFinished;
    public static final AiGenerationTaskStatusEnum AiGenerationTaskStatusNotFound;
    public static final AiGenerationTaskStatusEnum AiGenerationTaskStatusRunning;
    public static final AiGenerationTaskStatusEnum AiMultiPortraitTaskStatusExpired;
    public static final AiGenerationTaskStatusEnum AiMultiPortraitTaskStatusInitiated;
    public final int value;

    public static EnumEntries<AiGenerationTaskStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AiGenerationTaskStatusEnum[] values() {
        return (AiGenerationTaskStatusEnum[]) $VALUES.clone();
    }

    static {
        AiGenerationTaskStatusEnum aiGenerationTaskStatusEnum = new AiGenerationTaskStatusEnum("AiGenerationTaskStatusRunning", 0, 1);
        AiGenerationTaskStatusRunning = aiGenerationTaskStatusEnum;
        AiGenerationTaskStatusEnum aiGenerationTaskStatusEnum2 = new AiGenerationTaskStatusEnum("AiGenerationTaskStatusFinished", 1, 2);
        AiGenerationTaskStatusFinished = aiGenerationTaskStatusEnum2;
        AiGenerationTaskStatusEnum aiGenerationTaskStatusEnum3 = new AiGenerationTaskStatusEnum("AiGenerationTaskStatusFailed", 2, 3);
        AiGenerationTaskStatusFailed = aiGenerationTaskStatusEnum3;
        AiGenerationTaskStatusEnum aiGenerationTaskStatusEnum4 = new AiGenerationTaskStatusEnum("AiGenerationTaskGeneratedButNotReviewed", 3, 4);
        AiGenerationTaskGeneratedButNotReviewed = aiGenerationTaskStatusEnum4;
        AiGenerationTaskStatusEnum aiGenerationTaskStatusEnum5 = new AiGenerationTaskStatusEnum("AiMultiPortraitTaskStatusInitiated", 4, 6);
        AiMultiPortraitTaskStatusInitiated = aiGenerationTaskStatusEnum5;
        AiGenerationTaskStatusEnum aiGenerationTaskStatusEnum6 = new AiGenerationTaskStatusEnum("AiMultiPortraitTaskStatusExpired", 5, 7);
        AiMultiPortraitTaskStatusExpired = aiGenerationTaskStatusEnum6;
        AiGenerationTaskStatusEnum aiGenerationTaskStatusEnum7 = new AiGenerationTaskStatusEnum("AiGenerationTaskStatusNotFound", 6, 8);
        AiGenerationTaskStatusNotFound = aiGenerationTaskStatusEnum7;
        AiGenerationTaskStatusEnum aiGenerationTaskStatusEnum8 = new AiGenerationTaskStatusEnum("AiGenerationTaskStatusDeleted", 7, 9);
        AiGenerationTaskStatusDeleted = aiGenerationTaskStatusEnum8;
        AiGenerationTaskStatusEnum[] aiGenerationTaskStatusEnumArr = {aiGenerationTaskStatusEnum, aiGenerationTaskStatusEnum2, aiGenerationTaskStatusEnum3, aiGenerationTaskStatusEnum4, aiGenerationTaskStatusEnum5, aiGenerationTaskStatusEnum6, aiGenerationTaskStatusEnum7, aiGenerationTaskStatusEnum8};
        $VALUES = aiGenerationTaskStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiGenerationTaskStatusEnumArr);
    }

    public static AiGenerationTaskStatusEnum valueOf(String str) {
        return (AiGenerationTaskStatusEnum) Enum.valueOf(AiGenerationTaskStatusEnum.class, str);
    }

    public AiGenerationTaskStatusEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
