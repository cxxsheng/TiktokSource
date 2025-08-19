package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.db;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class DBFansGroupActiveColumn {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DBFansGroupActiveColumn[] $VALUES;
    public static final DBFansGroupActiveColumn COLUMN_ACTIVE_DAYS;
    public static final DBFansGroupActiveColumn COLUMN_EXT;
    public static final DBFansGroupActiveColumn COLUMN_GROUP_ID;
    public static final DBFansGroupActiveColumn COLUMN_INACTIVE_TIME;
    public static final DBFansGroupActiveColumn COLUMN_LAST_PULL_DATE;
    public static final DBFansGroupActiveColumn COLUMN_MEMBER_SEC_ID;
    public String key;
    public String type;

    public static EnumEntries<DBFansGroupActiveColumn> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getType() {
        return this.type;
    }

    public static DBFansGroupActiveColumn[] values() {
        return (DBFansGroupActiveColumn[]) $VALUES.clone();
    }

    static {
        DBFansGroupActiveColumn dBFansGroupActiveColumn = new DBFansGroupActiveColumn("COLUMN_GROUP_ID", 0, "GROUP_ID", "TEXT NOT NULL");
        COLUMN_GROUP_ID = dBFansGroupActiveColumn;
        DBFansGroupActiveColumn dBFansGroupActiveColumn2 = new DBFansGroupActiveColumn("COLUMN_MEMBER_SEC_ID", 1, "MEMBER_SEC_ID", "INTEGER NOT NULL");
        COLUMN_MEMBER_SEC_ID = dBFansGroupActiveColumn2;
        DBFansGroupActiveColumn dBFansGroupActiveColumn3 = new DBFansGroupActiveColumn("COLUMN_ACTIVE_DAYS", 2, "ACTIVE_DAYS", "INTEGER NOT NULL");
        COLUMN_ACTIVE_DAYS = dBFansGroupActiveColumn3;
        DBFansGroupActiveColumn dBFansGroupActiveColumn4 = new DBFansGroupActiveColumn("COLUMN_INACTIVE_TIME", 3, "INACTIVE_TIME", "INTEGER NOT NULL");
        COLUMN_INACTIVE_TIME = dBFansGroupActiveColumn4;
        DBFansGroupActiveColumn dBFansGroupActiveColumn5 = new DBFansGroupActiveColumn("COLUMN_LAST_PULL_DATE", 4, "LAST_PULL_DATE", "TEXT NOT NULL");
        COLUMN_LAST_PULL_DATE = dBFansGroupActiveColumn5;
        DBFansGroupActiveColumn dBFansGroupActiveColumn6 = new DBFansGroupActiveColumn("COLUMN_EXT", 5, "EXT", "TEXT");
        COLUMN_EXT = dBFansGroupActiveColumn6;
        DBFansGroupActiveColumn[] dBFansGroupActiveColumnArr = {dBFansGroupActiveColumn, dBFansGroupActiveColumn2, dBFansGroupActiveColumn3, dBFansGroupActiveColumn4, dBFansGroupActiveColumn5, dBFansGroupActiveColumn6};
        $VALUES = dBFansGroupActiveColumnArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dBFansGroupActiveColumnArr);
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public static DBFansGroupActiveColumn valueOf(String str) {
        return (DBFansGroupActiveColumn) Enum.valueOf(DBFansGroupActiveColumn.class, str);
    }

    public DBFansGroupActiveColumn(String str, int i, String str2, String str3) {
        this.key = str2;
        this.type = str3;
    }
}
