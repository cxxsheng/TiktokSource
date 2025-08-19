package com.tt.miniapp.database.usagerecord;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes43.dex */
public class UsageRecordDbOpenHelper extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        createTable(sQLiteDatabase);
    }

    public UsageRecordDbOpenHelper(Context context) {
        super(context, "DB_NAME_USAGE_RECORD", (SQLiteDatabase.CursorFactory) null, 2);
    }

    private void createTable(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.execSQL(String.format("create table %s(_id integer primary key autoincrement,appID text,startTime long,duration long,scene text,subScene text);", "TB_USAGE_RECODR"));
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.usa.usa1", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
            BdpLogger.e("UsageRecordDbOpenHelper", e);
        }
    }

    private void updateScene(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.execSQL(String.format("create table %s(_id integer primary key autoincrement,appID text,startTime long,duration long,scene text,subScene text);", "TB_TEMP_USAGE_RECODR"));
            sQLiteDatabase.execSQL(String.format("insert into %s select * from %s;", "TB_TEMP_USAGE_RECODR", "TB_USAGE_RECODR"));
            sQLiteDatabase.execSQL(String.format("drop table if exists %s;", "TB_USAGE_RECODR"));
            sQLiteDatabase.execSQL(String.format("alter table %s rename to %s;", "TB_TEMP_USAGE_RECODR", "TB_USAGE_RECODR"));
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.usa.usa1", "usce", "android/database/SQLException", ProfileManager.VERSION);
            BdpLogger.e("UsageRecordDbOpenHelper", e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i < i2 && 2 == i2 && i == 1) {
            updateScene(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i > i2) {
            sQLiteDatabase.execSQL(String.format("drop table if exists %s;", "TB_USAGE_RECODR"));
            createTable(sQLiteDatabase);
        }
    }
}
