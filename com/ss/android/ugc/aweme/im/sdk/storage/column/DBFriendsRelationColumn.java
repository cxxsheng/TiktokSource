package com.ss.android.ugc.aweme.im.sdk.storage.column;

/* loaded from: classes37.dex */
public enum DBFriendsRelationColumn {
    COLUMN_SEC_UID("SEC_UID", "TEXT PRIMARY KEY NOT NULL"),
    COLUMN_RELATION_TYPE("RELATION_TYPE", "INTEGER");

    public String key;
    public String type;

    DBFriendsRelationColumn(String str, String str2) {
        this.key = str;
        this.type = str2;
    }
}
