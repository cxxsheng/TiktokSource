package com.bytedance.im.core.internal.db.wcdb;

import android.content.ContentValues;
import android.database.Cursor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.internal.task.db.DbOperation;
import com.bytedance.im.core.internal.task.db.DbTaskThreadCheck;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.report.ReportManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.compat.SQLiteDatabase;
import com.tencent.wcdb.core.Database;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class SQLiteDatabaseWCDB2Impl extends MultiInstanceBaseObject implements ISQLiteDatabase {
    public String a;
    public SQLiteDatabase b;
    public final DbType c;

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final void isWriteAheadLoggingEnabled() {
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final void close() {
        i3();
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final String getDatabaseName() {
        return this.a;
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final String getPath() {
        return this.b.getPath();
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final void setTransactionSuccessful() {
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.setTransactionSuccessful();
        }
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final void beginTransaction() {
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransaction();
        }
        g3(DbOperation.WRITE);
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final void beginTransactionNonExclusive() {
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransactionNonExclusive();
        }
        g3(DbOperation.WRITE);
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final void endTransaction() {
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
        g3(DbOperation.WRITE);
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final int getVersion() {
        g3(DbOperation.READ);
        return this.b.getVersion();
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final boolean inTransaction() {
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase.inTransaction();
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final boolean isOpen() {
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase.isOpen();
        }
        return false;
    }

    public final void i3() {
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase == null) {
            return;
        }
        Database innerDB = sQLiteDatabase.getInnerDB();
        try {
            if (sQLiteDatabase.isOpen() && sQLiteDatabase.inTransaction()) {
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                g3(DbOperation.WRITE);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.wc.SQLiteDatabaseWCDB2Impl", "closeDBSafely", "java/lang/Exception", ProfileManager.VERSION);
            IMSdkContext iMSdkContext = this.imSdkContext;
            iMSdkContext.getClass();
            ((ReportManager) iMSdkContext.LJIILJJIL(ReportManager.class)).l3("WCDB2 closeDBSafely endTransaction", e, null, this.c);
        }
        if (innerDB != null) {
            try {
                innerDB.traceException(null);
                innerDB.tracePerformance(null);
                innerDB.traceSQL(null);
                innerDB.setNotificationWhenCorrupted(null);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.db.wc.SQLiteDatabaseWCDB2Impl", "closeDBSafely", "java/lang/Exception", ProfileManager.VERSION);
                IMSdkContext iMSdkContext2 = this.imSdkContext;
                iMSdkContext2.getClass();
                ((ReportManager) iMSdkContext2.LJIILJJIL(ReportManager.class)).l3("WCDB2 closeDBSafely clearTrace", e2, null, this.c);
            }
        }
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZIZ(context, "im_sdk_crash_fix_config", 1, false) <= 0) {
            this.b = null;
        }
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final ISQLiteStatement compileStatement(String str) {
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase == null) {
            return null;
        }
        h3(str);
        return new SQLiteStatementWCDB2Impl(this, sQLiteDatabase.compileStatement(str));
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final void execSQL(final String str) {
        final SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase == null) {
            return;
        }
        DiskFullCleanAndRetry diskFullCleanAndRetry = DiskFullCleanAndRetry.LIZ;
        IMSdkContext iMSdkContext = this.imSdkContext;
        Function0 function0 = new Function0() { // from class: X.14sg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                sQLiteDatabase.execSQL(str);
                return null;
            }
        };
        diskFullCleanAndRetry.getClass();
        DiskFullCleanAndRetry.LIZ(iMSdkContext, "execSQL1", function0);
        h3(str);
    }

    public final void g3(DbOperation dbOperation) {
        ((DbTaskThreadCheck) this.imSdkContext.LJIILJJIL(DbTaskThreadCheck.class)).g3(dbOperation, this.c, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h3(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl.h3(java.lang.String):void");
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final void execSQL(final String str, final Object[] objArr) {
        final SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase == null) {
            return;
        }
        DiskFullCleanAndRetry diskFullCleanAndRetry = DiskFullCleanAndRetry.LIZ;
        IMSdkContext iMSdkContext = this.imSdkContext;
        Function0 function0 = new Function0() { // from class: X.14sb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                sQLiteDatabase.execSQL(str, objArr);
                return 0;
            }
        };
        diskFullCleanAndRetry.getClass();
        DiskFullCleanAndRetry.LIZ(iMSdkContext, "execSQL2", function0);
        h3(str);
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final ICursor rawQuery(final String str, final String[] strArr) {
        final SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase == null) {
            return null;
        }
        g3(DbOperation.READ);
        IMSdkContext iMSdkContext = this.imSdkContext;
        DiskFullCleanAndRetry diskFullCleanAndRetry = DiskFullCleanAndRetry.LIZ;
        Function0 function0 = new Function0() { // from class: X.14sd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return sQLiteDatabase.rawQuery(str, strArr);
            }
        };
        diskFullCleanAndRetry.getClass();
        return new CursorImpl(iMSdkContext, (Cursor) DiskFullCleanAndRetry.LIZ(iMSdkContext, "rawQuery1", function0));
    }

    public SQLiteDatabaseWCDB2Impl(IMSdkContext iMSdkContext, SQLiteDatabase sQLiteDatabase, DbType dbType) {
        super(iMSdkContext);
        this.a = "";
        this.b = sQLiteDatabase;
        this.c = dbType;
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final long p(String str, String str2, ContentValues contentValues) {
        if (this.b == null) {
            return -1L;
        }
        g3(DbOperation.WRITE);
        return this.b.replaceOrThrow(str, str2, contentValues);
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final long S1(final String str, final String str2, final ContentValues contentValues) {
        final SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase == null) {
            return -1L;
        }
        g3(DbOperation.WRITE);
        DiskFullCleanAndRetry diskFullCleanAndRetry = DiskFullCleanAndRetry.LIZ;
        IMSdkContext iMSdkContext = this.imSdkContext;
        Function0 function0 = new Function0() { // from class: X.14sc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(sQLiteDatabase.insertOrThrow(str, str2, contentValues));
            }
        };
        diskFullCleanAndRetry.getClass();
        return ((Long) DiskFullCleanAndRetry.LIZ(iMSdkContext, "insertOrThrow", function0)).longValue();
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final int delete(final String str, final String str2, final String[] strArr) {
        final SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase == null) {
            return -1;
        }
        g3(DbOperation.WRITE);
        DiskFullCleanAndRetry diskFullCleanAndRetry = DiskFullCleanAndRetry.LIZ;
        IMSdkContext iMSdkContext = this.imSdkContext;
        Function0 function0 = new Function0() { // from class: X.14se
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(sQLiteDatabase.delete(str, str2, strArr));
            }
        };
        diskFullCleanAndRetry.getClass();
        return ((Integer) DiskFullCleanAndRetry.LIZ(iMSdkContext, "delete", function0)).intValue();
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase
    public final int update(final String str, final ContentValues contentValues, final String str2, final String[] strArr) {
        final SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase == null) {
            return -1;
        }
        g3(DbOperation.WRITE);
        DiskFullCleanAndRetry diskFullCleanAndRetry = DiskFullCleanAndRetry.LIZ;
        IMSdkContext iMSdkContext = this.imSdkContext;
        Function0 function0 = new Function0() { // from class: X.14sa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(sQLiteDatabase.update(str, contentValues, str2, strArr));
            }
        };
        diskFullCleanAndRetry.getClass();
        return ((Integer) DiskFullCleanAndRetry.LIZ(iMSdkContext, "update", function0)).intValue();
    }
}
