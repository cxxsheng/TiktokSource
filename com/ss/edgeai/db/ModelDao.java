package com.ss.edgeai.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.provider.BaseColumns;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.edgeai.pojo.ModelInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class ModelDao {
    public static final String[] COLUMNS = {"name", "model_path", "model_version", "model_checksum", "last_update_check", "schema_protocol_version", "model_schema"};
    public DbHelper helper;

    public static class Columns implements BaseColumns {
    }

    /* renamed from: com_ss_edgeai_db_ModelDao_-675547714_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1031x8abc50c3(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-675547714);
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

    public List<ModelInfo> getUpdateList() {
        return getUpdateList(System.currentTimeMillis() - 86400000);
    }

    public void close() {
        try {
            this.helper.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.edg.db.ModelDao", "clo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void deleteAll() {
        try {
            this.helper.getWritableDatabase().delete("model", null, null);
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.s.edg.db.ModelDao", "delal", "android/database/SQLException", ProfileManager.VERSION);
        }
    }

    public ModelDao(Context context) {
        this.helper = new DbHelper(context);
    }

    public boolean updateLastUpdateCheck(String str) {
        return updateLastUpdateCheck(Arrays.asList(new ModelInfo(str)), System.currentTimeMillis());
    }

    public static ContentValues toContentValues(ModelInfo modelInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", modelInfo.name);
        contentValues.put("model_path", modelInfo.modelPath);
        contentValues.put("model_version", modelInfo.modelVersion);
        contentValues.put("model_checksum", modelInfo.modelChecksum);
        contentValues.put("last_update_check", Long.valueOf(modelInfo.lastUpdateCheck));
        contentValues.put("schema_protocol_version", Integer.valueOf(modelInfo.schemaProtocolVersion));
        contentValues.put("model_schema", modelInfo.modelSchema);
        return contentValues;
    }

    public boolean addOrReplaceModelInfo(ModelInfo modelInfo) {
        try {
            if (this.helper.getWritableDatabase().insertWithOnConflict("model", null, toContentValues(modelInfo), 5) == -1) {
                return false;
            }
            return true;
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.s.edg.db.ModelDao", "addOrReplaceModelInfo", "android/database/SQLException", ProfileManager.VERSION);
            return false;
        }
    }

    public boolean updateModelInfo(ModelInfo modelInfo) {
        try {
            if (this.helper.getWritableDatabase().update("model", toContentValues(modelInfo), "name=?", new String[]{modelInfo.name}) <= 0) {
                return false;
            }
            return true;
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.s.edg.db.ModelDao", "updateModelInfo", "android/database/SQLException", ProfileManager.VERSION);
            return false;
        }
    }

    public static ModelInfo toRow(Cursor cursor) {
        return new ModelInfo(cursor.getString(m1031x8abc50c3(cursor, "name")), cursor.getString(m1031x8abc50c3(cursor, "model_path")), cursor.getString(m1031x8abc50c3(cursor, "model_version")), cursor.getString(m1031x8abc50c3(cursor, "model_checksum")), cursor.getLong(m1031x8abc50c3(cursor, "last_update_check")), cursor.getInt(m1031x8abc50c3(cursor, "schema_protocol_version")), cursor.getString(m1031x8abc50c3(cursor, "model_schema")));
    }

    public ModelInfo getModelInfo(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = this.helper.getReadableDatabase().query(false, "model", COLUMNS, "name=?", new String[]{str}, null, null, null, ProfileManager.VERSION);
            try {
                if (!cursorQuery.moveToNext()) {
                    cursorQuery.close();
                    return null;
                }
                ModelInfo row = toRow(cursorQuery);
                cursorQuery.close();
                return row;
            } catch (SQLException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.edg.db.ModelDao", "getModelInfo", "android/database/SQLException", ProfileManager.VERSION);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLException e2) {
            e = e2;
            cursorQuery = null;
        }
    }

    public List<ModelInfo> getUpdateList(long j) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.helper.getReadableDatabase().query("model", COLUMNS, "last_update_check<?", new String[]{String.valueOf(j)}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(toRow(cursorQuery));
                }
            } catch (SQLException e) {
                CatcherTrace.reportThrowable(e, "c.s.edg.db.ModelDao", "getUpdateList", "android/database/SQLException", ProfileManager.VERSION);
                if (cursorQuery != null) {
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public boolean shouldUpdate(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.helper.getReadableDatabase().query("model", COLUMNS, "last_update_check<? AND name=?", new String[]{String.valueOf(System.currentTimeMillis() - 86400000), str}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(toRow(cursorQuery));
                }
            } catch (SQLException e) {
                CatcherTrace.reportThrowable(e, "c.s.edg.db.ModelDao", "shouldUpdate", "android/database/SQLException", ProfileManager.VERSION);
                if (cursorQuery != null) {
                }
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.edg.db.ModelDao", "shouldUpdate", "java/lang/RuntimeException", ProfileManager.VERSION);
                if (cursorQuery != null) {
                }
            }
            cursorQuery.close();
            if (arrayList.size() > 0) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public boolean updateLastUpdateCheck(List<ModelInfo> list, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_update_check", Long.valueOf(j));
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (ModelInfo modelInfo : list) {
            sb.append("'");
            sb.append(modelInfo.name);
            sb.append("'");
            i++;
            if (i != list.size()) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        try {
            SQLiteDatabase writableDatabase = this.helper.getWritableDatabase();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("name in (");
            sb2.append((Object) sb);
            sb2.append(")");
            if (writableDatabase.update("model", contentValues, StringBuilderCache.release(sb2), null) <= 0) {
                return false;
            }
            return true;
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.s.edg.db.ModelDao", "updateLastUpdateCheck", "android/database/SQLException", ProfileManager.VERSION);
            return false;
        }
    }
}
