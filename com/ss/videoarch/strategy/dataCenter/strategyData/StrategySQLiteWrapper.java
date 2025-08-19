package com.ss.videoarch.strategy.dataCenter.strategyData;

import O.O;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class StrategySQLiteWrapper extends SQLiteOpenHelper {
    public static Context mContext;
    public static volatile StrategySQLiteWrapper mInstance;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public static StrategySQLiteWrapper getInstance() {
        return mInstance;
    }

    public StrategySQLiteWrapper(Context context) {
        super(context, "StrategyData.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    public static void inst(Context context) {
        if (mInstance == null) {
            mInstance = new StrategySQLiteWrapper(context);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL(NodeTableOperate.SQL_OF_NODE);
        sQLiteDatabase.execSQL(ConfigTableOperate.SQL_OF_SWITCH);
        sQLiteDatabase.execSQL(HistoryTableOperate.SQL_OF_HISTORY);
        sQLiteDatabase.execSQL(HistoryTableOperate.TABLE_NAME_HISTORY_TRIGGER);
    }

    public static long insert(String str, ContentValues contentValues) {
        try {
            if (mInstance != null) {
                return mInstance.getWritableDatabase().insert(str, null, contentValues);
            }
            return -1L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.str.dataCenter.strategyData.StrategySQLiteWrapper", "ins", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static Cursor queryBySQL(String str, String str2) {
        if (mInstance != null) {
            try {
                return mInstance.getReadableDatabase().rawQuery(str2, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.str.dataCenter.strategyData.StrategySQLiteWrapper", "queryBySQL", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static int delete(String str, String str2, String[] strArr) {
        if (mInstance != null) {
            try {
                return mInstance.getWritableDatabase().delete(str, str2, strArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.str.dataCenter.strategyData.StrategySQLiteWrapper", "del", "java/lang/Throwable", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }

    public static long getCount(String str, String str2, String[] strArr) {
        if (mInstance != null) {
            try {
                Cursor cursorRawQuery = mInstance.getReadableDatabase().rawQuery(O.C("select count(DISTINCT ", str2, ") from ", str), null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.moveToFirst();
                    long j = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j;
                }
                return -1L;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.str.dataCenter.strategyData.StrategySQLiteWrapper", "gcou", "java/lang/Throwable", ProfileManager.VERSION);
                return -1L;
            }
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long replaceAll(java.lang.String r26, java.lang.String[] r27, java.util.List<android.content.ContentValues> r28) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.dataCenter.strategyData.StrategySQLiteWrapper.replaceAll(java.lang.String, java.lang.String[], java.util.List):long");
    }

    public static int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        SQLiteDatabase writableDatabase = null;
        int iUpdate = -1;
        try {
            try {
                if (mInstance != null) {
                    writableDatabase = mInstance.getWritableDatabase();
                    writableDatabase.beginTransaction();
                    iUpdate = writableDatabase.update(str, contentValues, str2, strArr);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                    return iUpdate;
                }
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.vid8.str.dataCenter.strategyData.StrategySQLiteWrapper", "u", "java/lang/Throwable", ProfileManager.VERSION);
                    if (writableDatabase != null) {
                        writableDatabase.endTransaction();
                        return iUpdate;
                    }
                } catch (Throwable th2) {
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                            throw th2;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.StrategySQLiteWrapper", "u", "java/lang/Exception", ProfileManager.VERSION);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.str.dataCenter.strategyData.StrategySQLiteWrapper", "u", "java/lang/Exception", ProfileManager.VERSION);
        }
        return iUpdate;
    }

    public static long replace(String str, String[] strArr, ContentValues contentValues, String str2, String[] strArr2) {
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery;
        long jUpdate = -1;
        try {
            if (mInstance != null && (cursorQuery = (writableDatabase = mInstance.getWritableDatabase()).query(str, strArr, str2, strArr2, null, null, null)) != null) {
                if (cursorQuery.getCount() == 0) {
                    jUpdate = writableDatabase.insert(str, null, contentValues);
                } else {
                    jUpdate = writableDatabase.update(str, contentValues, str2, strArr2);
                }
                cursorQuery.close();
                return jUpdate;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.StrategySQLiteWrapper", "rep", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jUpdate;
    }

    public static Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (mInstance != null) {
            try {
                return mInstance.getReadableDatabase().query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.str.dataCenter.strategyData.StrategySQLiteWrapper", "q", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }
}
