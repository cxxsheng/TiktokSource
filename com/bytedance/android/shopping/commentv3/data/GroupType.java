package com.bytedance.android.shopping.commentv3.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class GroupType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupType[] $VALUES;
    public static final GroupType CONTENT;
    public static final GroupType TAB;
    public final String type;

    public static EnumEntries<GroupType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static GroupType[] values() {
        return (GroupType[]) $VALUES.clone();
    }

    static {
        GroupType groupType = new GroupType("TAB", 0, "commentTabGroup");
        TAB = groupType;
        GroupType groupType2 = new GroupType("CONTENT", 1, "commentContentGroup");
        CONTENT = groupType2;
        GroupType[] groupTypeArr = {groupType, groupType2};
        $VALUES = groupTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupTypeArr);
    }

    public static GroupType valueOf(String str) {
        return (GroupType) Enum.valueOf(GroupType.class, str);
    }

    public GroupType(String str, int i, String str2) {
        this.type = str2;
    }
}
