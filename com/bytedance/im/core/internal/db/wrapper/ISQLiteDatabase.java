package com.bytedance.im.core.internal.db.wrapper;

import android.content.ContentValues;
import com.bytedance.im.core.db.wrapper.ICursor;

/* loaded from: classes37.dex */
public interface ISQLiteDatabase {
    long S1(String str, String str2, ContentValues contentValues);

    void beginTransaction();

    void beginTransactionNonExclusive();

    void close();

    ISQLiteStatement compileStatement(String str);

    int delete(String str, String str2, String[] strArr);

    void endTransaction();

    void execSQL(String str);

    void execSQL(String str, Object[] objArr);

    String getDatabaseName();

    String getPath();

    int getVersion();

    boolean inTransaction();

    boolean isOpen();

    void isWriteAheadLoggingEnabled();

    long p(String str, String str2, ContentValues contentValues);

    ICursor rawQuery(String str, String[] strArr);

    void setTransactionSuccessful();

    int update(String str, ContentValues contentValues, String str2, String[] strArr);
}
