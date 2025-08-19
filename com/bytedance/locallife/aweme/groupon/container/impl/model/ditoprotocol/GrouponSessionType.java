package com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GrouponSessionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GrouponSessionType[] $VALUES;
    public static final GrouponSessionType CACHE;
    public static final GrouponSessionType MAIN;
    public static final GrouponSessionType REFRESH;
    public static final GrouponSessionType UPDATE;
    public final String value;

    public static EnumEntries<GrouponSessionType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GrouponSessionType[] values() {
        return (GrouponSessionType[]) $VALUES.clone();
    }

    static {
        GrouponSessionType grouponSessionType = new GrouponSessionType("MAIN", 0, "main");
        MAIN = grouponSessionType;
        GrouponSessionType grouponSessionType2 = new GrouponSessionType("REFRESH", 1, "refresh");
        REFRESH = grouponSessionType2;
        GrouponSessionType grouponSessionType3 = new GrouponSessionType("UPDATE", 2, "update");
        UPDATE = grouponSessionType3;
        GrouponSessionType grouponSessionType4 = new GrouponSessionType("CACHE", 3, "cache");
        CACHE = grouponSessionType4;
        GrouponSessionType[] grouponSessionTypeArr = {grouponSessionType, grouponSessionType2, grouponSessionType3, grouponSessionType4};
        $VALUES = grouponSessionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(grouponSessionTypeArr);
    }

    public static GrouponSessionType valueOf(String str) {
        return (GrouponSessionType) Enum.valueOf(GrouponSessionType.class, str);
    }

    public GrouponSessionType(String str, int i, String str2) {
        this.value = str2;
    }
}
