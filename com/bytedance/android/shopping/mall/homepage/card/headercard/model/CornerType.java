package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class CornerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CornerType[] $VALUES;
    public static final CornerType DOT = new CornerType("DOT", 0, "dot");
    public static final CornerType TEXT = new CornerType("TEXT", 1, "text");
    public final String value;

    public static final /* synthetic */ CornerType[] $values() {
        return new CornerType[]{DOT, TEXT};
    }

    public static EnumEntries<CornerType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CornerType[] values() {
        return (CornerType[]) $VALUES.clone();
    }

    static {
        CornerType[] cornerTypeArr$values = $values();
        $VALUES = cornerTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cornerTypeArr$values);
    }

    public static CornerType valueOf(String str) {
        return (CornerType) Enum.valueOf(CornerType.class, str);
    }

    public CornerType(String str, int i, String str2) {
        this.value = str2;
    }
}
