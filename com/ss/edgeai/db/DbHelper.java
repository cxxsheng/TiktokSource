package com.ss.edgeai.db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* loaded from: classes3.dex */
public class DbHelper extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public DbHelper(Context context) {
        super(context, "edgeai.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS model (name TEXT NOT NULL PRIMARY KEY UNIQUE,model_path TEXT,model_version TEXT,model_checksum TEXT,last_update_check INTEGER NOT NULL DEFAULT 0,schema_protocol_version INTEGER NOT NULL DEFAULT 0,model_schema TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS portrait (uid TEXT NOT NULL,name TEXT NOT NULL,content TEXT,content_protocol INTEGER NOT NULL DEFAULT 0,last_update INTEGER NOT NULL DEFAULT 0,PRIMARY KEY (uid,name))");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS model");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS portrait");
        onCreate(sQLiteDatabase);
    }
}
