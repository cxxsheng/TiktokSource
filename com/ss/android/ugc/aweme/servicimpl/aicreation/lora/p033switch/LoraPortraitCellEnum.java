package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class LoraPortraitCellEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoraPortraitCellEnum[] $VALUES;
    public static final LoraPortraitCellEnum TYPE_PORTRAIT_ADD;
    public static final LoraPortraitCellEnum TYPE_PORTRAIT_FINISHED;
    public static final LoraPortraitCellEnum TYPE_PORTRAIT_LOADING;
    public final int value;

    public static EnumEntries<LoraPortraitCellEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LoraPortraitCellEnum[] values() {
        return (LoraPortraitCellEnum[]) $VALUES.clone();
    }

    static {
        LoraPortraitCellEnum loraPortraitCellEnum = new LoraPortraitCellEnum("TYPE_PORTRAIT_FINISHED", 0, 0);
        TYPE_PORTRAIT_FINISHED = loraPortraitCellEnum;
        LoraPortraitCellEnum loraPortraitCellEnum2 = new LoraPortraitCellEnum("TYPE_PORTRAIT_LOADING", 1, 1);
        TYPE_PORTRAIT_LOADING = loraPortraitCellEnum2;
        LoraPortraitCellEnum loraPortraitCellEnum3 = new LoraPortraitCellEnum("TYPE_PORTRAIT_ADD", 2, 2);
        TYPE_PORTRAIT_ADD = loraPortraitCellEnum3;
        LoraPortraitCellEnum[] loraPortraitCellEnumArr = {loraPortraitCellEnum, loraPortraitCellEnum2, loraPortraitCellEnum3};
        $VALUES = loraPortraitCellEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loraPortraitCellEnumArr);
    }

    public static LoraPortraitCellEnum valueOf(String str) {
        return (LoraPortraitCellEnum) Enum.valueOf(LoraPortraitCellEnum.class, str);
    }

    public LoraPortraitCellEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
