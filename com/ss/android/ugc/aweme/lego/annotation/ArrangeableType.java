package com.ss.android.ugc.aweme.lego.annotation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ArrangeableType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ArrangeableType[] $VALUES;
    public static final ArrangeableType ALL = new ArrangeableType("ALL", 0);
    public static final ArrangeableType APPLICATION = new ArrangeableType("APPLICATION", 1);

    public static final /* synthetic */ ArrangeableType[] $values() {
        return new ArrangeableType[]{ALL, APPLICATION};
    }

    public static EnumEntries<ArrangeableType> getEntries() {
        return $ENTRIES;
    }

    public static ArrangeableType[] values() {
        return (ArrangeableType[]) $VALUES.clone();
    }

    static {
        ArrangeableType[] arrangeableTypeArr$values = $values();
        $VALUES = arrangeableTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(arrangeableTypeArr$values);
    }

    public static ArrangeableType valueOf(String str) {
        return (ArrangeableType) Enum.valueOf(ArrangeableType.class, str);
    }

    public ArrangeableType(String str, int i) {
    }
}
