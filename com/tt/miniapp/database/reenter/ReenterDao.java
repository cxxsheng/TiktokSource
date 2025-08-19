package com.tt.miniapp.database.reenter;

import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.database.base.BaseDao;

/* loaded from: classes4.dex */
public class ReenterDao extends BaseDao {
    public static int com_tt_miniapp_database_reenter_ReenterDao_913962423_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(913962423);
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

    public synchronized void deleteExpired() {
        try {
            beginTrans();
            this.db.execSQL(String.format("delete from %s where lastTime<=?", "TB_REENTER"), new Object[]{Long.valueOf(System.currentTimeMillis() - 15552000000L)});
            commit();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.ree1.ree2", "delexp1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.i("ReenterDao", e.getMessage());
        }
    }

    public ReenterDao(SQLiteOpenHelper sQLiteOpenHelper) {
        super(sQLiteOpenHelper);
    }

    public synchronized void insertReenterEntity(ReenterEntity reenterEntity) {
        if (reenterEntity == null) {
            return;
        }
        try {
            beginTrans();
            SQLiteStatement sQLiteStatementCompileStatement = this.db.compileStatement("insert or replace into TB_REENTER(appID,isShow,lastTime,weekUsage)values(?,?,?,?)");
            sQLiteStatementCompileStatement.bindString(1, reenterEntity.appID);
            sQLiteStatementCompileStatement.bindLong(2, reenterEntity.isShow);
            sQLiteStatementCompileStatement.bindLong(3, reenterEntity.lastTime);
            sQLiteStatementCompileStatement.bindLong(4, reenterEntity.weekUsage);
            sQLiteStatementCompileStatement.executeInsert();
            commit();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.ree1.ree2", "insree1ent4", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ReenterDao", e);
        }
    }

    public synchronized ReenterEntity getReenterEntity(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ReenterEntity reenterEntity = new ReenterEntity();
        try {
            beginTrans();
            Cursor cursorQuery = this.db.query("TB_REENTER", null, "appId = ?", new String[]{str}, null, null, null);
            this.cursor = cursorQuery;
            if (cursorQuery.moveToNext()) {
                reenterEntity.appID = str;
                Cursor cursor = this.cursor;
                reenterEntity.isShow = cursor.getShort(com_tt_miniapp_database_reenter_ReenterDao_913962423_android_database_Cursor_getColumnIndex(cursor, "isShow"));
                Cursor cursor2 = this.cursor;
                reenterEntity.lastTime = cursor2.getLong(com_tt_miniapp_database_reenter_ReenterDao_913962423_android_database_Cursor_getColumnIndex(cursor2, "lastTime"));
                Cursor cursor3 = this.cursor;
                reenterEntity.weekUsage = cursor3.getShort(com_tt_miniapp_database_reenter_ReenterDao_913962423_android_database_Cursor_getColumnIndex(cursor3, "weekUsage"));
            }
            commit();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.ree1.ree2", "gree1ent4", "java/lang/Exception", ProfileManager.VERSION);
            closeCursor();
            this.db.close();
            BdpLogger.e("ReenterDao", e);
        }
        return reenterEntity;
    }
}
