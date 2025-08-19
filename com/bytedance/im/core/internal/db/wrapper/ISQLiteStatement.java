package com.bytedance.im.core.internal.db.wrapper;

/* loaded from: classes37.dex */
public interface ISQLiteStatement {
    void bindBlob(int i, byte[] bArr);

    void bindLong(int i, long j);

    void bindString(int i, String str);

    void clearBindings();

    void close();

    long executeInsert();

    int executeUpdateDelete();
}
