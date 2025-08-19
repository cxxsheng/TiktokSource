package com.ss.android.ugc.aweme.aicreation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AiGenerationTaskMediaEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiGenerationTaskMediaEnum[] $VALUES;
    public static final AiGenerationTaskMediaEnum AiGenerationTaskMediaImage;
    public static final AiGenerationTaskMediaEnum AiGenerationTaskMediaLivePhoto;
    public static final AiGenerationTaskMediaEnum AiGenerationTaskMediaMixed;
    public static final AiGenerationTaskMediaEnum AiGenerationTaskMediaMusic;
    public static final AiGenerationTaskMediaEnum AiGenerationTaskMediaVideo;
    public final int value;

    public static EnumEntries<AiGenerationTaskMediaEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AiGenerationTaskMediaEnum[] values() {
        return (AiGenerationTaskMediaEnum[]) $VALUES.clone();
    }

    static {
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum = new AiGenerationTaskMediaEnum("AiGenerationTaskMediaImage", 0, 1);
        AiGenerationTaskMediaImage = aiGenerationTaskMediaEnum;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum2 = new AiGenerationTaskMediaEnum("AiGenerationTaskMediaVideo", 1, 2);
        AiGenerationTaskMediaVideo = aiGenerationTaskMediaEnum2;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum3 = new AiGenerationTaskMediaEnum("AiGenerationTaskMediaLivePhoto", 2, 3);
        AiGenerationTaskMediaLivePhoto = aiGenerationTaskMediaEnum3;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum4 = new AiGenerationTaskMediaEnum("AiGenerationTaskMediaMusic", 3, 4);
        AiGenerationTaskMediaMusic = aiGenerationTaskMediaEnum4;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum5 = new AiGenerationTaskMediaEnum("AiGenerationTaskMediaMixed", 4, 5);
        AiGenerationTaskMediaMixed = aiGenerationTaskMediaEnum5;
        AiGenerationTaskMediaEnum[] aiGenerationTaskMediaEnumArr = {aiGenerationTaskMediaEnum, aiGenerationTaskMediaEnum2, aiGenerationTaskMediaEnum3, aiGenerationTaskMediaEnum4, aiGenerationTaskMediaEnum5};
        $VALUES = aiGenerationTaskMediaEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiGenerationTaskMediaEnumArr);
    }

    public static AiGenerationTaskMediaEnum valueOf(String str) {
        return (AiGenerationTaskMediaEnum) Enum.valueOf(AiGenerationTaskMediaEnum.class, str);
    }

    public AiGenerationTaskMediaEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
