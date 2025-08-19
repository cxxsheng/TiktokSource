package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class GroupMemberTagColumn {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupMemberTagColumn[] $VALUES;
    public static final GroupMemberTagColumn COLUMN_EXT;
    public static final GroupMemberTagColumn COLUMN_GROUP_ID;
    public static final GroupMemberTagColumn COLUMN_GROUP_OWNER_SEC_ID;
    public static final GroupMemberTagColumn COLUMN_MEMBER_SEC_ID;
    public static final GroupMemberTagColumn COLUMN_TAG_CONTENT;
    public static final GroupMemberTagColumn COLUMN_TAG_TYPE;
    public static final GroupMemberTagColumn COLUMN_TAG_UPDATE_SERVER_TIME;
    public static final GroupMemberTagColumn COLUMN_TAG_UPDATE_TIME;
    public final String key;
    public final String type;

    public static EnumEntries<GroupMemberTagColumn> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getType() {
        return this.type;
    }

    public static GroupMemberTagColumn[] values() {
        return (GroupMemberTagColumn[]) $VALUES.clone();
    }

    static {
        GroupMemberTagColumn groupMemberTagColumn = new GroupMemberTagColumn("COLUMN_GROUP_ID", 0, "GROUP_ID", "TEXT NOT NULL");
        COLUMN_GROUP_ID = groupMemberTagColumn;
        GroupMemberTagColumn groupMemberTagColumn2 = new GroupMemberTagColumn("COLUMN_MEMBER_SEC_ID", 1, "MEMBER_SEC_ID", "INTEGER NOT NULL");
        COLUMN_MEMBER_SEC_ID = groupMemberTagColumn2;
        GroupMemberTagColumn groupMemberTagColumn3 = new GroupMemberTagColumn("COLUMN_TAG_TYPE", 2, "TAG_TYPE", "INTEGER NOT NULL");
        COLUMN_TAG_TYPE = groupMemberTagColumn3;
        GroupMemberTagColumn groupMemberTagColumn4 = new GroupMemberTagColumn("COLUMN_TAG_CONTENT", 3, "TAG_CONTENT", "TEXT");
        COLUMN_TAG_CONTENT = groupMemberTagColumn4;
        GroupMemberTagColumn groupMemberTagColumn5 = new GroupMemberTagColumn("COLUMN_EXT", 4, "EXT", "TEXT");
        COLUMN_EXT = groupMemberTagColumn5;
        GroupMemberTagColumn groupMemberTagColumn6 = new GroupMemberTagColumn("COLUMN_TAG_UPDATE_TIME", 5, "UPDATE_TIME", "INTEGER DEFAULT 0");
        COLUMN_TAG_UPDATE_TIME = groupMemberTagColumn6;
        GroupMemberTagColumn groupMemberTagColumn7 = new GroupMemberTagColumn("COLUMN_TAG_UPDATE_SERVER_TIME", 6, "UPDATE_SERVER_TIME", "INTEGER DEFAULT 0");
        COLUMN_TAG_UPDATE_SERVER_TIME = groupMemberTagColumn7;
        GroupMemberTagColumn groupMemberTagColumn8 = new GroupMemberTagColumn("COLUMN_GROUP_OWNER_SEC_ID", 7, "GROUP_OWNER_SEC_ID", "TEXT");
        COLUMN_GROUP_OWNER_SEC_ID = groupMemberTagColumn8;
        GroupMemberTagColumn[] groupMemberTagColumnArr = {groupMemberTagColumn, groupMemberTagColumn2, groupMemberTagColumn3, groupMemberTagColumn4, groupMemberTagColumn5, groupMemberTagColumn6, groupMemberTagColumn7, groupMemberTagColumn8};
        $VALUES = groupMemberTagColumnArr;
        $ENTRIES = EnumEntriesKt.enumEntries(groupMemberTagColumnArr);
    }

    public static GroupMemberTagColumn valueOf(String str) {
        return (GroupMemberTagColumn) Enum.valueOf(GroupMemberTagColumn.class, str);
    }

    public GroupMemberTagColumn(String str, int i, String str2, String str3) {
        this.key = str2;
        this.type = str3;
    }
}
