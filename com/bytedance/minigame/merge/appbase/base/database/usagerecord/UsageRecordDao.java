package com.bytedance.minigame.merge.appbase.base.database.usagerecord;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.minigame.merge.appbase.base.database.BaseDao;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class UsageRecordDao extends BaseDao {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* renamed from: com_bytedance_minigame_merge_appbase_base_database_usagerecord_UsageRecordDao_-1330565663_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m602xd7972433(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1330565663);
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

    public final void deleteExpiredUsageRecordInfos() throws SQLException {
        beginTrans();
        String str = String.format("delete from %s where startTime<=?", Arrays.copyOf(new Object[]{"TB_USAGE_RECODR"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SQLiteDatabase sQLiteDatabase = this.db;
        Intrinsics.checkNotNull(sQLiteDatabase);
        sQLiteDatabase.execSQL(str, new Object[]{Long.valueOf(System.currentTimeMillis() - 172800000)});
        commit();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsageRecordDao(SQLiteOpenHelper sQLiteOpenHelper) {
        super(sQLiteOpenHelper);
        Intrinsics.checkNotNull(sQLiteOpenHelper);
    }

    public final void insert(UsageRecordInfo usageRecordInfo) {
        beginTrans();
        ContentValues contentValues = new ContentValues();
        if (usageRecordInfo != null) {
            contentValues.put("appID", usageRecordInfo.getAppID());
            contentValues.put("startTime", Long.valueOf(usageRecordInfo.getStartTime()));
            contentValues.put("duration", Long.valueOf(usageRecordInfo.getDuration()));
            contentValues.put(Scene.SCENE_SERVICE, usageRecordInfo.getScene());
            contentValues.put("subScene", usageRecordInfo.getSubScene());
        }
        SQLiteDatabase sQLiteDatabase = this.db;
        Intrinsics.checkNotNull(sQLiteDatabase);
        sQLiteDatabase.insert("TB_USAGE_RECODR", null, contentValues);
        commit();
    }

    public final List<UsageRecordInfo> getAvailUsageRecordInfoList(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            try {
                try {
                    this.db = getHelper().getReadableDatabase();
                    String str = String.format("select appID,startTime,duration,scene,subScene from %s where startTime>?", Arrays.copyOf(new Object[]{"TB_USAGE_RECODR"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    SQLiteDatabase sQLiteDatabase = this.db;
                    Intrinsics.checkNotNull(sQLiteDatabase);
                    Cursor cursorRawQuery = sQLiteDatabase.rawQuery(str, new String[]{String.valueOf(System.currentTimeMillis() - 172800000)});
                    if (cursorRawQuery != null) {
                        while (cursorRawQuery.moveToNext()) {
                            String appID = cursorRawQuery.getString(m602xd7972433(cursorRawQuery, "appID"));
                            if (list.contains(appID)) {
                                UsageRecordInfo usageRecordInfo = new UsageRecordInfo();
                                Intrinsics.checkNotNullExpressionValue(appID, "appID");
                                usageRecordInfo.setAppID(appID);
                                usageRecordInfo.setStartTime(cursorRawQuery.getLong(m602xd7972433(cursorRawQuery, "startTime")));
                                usageRecordInfo.setDuration(cursorRawQuery.getLong(m602xd7972433(cursorRawQuery, "duration")));
                                String string = cursorRawQuery.getString(m602xd7972433(cursorRawQuery, Scene.SCENE_SERVICE));
                                Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(cursor.getColumnIndex(\"scene\"))");
                                usageRecordInfo.setScene(string);
                                String string2 = cursorRawQuery.getString(m602xd7972433(cursorRawQuery, "subScene"));
                                Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(cursor.…tColumnIndex(\"subScene\"))");
                                usageRecordInfo.setSubScene(string2);
                                arrayList.add(usageRecordInfo);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.dat1.usa.usa3", "gava3usarecili", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("UsageRecordDao", e);
                }
                return arrayList;
            } finally {
                closeCursor();
                SQLiteDatabase sQLiteDatabase2 = this.db;
                Intrinsics.checkNotNull(sQLiteDatabase2);
                sQLiteDatabase2.close();
            }
        }
        return arrayList;
    }
}
