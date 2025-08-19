package com.bytedance.android.shopping.store.tabkit.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class TabDowngradeConfigType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabDowngradeConfigType[] $VALUES;
    public static final TabDowngradeConfigType CLOSE;
    public static final TabDowngradeConfigType NORMAL;
    public final int type;

    public static EnumEntries<TabDowngradeConfigType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TabDowngradeConfigType[] values() {
        return (TabDowngradeConfigType[]) $VALUES.clone();
    }

    static {
        TabDowngradeConfigType tabDowngradeConfigType = new TabDowngradeConfigType("NORMAL", 0, 0);
        NORMAL = tabDowngradeConfigType;
        TabDowngradeConfigType tabDowngradeConfigType2 = new TabDowngradeConfigType("CLOSE", 1, 1);
        CLOSE = tabDowngradeConfigType2;
        TabDowngradeConfigType[] tabDowngradeConfigTypeArr = {tabDowngradeConfigType, tabDowngradeConfigType2};
        $VALUES = tabDowngradeConfigTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabDowngradeConfigTypeArr);
    }

    public static TabDowngradeConfigType valueOf(String str) {
        return (TabDowngradeConfigType) Enum.valueOf(TabDowngradeConfigType.class, str);
    }

    public TabDowngradeConfigType(String str, int i, int i2) {
        this.type = i2;
    }
}
