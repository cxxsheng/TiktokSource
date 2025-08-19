package com.bytedance.android.shopping.commentv3.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class TabTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabTypeEnum[] $VALUES;
    public static final TabTypeEnum TAB;
    public static final TabTypeEnum TAG;
    public final int type;

    public static EnumEntries<TabTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TabTypeEnum[] values() {
        return (TabTypeEnum[]) $VALUES.clone();
    }

    static {
        TabTypeEnum tabTypeEnum = new TabTypeEnum("TAB", 0, 1);
        TAB = tabTypeEnum;
        TabTypeEnum tabTypeEnum2 = new TabTypeEnum("TAG", 1, 2);
        TAG = tabTypeEnum2;
        TabTypeEnum[] tabTypeEnumArr = {tabTypeEnum, tabTypeEnum2};
        $VALUES = tabTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabTypeEnumArr);
    }

    public static TabTypeEnum valueOf(String str) {
        return (TabTypeEnum) Enum.valueOf(TabTypeEnum.class, str);
    }

    public TabTypeEnum(String str, int i, int i2) {
        this.type = i2;
    }
}
