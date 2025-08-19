package com.tt.miniapp.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public abstract class BaseDaoHelper extends SQLiteOpenHelper {
    public final String TAG;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int i, int i2) {
        Intrinsics.checkNotNullParameter(db, "db");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public synchronized void close() {
        BdpLogger.i(this.TAG, "close");
        try {
            super.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.dat1.bas10", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    public final synchronized boolean transaction(Function1<? super SQLiteDatabase, Unit> block) {
        int i;
        SQLiteDatabase writableDatabase;
        Intrinsics.checkNotNullParameter(block, "block");
        i = 1;
        BdpLogger.i(this.TAG, "transaction begin");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            writableDatabase = getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                block.invoke(writableDatabase);
                writableDatabase.setTransactionSuccessful();
                try {
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.dat1.bas10", "tra4", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e(this.TAG, th);
                }
                BdpLogger.i(this.TAG, "transaction end", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th2) {
                th = th2;
                try {
                    CatcherTrace.reportThrowable(th, "c.tt.m.dat1.bas10", "tra4", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e(this.TAG, th);
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.tt.m.dat1.bas10", "tra4", "java/lang/Throwable", ProfileManager.VERSION);
                            BdpLogger.e(this.TAG, th3);
                        }
                    }
                    BdpLogger.i(this.TAG, "transaction end", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    i = 0;
                    return i;
                } finally {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            writableDatabase = null;
        }
        return i;
    }

    public final synchronized <T> T rawQuery(String sql, T t2, Function1<? super Cursor, ? extends T> block) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(block, "block");
        BdpLogger.i(this.TAG, "query begin");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = getReadableDatabase().rawQuery(sql, null);
            t2 = block.invoke(cursorRawQuery);
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.dat1.bas10", "raq", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e(this.TAG, th);
                }
            }
            BdpLogger.i(this.TAG, "query end", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.tt.m.dat1.bas10", "raq", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, th2);
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.tt.m.dat1.bas10", "raq", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e(this.TAG, th3);
                    }
                }
                BdpLogger.i(this.TAG, "query end", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } finally {
            }
        }
        return t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDaoHelper(Context context, String path, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, path, cursorFactory, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        this.TAG = "BaseDaoHelper";
    }
}
