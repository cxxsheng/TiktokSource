package com.bytedance.minigame.merge.appbase.base.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public class BaseDao {
    public Cursor cursor;
    public SQLiteDatabase db;
    public final SQLiteOpenHelper helper;

    public final SQLiteOpenHelper getHelper() {
        return this.helper;
    }

    public final void beginTrans() {
        SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
        this.db = writableDatabase;
        if (writableDatabase != null) {
            writableDatabase.beginTransaction();
        }
    }

    public final void closeCursor() {
        Cursor cursor = this.cursor;
        if (cursor != null) {
            Intrinsics.checkNotNull(cursor);
            cursor.close();
            this.cursor = null;
        }
    }

    public final void commit() {
        SQLiteDatabase sQLiteDatabase = this.db;
        Intrinsics.checkNotNull(sQLiteDatabase);
        sQLiteDatabase.setTransactionSuccessful();
        SQLiteDatabase sQLiteDatabase2 = this.db;
        Intrinsics.checkNotNull(sQLiteDatabase2);
        sQLiteDatabase2.endTransaction();
        SQLiteDatabase sQLiteDatabase3 = this.db;
        Intrinsics.checkNotNull(sQLiteDatabase3);
        sQLiteDatabase3.close();
    }

    public BaseDao(SQLiteOpenHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
    }
}
