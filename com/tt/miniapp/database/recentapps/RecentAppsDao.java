package com.tt.miniapp.database.recentapps;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.database.base.BaseDao;
import com.tt.miniapphost.entity.AppLaunchInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class RecentAppsDao extends BaseDao {
    public static int com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(2018037702);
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

    public synchronized void clearRecentApp() {
        try {
            try {
                beginTrans();
                this.db.execSQL(String.format("delete from %s", "TB_RECENT_APPS"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.dat1.rec14.rec20", "clerec5app", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("RecentAppsDao", e);
            }
        } finally {
        }
    }

    public synchronized List<AppLaunchInfo> getRecentApps() {
        ArrayList arrayList;
        SQLiteDatabase sQLiteDatabase;
        boolean z;
        arrayList = new ArrayList();
        try {
            try {
                this.db = this.helper.getReadableDatabase();
                this.cursor = this.db.rawQuery(String.format("select * from %s ORDER BY %s DESC", "TB_RECENT_APPS", "timestamp"), null);
                while (this.cursor.moveToNext()) {
                    AppLaunchInfo appLaunchInfo = new AppLaunchInfo();
                    Cursor cursor = this.cursor;
                    appLaunchInfo.appId = cursor.getString(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor, "appID"));
                    Cursor cursor2 = this.cursor;
                    appLaunchInfo.appName = cursor2.getString(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor2, "appName"));
                    Cursor cursor3 = this.cursor;
                    appLaunchInfo.ttid = cursor3.getString(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor3, "ttid"));
                    Cursor cursor4 = this.cursor;
                    appLaunchInfo.icon = cursor4.getString(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor4, "icon"));
                    Cursor cursor5 = this.cursor;
                    appLaunchInfo.type = cursor5.getInt(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor5, "type"));
                    Cursor cursor6 = this.cursor;
                    appLaunchInfo.orientation = cursor6.getInt(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor6, "orientation"));
                    Cursor cursor7 = this.cursor;
                    appLaunchInfo.mark = cursor7.getInt(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor7, "mark"));
                    Cursor cursor8 = this.cursor;
                    appLaunchInfo.minJssdk = cursor8.getString(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor8, "minJssdk"));
                    Cursor cursor9 = this.cursor;
                    appLaunchInfo.schema = cursor9.getString(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor9, "schema"));
                    Cursor cursor10 = this.cursor;
                    appLaunchInfo.state = cursor10.getInt(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor10, "state"));
                    Cursor cursor11 = this.cursor;
                    appLaunchInfo.summary = cursor11.getString(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor11, "summary"));
                    Cursor cursor12 = this.cursor;
                    appLaunchInfo.timestamp = cursor12.getLong(com_tt_miniapp_database_recentapps_RecentAppsDao_2018037702_android_database_Cursor_getColumnIndex(cursor12, "timestamp"));
                    if (appLaunchInfo.type == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    appLaunchInfo.isGame = z;
                    arrayList.add(appLaunchInfo);
                }
                closeCursor();
                sQLiteDatabase = this.db;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.dat1.rec14.rec20", "grec5app9", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("RecentAppsDao", e);
                closeCursor();
                sQLiteDatabase = this.db;
            }
            sQLiteDatabase.close();
        } catch (Throwable th) {
            closeCursor();
            this.db.close();
            throw th;
        }
        return arrayList;
    }

    public RecentAppsDao(SQLiteOpenHelper sQLiteOpenHelper) {
        super(sQLiteOpenHelper);
    }

    public synchronized void removeRecentApp(String str) {
        try {
            try {
                beginTrans();
                this.db.execSQL(String.format("delete from %s where appID = '%s'", "TB_RECENT_APPS", str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.dat1.rec14.rec20", "remrec5app", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("RecentAppsDao", e);
            }
        } finally {
        }
    }

    public synchronized void addAllData(List<AppLaunchInfo> list) {
        if (list != null) {
            if (list.size() != 0) {
                try {
                    try {
                        beginTrans();
                        SQLiteStatement sQLiteStatementCompileStatement = this.db.compileStatement("replace into TB_RECENT_APPS(appID,appName,ttid,icon,type,orientation,mark,minJssdk,schema,state,summary,timestamp)values(?,?,?,?,?,?,?,?,?,?,?,?)");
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
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("data size is ");
                            sb.append(list.size());
                            BdpLogger.d("RecentAppsDao", StringBuilderCache.release(sb));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.dat1.rec14.rec20", "aald", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("RecentAppsDao", e);
                    }
                    return;
                } finally {
                    commit();
                }
            }
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("RecentAppsDao", "no data to add");
        }
    }

    public synchronized void addRecentApp(AppLaunchInfo appLaunchInfo) {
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
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("RecentAppsDao", "appId:", appLaunchInfo.appId, "appName:", appLaunchInfo.appName);
            }
        }
        this.db.replace("TB_RECENT_APPS", null, contentValues);
        commit();
    }
}
