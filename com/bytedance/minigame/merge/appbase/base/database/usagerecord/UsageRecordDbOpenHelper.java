package com.bytedance.minigame.merge.appbase.base.database.usagerecord;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class UsageRecordDbOpenHelper extends SQLiteOpenHelper {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public UsageRecordDbOpenHelper(Context context) {
        super(context, "DB_NAME_USAGE_RECORD", (SQLiteDatabase.CursorFactory) null, 2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        createTable(db);
    }

    private final void createTable(SQLiteDatabase sQLiteDatabase) throws SQLException {
        String str = String.format("create table %s(_id integer primary key autoincrement,appID text,startTime long,duration long,scene text,subScene text);", Arrays.copyOf(new Object[]{"TB_USAGE_RECODR"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.dat1.usa.usa1", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
            AppBrandLogger.e("UsageRecordDbOpenHelper", e);
        }
    }

    private final void updateScene(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            String str = String.format("create table %s(_id integer primary key autoincrement,appID text,startTime long,duration long,scene text,subScene text);", Arrays.copyOf(new Object[]{"TB_TEMP_USAGE_RECODR"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sQLiteDatabase.execSQL(str);
            String str2 = String.format("insert into %s select * from %s;", Arrays.copyOf(new Object[]{"TB_TEMP_USAGE_RECODR", "TB_USAGE_RECODR"}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sQLiteDatabase.execSQL(str2);
            String str3 = String.format("drop table if exists %s;", Arrays.copyOf(new Object[]{"TB_USAGE_RECODR"}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            sQLiteDatabase.execSQL(str3);
            String str4 = String.format("alter table %s rename to %s;", Arrays.copyOf(new Object[]{"TB_TEMP_USAGE_RECODR", "TB_USAGE_RECODR"}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            sQLiteDatabase.execSQL(str4);
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.dat1.usa.usa1", "usce", "android/database/SQLException", ProfileManager.VERSION);
            AppBrandLogger.e("UsageRecordDbOpenHelper", e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int i, int i2) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        if (i < i2 && 2 == i2 && i == 1) {
            updateScene(db);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase db, int i, int i2) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        if (i > i2) {
            String str = String.format("drop table if exists %s;", Arrays.copyOf(new Object[]{"TB_USAGE_RECODR"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            db.execSQL(str);
            createTable(db);
        }
    }
}
