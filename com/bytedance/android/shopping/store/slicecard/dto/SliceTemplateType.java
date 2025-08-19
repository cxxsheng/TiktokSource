package com.bytedance.android.shopping.store.slicecard.dto;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SliceTemplateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SliceTemplateType[] $VALUES;
    public static final SliceTemplateType API;
    public static final SliceTemplateType GECKO;
    public final int type;

    public static EnumEntries<SliceTemplateType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SliceTemplateType[] values() {
        return (SliceTemplateType[]) $VALUES.clone();
    }

    static {
        SliceTemplateType sliceTemplateType = new SliceTemplateType("GECKO", 0, 0);
        GECKO = sliceTemplateType;
        SliceTemplateType sliceTemplateType2 = new SliceTemplateType("API", 1, 1);
        API = sliceTemplateType2;
        SliceTemplateType[] sliceTemplateTypeArr = {sliceTemplateType, sliceTemplateType2};
        $VALUES = sliceTemplateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sliceTemplateTypeArr);
    }

    public static SliceTemplateType valueOf(String str) {
        return (SliceTemplateType) Enum.valueOf(SliceTemplateType.class, str);
    }

    public SliceTemplateType(String str, int i, int i2) {
        this.type = i2;
    }
}
