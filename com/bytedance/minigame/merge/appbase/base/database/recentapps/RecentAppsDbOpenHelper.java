package com.bytedance.minigame.merge.appbase.base.database.recentapps;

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
public final class RecentAppsDbOpenHelper extends SQLiteOpenHelper {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int i, int i2) {
        Intrinsics.checkNotNullParameter(db, "db");
    }

    public RecentAppsDbOpenHelper(Context context) {
        super(context, "DB_NAME_RECENT_APPS", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        createTable(db);
    }

    private final void createTable(SQLiteDatabase sQLiteDatabase) throws SQLException {
        String str = String.format("create table %s(appID text,appName text, ttid text,icon text,type integer,orientation integer,mark integer,minJssdk text,schema text,state integer,summary text,timestamp Long,UNIQUE(appID));", Arrays.copyOf(new Object[]{"TB_RECENT_APPS"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.dat1.rec14.rec161", "ctab1", "android/database/SQLException", ProfileManager.VERSION);
            AppBrandLogger.e("RecentAppsDbOpenHelper", e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase db, int i, int i2) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        if (i > i2) {
            String str = String.format("drop table if exists %s;", Arrays.copyOf(new Object[]{"TB_RECENT_APPS"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            db.execSQL(str);
        }
    }
}
