package com.ss.android.ugc.aweme.im.sdk.group.tag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class GroupMemberTagColumn {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GroupMemberTagColumn[] $VALUES;
    public static final GroupMemberTagColumn COLUMN_CONVERSATION_ID;
    public static final GroupMemberTagColumn COLUMN_MEMBER_SEC_UID;
    public static final GroupMemberTagColumn COLUMN_TAG_KEY;
    public static final GroupMemberTagColumn COLUMN_TAG_LEVEL;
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
        GroupMemberTagColumn groupMemberTagColumn = new GroupMemberTagColumn("COLUMN_CONVERSATION_ID", 0, "CONVERSATION_ID", "TEXT NOT NULL");
        COLUMN_CONVERSATION_ID = groupMemberTagColumn;
        GroupMemberTagColumn groupMemberTagColumn2 = new GroupMemberTagColumn("COLUMN_MEMBER_SEC_UID", 1, "MEMBER_SEC_UID", "TEXT NOT NULL");
        COLUMN_MEMBER_SEC_UID = groupMemberTagColumn2;
        GroupMemberTagColumn groupMemberTagColumn3 = new GroupMemberTagColumn("COLUMN_TAG_KEY", 2, "TAG_KEY", "TEXT NOT NULL");
        COLUMN_TAG_KEY = groupMemberTagColumn3;
        GroupMemberTagColumn groupMemberTagColumn4 = new GroupMemberTagColumn("COLUMN_TAG_LEVEL", 3, "TAG_LEVEL", "TEXT");
        COLUMN_TAG_LEVEL = groupMemberTagColumn4;
        GroupMemberTagColumn[] groupMemberTagColumnArr = {groupMemberTagColumn, groupMemberTagColumn2, groupMemberTagColumn3, groupMemberTagColumn4};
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
