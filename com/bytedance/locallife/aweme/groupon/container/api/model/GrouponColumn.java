package com.bytedance.locallife.aweme.groupon.container.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class GrouponColumn {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GrouponColumn[] $VALUES;
    public static final GrouponColumn DUAL;
    public static final GrouponColumn FULL;
    public final int value;

    public static EnumEntries<GrouponColumn> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GrouponColumn[] values() {
        return (GrouponColumn[]) $VALUES.clone();
    }

    static {
        GrouponColumn grouponColumn = new GrouponColumn("FULL", 0, 1);
        FULL = grouponColumn;
        GrouponColumn grouponColumn2 = new GrouponColumn("DUAL", 1, 2);
        DUAL = grouponColumn2;
        GrouponColumn[] grouponColumnArr = {grouponColumn, grouponColumn2};
        $VALUES = grouponColumnArr;
        $ENTRIES = EnumEntriesKt.enumEntries(grouponColumnArr);
    }

    public static GrouponColumn valueOf(String str) {
        return (GrouponColumn) Enum.valueOf(GrouponColumn.class, str);
    }

    public GrouponColumn(String str, int i, int i2) {
        this.value = i2;
    }
}
