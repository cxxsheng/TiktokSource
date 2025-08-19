package com.ss.android.ugc.aweme.port.in.common.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AiCreationMainPartEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiCreationMainPartEnum[] $VALUES;
    public static final AiCreationMainPartEnum AiCreationMainPartEnumImage;
    public static final AiCreationMainPartEnum AiCreationMainPartEnumPortrait;
    public final int value;

    public static EnumEntries<AiCreationMainPartEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AiCreationMainPartEnum[] values() {
        return (AiCreationMainPartEnum[]) $VALUES.clone();
    }

    static {
        AiCreationMainPartEnum aiCreationMainPartEnum = new AiCreationMainPartEnum("AiCreationMainPartEnumPortrait", 0, 1);
        AiCreationMainPartEnumPortrait = aiCreationMainPartEnum;
        AiCreationMainPartEnum aiCreationMainPartEnum2 = new AiCreationMainPartEnum("AiCreationMainPartEnumImage", 1, 2);
        AiCreationMainPartEnumImage = aiCreationMainPartEnum2;
        AiCreationMainPartEnum[] aiCreationMainPartEnumArr = {aiCreationMainPartEnum, aiCreationMainPartEnum2};
        $VALUES = aiCreationMainPartEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiCreationMainPartEnumArr);
    }

    public static AiCreationMainPartEnum valueOf(String str) {
        return (AiCreationMainPartEnum) Enum.valueOf(AiCreationMainPartEnum.class, str);
    }

    public AiCreationMainPartEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
