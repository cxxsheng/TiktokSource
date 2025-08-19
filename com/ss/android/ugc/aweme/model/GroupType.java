package com.ss.android.ugc.aweme.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class GroupType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupType[] $VALUES;
    public static final GroupType CUSTOM_GROUP;
    public static final GroupType Dynamic;
    public static final GroupType ORDER_GROUP;
    public static final GroupType SYSTEM_GROUP;
    public final int value;

    public static EnumEntries<GroupType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GroupType[] values() {
        return (GroupType[]) $VALUES.clone();
    }

    static {
        GroupType groupType = new GroupType("SYSTEM_GROUP", 0, 1);
        SYSTEM_GROUP = groupType;
        GroupType groupType2 = new GroupType("CUSTOM_GROUP", 1, 2);
        CUSTOM_GROUP = groupType2;
        GroupType groupType3 = new GroupType("ORDER_GROUP", 2, 3);
        ORDER_GROUP = groupType3;
        GroupType groupType4 = new GroupType("Dynamic", 3, 4);
        Dynamic = groupType4;
        GroupType[] groupTypeArr = {groupType, groupType2, groupType3, groupType4};
        $VALUES = groupTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupTypeArr);
    }

    public static GroupType valueOf(String str) {
        return (GroupType) Enum.valueOf(GroupType.class, str);
    }

    public GroupType(String str, int i, int i2) {
        this.value = i2;
    }
}
