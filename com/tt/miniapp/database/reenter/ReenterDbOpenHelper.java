package com.tt.miniapp.database.reenter;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes43.dex */
public class ReenterDbOpenHelper extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        createTable(sQLiteDatabase);
    }

    public ReenterDbOpenHelper(Context context) {
        super(context, "DB_NAME_REENTER", (SQLiteDatabase.CursorFactory) null, 1);
    }

    private void createTable(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.execSQL(String.format("create table %s(_id integer primary key autoincrement,appID text,isShow short,lastTime long,weekUsage int,UNIQUE(appID));", "TB_REENTER"));
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.ree1.ree4", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
            BdpLogger.e("ReenterDbOpenHelper", e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < i2 && 1 == i2) {
            BdpLogger.i("ReenterDbOpenHelper", "upgrade");
        }
    }
}
