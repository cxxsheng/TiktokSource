package com.ss.android.ugc.aweme.notification.session.storage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class GeneralNoticeColumn {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralNoticeColumn[] $VALUES;
    public static final GeneralNoticeColumn COLUMN_C_TIME;
    public static final GeneralNoticeColumn COLUMN_GROUP_ID;
    public static final GeneralNoticeColumn COLUMN_HIGHLIGHT;
    public static final GeneralNoticeColumn COLUMN_ICON;
    public static final GeneralNoticeColumn COLUMN_NAME;
    public static final GeneralNoticeColumn COLUMN_NID;
    public static final GeneralNoticeColumn COLUMN_SCHEMA;
    public static final GeneralNoticeColumn COLUMN_SHOW_CONTENT;
    public final String key;
    public final String type;

    public static EnumEntries<GeneralNoticeColumn> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getType() {
        return this.type;
    }

    public static GeneralNoticeColumn[] values() {
        return (GeneralNoticeColumn[]) $VALUES.clone();
    }

    static {
        GeneralNoticeColumn generalNoticeColumn = new GeneralNoticeColumn("COLUMN_GROUP_ID", 0, "GROUP_ID", "TEXT PRIMARY KEY NOT NULL");
        COLUMN_GROUP_ID = generalNoticeColumn;
        GeneralNoticeColumn generalNoticeColumn2 = new GeneralNoticeColumn("COLUMN_NID", 1, "NID", "TEXT NOT NULL");
        COLUMN_NID = generalNoticeColumn2;
        GeneralNoticeColumn generalNoticeColumn3 = new GeneralNoticeColumn("COLUMN_C_TIME", 2, "C_TIME", "TEXT NOT NULL");
        COLUMN_C_TIME = generalNoticeColumn3;
        GeneralNoticeColumn generalNoticeColumn4 = new GeneralNoticeColumn("COLUMN_SHOW_CONTENT", 3, "S_CONTENT", "TEXT NOT NULL");
        COLUMN_SHOW_CONTENT = generalNoticeColumn4;
        GeneralNoticeColumn generalNoticeColumn5 = new GeneralNoticeColumn("COLUMN_NAME", 4, "NAME", "TEXT");
        COLUMN_NAME = generalNoticeColumn5;
        GeneralNoticeColumn generalNoticeColumn6 = new GeneralNoticeColumn("COLUMN_ICON", 5, "ICON", "TEXT");
        COLUMN_ICON = generalNoticeColumn6;
        GeneralNoticeColumn generalNoticeColumn7 = new GeneralNoticeColumn("COLUMN_HIGHLIGHT", 6, "HIGHLIGHT", "TEXT");
        COLUMN_HIGHLIGHT = generalNoticeColumn7;
        GeneralNoticeColumn generalNoticeColumn8 = new GeneralNoticeColumn("COLUMN_SCHEMA", 7, "SCHEMA", "TEXT");
        COLUMN_SCHEMA = generalNoticeColumn8;
        GeneralNoticeColumn[] generalNoticeColumnArr = {generalNoticeColumn, generalNoticeColumn2, generalNoticeColumn3, generalNoticeColumn4, generalNoticeColumn5, generalNoticeColumn6, generalNoticeColumn7, generalNoticeColumn8};
        $VALUES = generalNoticeColumnArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalNoticeColumnArr);
    }

    public static GeneralNoticeColumn valueOf(String str) {
        return (GeneralNoticeColumn) Enum.valueOf(GeneralNoticeColumn.class, str);
    }

    public GeneralNoticeColumn(String str, int i, String str2, String str3) {
        this.key = str2;
        this.type = str3;
    }
}
