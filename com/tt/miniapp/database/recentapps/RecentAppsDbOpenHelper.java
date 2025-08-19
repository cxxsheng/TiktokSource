package com.tt.miniapp.database.recentapps;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes43.dex */
public class RecentAppsDbOpenHelper extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        createTable(sQLiteDatabase);
    }

    public RecentAppsDbOpenHelper(Context context) {
        super(context, "DB_NAME_RECENT_APPS", (SQLiteDatabase.CursorFactory) null, 1);
    }

    private void createTable(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.execSQL(String.format("create table %s(appID text,appName text, ttid text,icon text,type integer,orientation integer,mark integer,minJssdk text,schema text,state integer,summary text,timestamp Long,UNIQUE(appID));", "TB_RECENT_APPS"));
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.rec14.rec161", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
            BdpLogger.e("RecentAppsDbOpenHelper", e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i > i2) {
            sQLiteDatabase.execSQL(String.format("drop table if exists %s;", "TB_RECENT_APPS"));
        }
    }
}
