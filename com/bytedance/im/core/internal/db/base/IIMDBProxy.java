package com.bytedance.im.core.internal.db.base;

import android.content.ContentValues;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;

/* loaded from: classes37.dex */
public interface IIMDBProxy {
    ISQLiteStatement compileStatement(String str);

    boolean delete(String str, String str2, String[] strArr);

    void endTransaction2(ISQLiteDatabase iSQLiteDatabase, String str, boolean z);

    boolean execSQL(String str);

    boolean execSQL(String str, String[] strArr);

    ISQLiteDatabase getDatabase();

    long insert(String str, String str2, ContentValues contentValues);

    boolean isInTransaction();

    void monitorDBException(ISQLiteStatement iSQLiteStatement, Throwable th);

    ICursor rawQuery(String str, String[] strArr);

    long replace(String str, String str2, ContentValues contentValues);

    long replaceWithCheckUid(String str, String str2, ContentValues contentValues, long j);

    ISQLiteDatabase startTransaction(String str);

    int update(String str, ContentValues contentValues, String str2, String[] strArr);
}
