package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class EntranceTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntranceTagType[] $VALUES;
    public final int value;
    public static final EntranceTagType Price = new EntranceTagType("Price", 0, 1);
    public static final EntranceTagType PlainText = new EntranceTagType("PlainText", 1, 2);

    public static final /* synthetic */ EntranceTagType[] $values() {
        return new EntranceTagType[]{Price, PlainText};
    }

    public static EnumEntries<EntranceTagType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntranceTagType[] values() {
        return (EntranceTagType[]) $VALUES.clone();
    }

    static {
        EntranceTagType[] entranceTagTypeArr$values = $values();
        $VALUES = entranceTagTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceTagTypeArr$values);
    }

    public static EntranceTagType valueOf(String str) {
        return (EntranceTagType) Enum.valueOf(EntranceTagType.class, str);
    }

    public EntranceTagType(String str, int i, int i2) {
        this.value = i2;
    }
}
