package com.ss.android.ugc.aweme.im.sdk.storage.column;

/* loaded from: classes29.dex */
public enum DBImResCacheColumn {
    COLUMN_MD5("MD5", "TEXT NOT NULL"),
    COLUMN_TYPE("TYPE", "INTEGER NOT NULL"),
    COLUMN_CONTENT_JSON("CONTENT_JSON", "TEXT"),
    COLUMN_VIDEO_JSON("VIDEO_JSON", "TEXT"),
    COLUMN_CACHED_EXPIRE_TIME("EXPIRE_TIME", "INTEGER");

    public String key;
    public String type;

    DBImResCacheColumn(String str, String str2) {
        this.key = str;
        this.type = str2;
    }
}
