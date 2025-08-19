package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EntranceDisplayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntranceDisplayType[] $VALUES;
    public final int value;
    public static final EntranceDisplayType None = new EntranceDisplayType("None", 0, 0);
    public static final EntranceDisplayType StaticEntrance = new EntranceDisplayType("StaticEntrance", 1, 1);
    public static final EntranceDisplayType ProductEntrance = new EntranceDisplayType("ProductEntrance", 2, 2);
    public static final EntranceDisplayType PlanActivityEntrance = new EntranceDisplayType("PlanActivityEntrance", 3, 3);
    public static final EntranceDisplayType BigCardEntrance = new EntranceDisplayType("BigCardEntrance", 4, 4);
    public static final EntranceDisplayType BigCardBenefitEntrance = new EntranceDisplayType("BigCardBenefitEntrance", 5, 5);

    public static final /* synthetic */ EntranceDisplayType[] $values() {
        return new EntranceDisplayType[]{None, StaticEntrance, ProductEntrance, PlanActivityEntrance, BigCardEntrance, BigCardBenefitEntrance};
    }

    public static EnumEntries<EntranceDisplayType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntranceDisplayType[] values() {
        return (EntranceDisplayType[]) $VALUES.clone();
    }

    static {
        EntranceDisplayType[] entranceDisplayTypeArr$values = $values();
        $VALUES = entranceDisplayTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceDisplayTypeArr$values);
    }

    public static EntranceDisplayType valueOf(String str) {
        return (EntranceDisplayType) Enum.valueOf(EntranceDisplayType.class, str);
    }

    public EntranceDisplayType(String str, int i, int i2) {
        this.value = i2;
    }
}
