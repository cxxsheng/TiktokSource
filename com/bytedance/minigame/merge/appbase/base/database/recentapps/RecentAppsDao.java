package com.bytedance.minigame.merge.appbase.base.database.recentapps;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.database.BaseDao;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.entity.AppLaunchInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RecentAppsDao extends BaseDao {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* renamed from: com_bytedance_minigame_merge_appbase_base_database_recentapps_RecentAppsDao_-1331306506_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m601x57879de9(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1331306506);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final synchronized void clearRecentApp() {
        try {
            try {
                beginTrans();
                String str = String.format("delete from %s", Arrays.copyOf(new Object[]{"TB_RECENT_APPS"}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                SQLiteDatabase sQLiteDatabase = this.db;
                Intrinsics.checkNotNull(sQLiteDatabase);
                sQLiteDatabase.execSQL(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.dat1.rec14.rec20", "clerec5app", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("RecentAppsDao", e);
            }
        } finally {
            commit();
        }
    }

    public final synchronized List<AppLaunchInfo> getRecentApps() {
        ArrayList arrayList;
        SQLiteDatabase sQLiteDatabase;
        boolean z;
        arrayList = new ArrayList();
        try {
            try {
                this.db = getHelper().getReadableDatabase();
                String str = String.format("select * from %s ORDER BY %s DESC", Arrays.copyOf(new Object[]{"TB_RECENT_APPS", "timestamp"}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                SQLiteDatabase sQLiteDatabase2 = this.db;
                Cursor cursorRawQuery = null;
                if (sQLiteDatabase2 != null) {
                    cursorRawQuery = sQLiteDatabase2.rawQuery(str, null);
                }
                this.cursor = cursorRawQuery;
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        AppLaunchInfo appLaunchInfo = new AppLaunchInfo();
                        appLaunchInfo.appId = cursorRawQuery.getString(m601x57879de9(cursorRawQuery, "appID"));
                        appLaunchInfo.appName = cursorRawQuery.getString(m601x57879de9(cursorRawQuery, "appName"));
                        appLaunchInfo.ttid = cursorRawQuery.getString(m601x57879de9(cursorRawQuery, "ttid"));
                        appLaunchInfo.icon = cursorRawQuery.getString(m601x57879de9(cursorRawQuery, "icon"));
                        appLaunchInfo.type = cursorRawQuery.getInt(m601x57879de9(cursorRawQuery, "type"));
                        appLaunchInfo.orientation = cursorRawQuery.getInt(m601x57879de9(cursorRawQuery, "orientation"));
                        appLaunchInfo.mark = cursorRawQuery.getInt(m601x57879de9(cursorRawQuery, "mark"));
                        appLaunchInfo.minJssdk = cursorRawQuery.getString(m601x57879de9(cursorRawQuery, "minJssdk"));
                        appLaunchInfo.schema = cursorRawQuery.getString(m601x57879de9(cursorRawQuery, "schema"));
                        appLaunchInfo.state = cursorRawQuery.getInt(m601x57879de9(cursorRawQuery, "state"));
                        appLaunchInfo.summary = cursorRawQuery.getString(m601x57879de9(cursorRawQuery, "summary"));
                        appLaunchInfo.timestamp = cursorRawQuery.getLong(m601x57879de9(cursorRawQuery, "timestamp"));
                        int i = appLaunchInfo.type;
                        if (i != 2 && i != 7) {
                            z = false;
                        } else {
                            z = true;
                        }
                        appLaunchInfo.isGame = z;
                        arrayList.add(appLaunchInfo);
                    }
                }
                closeCursor();
                sQLiteDatabase = this.db;
                Intrinsics.checkNotNull(sQLiteDatabase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.dat1.rec14.rec20", "grec5app9", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("RecentAppsDao", e);
                closeCursor();
                sQLiteDatabase = this.db;
                Intrinsics.checkNotNull(sQLiteDatabase);
            }
            sQLiteDatabase.close();
        } catch (Throwable th) {
            closeCursor();
            SQLiteDatabase sQLiteDatabase3 = this.db;
            Intrinsics.checkNotNull(sQLiteDatabase3);
            sQLiteDatabase3.close();
            throw th;
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentAppsDao(SQLiteOpenHelper sQLiteOpenHelper) {
        super(sQLiteOpenHelper);
        Intrinsics.checkNotNull(sQLiteOpenHelper);
    }

    public final synchronized void removeRecentApp(String str) {
        try {
            try {
                beginTrans();
                String str2 = String.format("delete from %s where appID = '%s'", Arrays.copyOf(new Object[]{"TB_RECENT_APPS", str}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                SQLiteDatabase sQLiteDatabase = this.db;
                Intrinsics.checkNotNull(sQLiteDatabase);
                sQLiteDatabase.execSQL(str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.dat1.rec14.rec20", "remrec5app", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("RecentAppsDao", e);
            }
        } finally {
        }
    }

    public final synchronized void addAllData(List<? extends AppLaunchInfo> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    try {
                        beginTrans();
                        SQLiteDatabase sQLiteDatabase = this.db;
                        Intrinsics.checkNotNull(sQLiteDatabase);
                        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("replace into TB_RECENT_APPS(appID,appName,ttid,icon,type,orientation,mark,minJssdk,schema,state,summary,timestamp)values(?,?,?,?,?,?,?,?,?,?,?,?)");
                        for (AppLaunchInfo appLaunchInfo : list) {
                            sQLiteStatementCompileStatement.bindString(1, appLaunchInfo.appId);
                            sQLiteStatementCompileStatement.bindString(2, appLaunchInfo.appName);
                            sQLiteStatementCompileStatement.bindString(3, appLaunchInfo.ttid);
                            sQLiteStatementCompileStatement.bindString(4, appLaunchInfo.icon);
                            sQLiteStatementCompileStatement.bindLong(5, appLaunchInfo.type);
                            sQLiteStatementCompileStatement.bindLong(6, appLaunchInfo.orientation);
                            sQLiteStatementCompileStatement.bindLong(7, appLaunchInfo.mark);
                            sQLiteStatementCompileStatement.bindString(8, appLaunchInfo.minJssdk);
                            sQLiteStatementCompileStatement.bindString(9, appLaunchInfo.schema);
                            sQLiteStatementCompileStatement.bindLong(10, appLaunchInfo.state);
                            sQLiteStatementCompileStatement.bindString(11, appLaunchInfo.summary);
                            sQLiteStatementCompileStatement.bindLong(12, appLaunchInfo.timestamp);
                            sQLiteStatementCompileStatement.executeInsert();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("data size is ");
                        sb.append(list.size());
                        AppBrandLogger.d("RecentAppsDao", StringBuilderCache.release(sb));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.dat1.rec14.rec20", "aald", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("RecentAppsDao", e);
                    }
                    return;
                }
            } finally {
                commit();
            }
        }
        AppBrandLogger.d("RecentAppsDao", "no data to add");
    }

    public final synchronized void addRecentApp(AppLaunchInfo appLaunchInfo) {
        beginTrans();
        ContentValues contentValues = new ContentValues();
        if (appLaunchInfo != null) {
            contentValues.put("appID", appLaunchInfo.appId);
            contentValues.put("appName", appLaunchInfo.appName);
            contentValues.put("ttid", appLaunchInfo.ttid);
            contentValues.put("icon", appLaunchInfo.icon);
            contentValues.put("type", Integer.valueOf(appLaunchInfo.type));
            contentValues.put("orientation", Integer.valueOf(appLaunchInfo.orientation));
            contentValues.put("mark", Integer.valueOf(appLaunchInfo.mark));
            contentValues.put("minJssdk", appLaunchInfo.minJssdk);
            contentValues.put("schema", appLaunchInfo.schema);
            contentValues.put("state", Integer.valueOf(appLaunchInfo.state));
            contentValues.put("summary", appLaunchInfo.summary);
            contentValues.put("timestamp", Long.valueOf(appLaunchInfo.timestamp));
            AppBrandLogger.d("RecentAppsDao", "appId:", appLaunchInfo.appId, "appName:", appLaunchInfo.appName);
        }
        SQLiteDatabase sQLiteDatabase = this.db;
        Intrinsics.checkNotNull(sQLiteDatabase);
        sQLiteDatabase.replace("TB_RECENT_APPS", null, contentValues);
        commit();
    }
}
