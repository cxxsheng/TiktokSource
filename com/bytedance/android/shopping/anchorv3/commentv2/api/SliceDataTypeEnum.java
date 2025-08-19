package com.bytedance.android.shopping.anchorv3.commentv2.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SliceDataTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SliceDataTypeEnum[] $VALUES;
    public static final SliceDataTypeEnum TYPE_DEFAULT;
    public static final SliceDataTypeEnum TYPE_TAB_CARD;
    public final int type;

    public static EnumEntries<SliceDataTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SliceDataTypeEnum[] values() {
        return (SliceDataTypeEnum[]) $VALUES.clone();
    }

    static {
        SliceDataTypeEnum sliceDataTypeEnum = new SliceDataTypeEnum("TYPE_DEFAULT", 0, 0);
        TYPE_DEFAULT = sliceDataTypeEnum;
        SliceDataTypeEnum sliceDataTypeEnum2 = new SliceDataTypeEnum("TYPE_TAB_CARD", 1, 1);
        TYPE_TAB_CARD = sliceDataTypeEnum2;
        SliceDataTypeEnum[] sliceDataTypeEnumArr = {sliceDataTypeEnum, sliceDataTypeEnum2};
        $VALUES = sliceDataTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sliceDataTypeEnumArr);
    }

    public static SliceDataTypeEnum valueOf(String str) {
        return (SliceDataTypeEnum) Enum.valueOf(SliceDataTypeEnum.class, str);
    }

    public SliceDataTypeEnum(String str, int i, int i2) {
        this.type = i2;
    }
}
