package com.bytedance.common.process.cross;

import O.O;
import X.C0HZA;
import X.C441590HDe;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.common.model.MethodCallRecord;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class CrossProcessDatabaseHelper {
    public static final String[] METHOD_RECORD_COLS = {"_id", "origin_process_name", "target_process_name", "method_name", "args"};
    public static final Object mLock = new Object();
    public static CrossProcessDatabaseHelper sInstance;
    public SQLiteDatabase mDb;
    public ProcessEnum mProcessEnum;

    private String getDbName() {
        String strSubstring = this.mProcessEnum.processSuffix.substring(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strSubstring);
        sb.append("_");
        sb.append("cross_process_event.db");
        return StringBuilderCache.release(sb);
    }

    public static class OpenHelper extends SQLiteOpenHelper {
        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL("CREATE TABLE method_call_record ( _id TEXT PRIMARY KEY, origin_process_name TEXT, target_process_name TEXT, method_name TEXT, args TEXT )");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.pro3.cross.CrossProcessDatabaseHelper$OpenHelper", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        public OpenHelper(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }
    }

    public static CrossProcessDatabaseHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (mLock) {
                if (sInstance == null) {
                    sInstance = new CrossProcessDatabaseHelper(context.getApplicationContext());
                }
            }
        }
        return sInstance;
    }

    public static void safeCloseCursor(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.pro3.cross.CrossProcessDatabaseHelper", "safeCloseCursor", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public CrossProcessDatabaseHelper(Context context) {
        ProcessEnum processEnumLJII = ToolUtils.LJII(context);
        this.mProcessEnum = processEnumLJII;
        if (processEnumLJII == ProcessEnum.UNKNOWN) {
            return;
        }
        try {
            this.mDb = new OpenHelper(context, getDbName()).getWritableDatabase();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.pro3.cross.CrossProcessDatabaseHelper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("DatabaseHelper", O.C("error when open database:", th.getMessage()));
            C441590HDe.LIZ(th, "error when init com.bytedance.common.process.cross.CrossProcessDatabaseHelper.CrossProcessDatabaseHelper");
        }
    }

    public synchronized boolean deleteRecord(String str) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        boolean z = false;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return false;
        }
        try {
            if (this.mDb.delete("method_call_record", "_id = ?", new String[]{str}) > 0) {
                z = true;
            }
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.pro3.cross.CrossProcessDatabaseHelper", "deleteRecord", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public synchronized long insertMethodRecord(MethodCallRecord methodCallRecord) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_id", Long.valueOf(ToolUtils.LJFF()));
            contentValues.put("origin_process_name", methodCallRecord.getOriginProcessSuffix());
            contentValues.put("target_process_name", methodCallRecord.getTargetProcessSuffix());
            contentValues.put("method_name", methodCallRecord.getMethodName());
            contentValues.put("args", methodCallRecord.getArgs());
            return this.mDb.insert("method_call_record", null, contentValues);
        }
        return -1L;
    }

    public synchronized List<MethodCallRecord> getNextBatchRecords(ProcessEnum processEnum, ProcessEnum processEnum2) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabase = this.mDb;
        Cursor cursorQuery = null;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return null;
        }
        try {
            cursorQuery = this.mDb.query("method_call_record", METHOD_RECORD_COLS, "origin_process_name=? AND target_process_name=?", new String[]{processEnum.processSuffix, processEnum2.processSuffix}, null, null, null, "10");
            while (cursorQuery.moveToNext()) {
                arrayList.add(new MethodCallRecord(cursorQuery.getString(1), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(0)));
            }
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }
}
