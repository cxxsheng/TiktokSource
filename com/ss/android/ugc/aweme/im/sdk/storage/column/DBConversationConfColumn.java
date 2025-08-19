package com.ss.android.ugc.aweme.im.sdk.storage.column;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class DBConversationConfColumn {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DBConversationConfColumn[] $VALUES;
    public static final DBConversationConfColumn COLUMN_CONVERSATION_ID;
    public static final DBConversationConfColumn COLUMN_EXTRA;
    public static final DBConversationConfColumn COLUMN_LIST;
    public static final DBConversationConfColumn COLUMN_TYPE;
    public static final DBConversationConfColumn COLUMN_UPDATE_TIME;
    public String key;
    public String type;

    public static EnumEntries<DBConversationConfColumn> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getType() {
        return this.type;
    }

    public static DBConversationConfColumn[] values() {
        return (DBConversationConfColumn[]) $VALUES.clone();
    }

    static {
        DBConversationConfColumn dBConversationConfColumn = new DBConversationConfColumn("COLUMN_CONVERSATION_ID", 0, "CONVERSATION_ID", "TEXT NOT NULL");
        COLUMN_CONVERSATION_ID = dBConversationConfColumn;
        DBConversationConfColumn dBConversationConfColumn2 = new DBConversationConfColumn("COLUMN_TYPE", 1, "CONF_TYPE", "INTEGER NOT NULL");
        COLUMN_TYPE = dBConversationConfColumn2;
        DBConversationConfColumn dBConversationConfColumn3 = new DBConversationConfColumn("COLUMN_UPDATE_TIME", 2, "EXPIRE_TIME", "INTEGER");
        COLUMN_UPDATE_TIME = dBConversationConfColumn3;
        DBConversationConfColumn dBConversationConfColumn4 = new DBConversationConfColumn("COLUMN_LIST", 3, "CONF_DATA", "TEXT");
        COLUMN_LIST = dBConversationConfColumn4;
        DBConversationConfColumn dBConversationConfColumn5 = new DBConversationConfColumn("COLUMN_EXTRA", 4, "CONF_EXTRA", "TEXT");
        COLUMN_EXTRA = dBConversationConfColumn5;
        DBConversationConfColumn[] dBConversationConfColumnArr = {dBConversationConfColumn, dBConversationConfColumn2, dBConversationConfColumn3, dBConversationConfColumn4, dBConversationConfColumn5};
        $VALUES = dBConversationConfColumnArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dBConversationConfColumnArr);
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public static DBConversationConfColumn valueOf(String str) {
        return (DBConversationConfColumn) Enum.valueOf(DBConversationConfColumn.class, str);
    }

    public DBConversationConfColumn(String str, int i, String str2, String str3) {
        this.key = str2;
        this.type = str3;
    }
}
