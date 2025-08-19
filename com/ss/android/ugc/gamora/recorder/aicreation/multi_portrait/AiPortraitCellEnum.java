package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AiPortraitCellEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiPortraitCellEnum[] $VALUES;
    public static final AiPortraitCellEnum TYPE_ADD;
    public static final AiPortraitCellEnum TYPE_FOOT;
    public static final AiPortraitCellEnum TYPE_PORTRAIT_FINISHED;
    public static final AiPortraitCellEnum TYPE_PORTRAIT_LOADING;
    public static final AiPortraitCellEnum TYPE_RETRY;
    public final int value;

    public static EnumEntries<AiPortraitCellEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AiPortraitCellEnum[] values() {
        return (AiPortraitCellEnum[]) $VALUES.clone();
    }

    static {
        AiPortraitCellEnum aiPortraitCellEnum = new AiPortraitCellEnum("TYPE_PORTRAIT_FINISHED", 0, 0);
        TYPE_PORTRAIT_FINISHED = aiPortraitCellEnum;
        AiPortraitCellEnum aiPortraitCellEnum2 = new AiPortraitCellEnum("TYPE_PORTRAIT_LOADING", 1, 1);
        TYPE_PORTRAIT_LOADING = aiPortraitCellEnum2;
        AiPortraitCellEnum aiPortraitCellEnum3 = new AiPortraitCellEnum("TYPE_ADD", 2, 2);
        TYPE_ADD = aiPortraitCellEnum3;
        AiPortraitCellEnum aiPortraitCellEnum4 = new AiPortraitCellEnum("TYPE_RETRY", 3, 3);
        TYPE_RETRY = aiPortraitCellEnum4;
        AiPortraitCellEnum aiPortraitCellEnum5 = new AiPortraitCellEnum("TYPE_FOOT", 4, 4);
        TYPE_FOOT = aiPortraitCellEnum5;
        AiPortraitCellEnum[] aiPortraitCellEnumArr = {aiPortraitCellEnum, aiPortraitCellEnum2, aiPortraitCellEnum3, aiPortraitCellEnum4, aiPortraitCellEnum5};
        $VALUES = aiPortraitCellEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiPortraitCellEnumArr);
    }

    public static AiPortraitCellEnum valueOf(String str) {
        return (AiPortraitCellEnum) Enum.valueOf(AiPortraitCellEnum.class, str);
    }

    public AiPortraitCellEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
