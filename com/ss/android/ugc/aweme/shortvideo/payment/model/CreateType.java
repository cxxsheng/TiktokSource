package com.ss.android.ugc.aweme.shortvideo.payment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CreateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CreateType[] $VALUES;
    public static final CreateType NO;
    public static final CreateType UN_KNOW;
    public static final CreateType YES;
    public final int value;

    public static EnumEntries<CreateType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CreateType[] values() {
        return (CreateType[]) $VALUES.clone();
    }

    static {
        CreateType createType = new CreateType("UN_KNOW", 0, 0);
        UN_KNOW = createType;
        CreateType createType2 = new CreateType("YES", 1, 1);
        YES = createType2;
        CreateType createType3 = new CreateType("NO", 2, 2);
        NO = createType3;
        CreateType[] createTypeArr = {createType, createType2, createType3};
        $VALUES = createTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(createTypeArr);
    }

    public static CreateType valueOf(String str) {
        return (CreateType) Enum.valueOf(CreateType.class, str);
    }

    public CreateType(String str, int i, int i2) {
        this.value = i2;
    }
}
