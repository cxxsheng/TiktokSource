package com.ss.edgeai.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.provider.BaseColumns;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.edgeai.pojo.PortraitInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes3.dex */
public class PortraitDao {
    public static final String[] COLUMNS = {"uid", "name", MiPushMessage.KEY_CONTENT, "content_protocol", "last_update"};
    public DbHelper helper;

    public static class Columns implements BaseColumns {
    }

    /* renamed from: com_ss_edgeai_db_PortraitDao_-1862405258_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1032x56edc79e(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1862405258);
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

    public void finalize() throws Throwable {
        super.finalize();
        close();
    }

    public void close() {
        try {
            this.helper.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.edg.db.PortraitDao", "clo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public PortraitDao(Context context) {
        this.helper = new DbHelper(context);
    }

    public boolean shouldUpdate(PortraitInfo portraitInfo) {
        if (portraitInfo != null && portraitInfo.lastUpdate >= System.currentTimeMillis() - 86400000) {
            return false;
        }
        return true;
    }

    public static PortraitInfo toRow(Cursor cursor) {
        return new PortraitInfo(cursor.getString(m1032x56edc79e(cursor, "uid")), cursor.getString(m1032x56edc79e(cursor, "name")), cursor.getString(m1032x56edc79e(cursor, MiPushMessage.KEY_CONTENT)), cursor.getInt(m1032x56edc79e(cursor, "content_protocol")), cursor.getLong(m1032x56edc79e(cursor, "last_update")));
    }

    public PortraitInfo getUserPortrait(String str, String str2) {
        Cursor cursorQuery;
        if (str == null || str2 == null) {
            return null;
        }
        try {
            cursorQuery = this.helper.getReadableDatabase().query(false, "portrait", COLUMNS, "uid=? AND name=?", new String[]{str, str2}, null, null, null, ProfileManager.VERSION);
            try {
                try {
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return null;
                    }
                    PortraitInfo row = toRow(cursorQuery);
                    cursorQuery.close();
                    return row;
                } catch (SQLException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.edg.db.PortraitDao", "getUserPortrait", "android/database/SQLException", ProfileManager.VERSION);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } finally {
            }
        } catch (SQLException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean addOrReplaceUserPortrait(String str, String str2, String str3) {
        if (str != null && str2 != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("uid", str);
            contentValues.put("name", str2);
            contentValues.put(MiPushMessage.KEY_CONTENT, str3);
            contentValues.put("content_protocol", (Integer) 1);
            contentValues.put("last_update", Long.valueOf(System.currentTimeMillis()));
            try {
                if (this.helper.getWritableDatabase().insertWithOnConflict("portrait", null, contentValues, 5) == -1) {
                    return false;
                }
                return true;
            } catch (SQLException e) {
                CatcherTrace.reportThrowable(e, "c.s.edg.db.PortraitDao", "addOrReplaceUserPortrait", "android/database/SQLException", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
