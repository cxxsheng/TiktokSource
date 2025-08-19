package com.bytedance.im.core.internal.db.splitdb.proxy;

import android.content.ContentValues;
import android.database.SQLException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.splitdb.transaction.MultiDBTransactionOperateManager;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.base.WCDBException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseIMDBProxy extends MultiInstanceBaseObject {
    public abstract DbType l3();

    public final void o3(Throwable th) {
        IMMonitor.LIZLLL(this.imSdkContext, th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseIMDBProxy(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void close(ICursor iCursor) {
        BaseIMDBHelper.Companion companion = BaseIMDBHelper.f;
        IMSdkContext iMSdkContext = this.imSdkContext;
        companion.getClass();
        BaseIMDBHelper.Companion.LIZ(iMSdkContext, iCursor);
    }

    public final void close(ISQLiteStatement iSQLiteStatement) {
        BaseIMDBHelper.Companion companion = BaseIMDBHelper.f;
        IMSdkContext imSdkContext = this.imSdkContext;
        companion.getClass();
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (iSQLiteStatement != null) {
            try {
                iSQLiteStatement.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.bas57", "clo", "java/lang/Exception", ProfileManager.VERSION);
                imSdkContext.getIMLogInternal().e("close sqLiteStatement", e);
                IMMonitor.LIZLLL(imSdkContext, e);
            }
        }
    }

    public final ISQLiteStatement h3(ISQLiteDatabase iSQLiteDatabase, String sql) {
        boolean z;
        Intrinsics.checkNotNullParameter(sql, "sql");
        if (sql.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        getReportManager().m3();
        if (iSQLiteDatabase != null && iSQLiteDatabase.isOpen()) {
            try {
                ISQLiteStatement iSQLiteStatementCompileStatement = iSQLiteDatabase.compileStatement(sql);
                getReportManager().n3(l3(), "compile_statement");
                return iSQLiteStatementCompileStatement;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.pro15.bas7", "com4sta25", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("compileStatement:");
                sb.append(sql);
                loge(StringBuilderCache.release(sb), th);
                o3(th);
                getReportManager().l3("compile_statement", th, null, l3());
            }
        }
        return null;
    }

    public final ISQLiteDatabase g3(ISQLiteDatabase iSQLiteDatabase, String transactionTag) {
        Intrinsics.checkNotNullParameter(transactionTag, "transactionTag");
        MultiDBTransactionOperateManager multiDBTransactionOperateManager = getMultiDBTransactionOperateManager();
        DbType dbType = l3();
        multiDBTransactionOperateManager.getClass();
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        if (iSQLiteDatabase != null && iSQLiteDatabase.isOpen()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("beginTransaction inTransaction=");
            sb.append(iSQLiteDatabase.inTransaction());
            sb.append(" tag=");
            sb.append(transactionTag);
            sb.append(" db=");
            sb.append(iSQLiteDatabase.getDatabaseName());
            multiDBTransactionOperateManager.logd(StringBuilderCache.release(sb));
            try {
                iSQLiteDatabase.beginTransactionNonExclusive();
                return iSQLiteDatabase;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.tra17.mul58", "begtra4", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("beginTransaction failed tag=");
                sb2.append(transactionTag);
                multiDBTransactionOperateManager.loge(StringBuilderCache.release(sb2), th);
                IMMonitor.LIZLLL(multiDBTransactionOperateManager.imSdkContext, th);
                multiDBTransactionOperateManager.getReportManager().l3("beginTransaction", th, null, dbType);
                return null;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("beginTransaction failed, db=null tag=");
        sb3.append(transactionTag);
        multiDBTransactionOperateManager.logi(StringBuilderCache.release(sb3));
        return null;
    }

    public final boolean k3(ISQLiteDatabase iSQLiteDatabase, String sql, String[] strArr) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        getReportManager().m3();
        if (iSQLiteDatabase != null && iSQLiteDatabase.isOpen()) {
            try {
                iSQLiteDatabase.execSQL(sql, strArr);
                getReportManager().n3(l3(), "execSQL");
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.pro15.bas7", "exe1sql", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("execSQL:");
                sb.append(sql);
                loge(StringBuilderCache.release(sb), th);
                o3(th);
                getReportManager().l3("execSQL", th, null, l3());
                return false;
            }
        }
        return false;
    }

    public final void j3(ISQLiteDatabase iSQLiteDatabase, String transactionTag, boolean z) {
        Intrinsics.checkNotNullParameter(transactionTag, "transactionTag");
        MultiDBTransactionOperateManager multiDBTransactionOperateManager = getMultiDBTransactionOperateManager();
        DbType dbType = l3();
        multiDBTransactionOperateManager.getClass();
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        multiDBTransactionOperateManager.getReportManager().m3();
        if (iSQLiteDatabase != null && iSQLiteDatabase.isOpen()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("endTransaction inTransaction=");
            sb.append(iSQLiteDatabase.inTransaction());
            sb.append(" tag=");
            sb.append(transactionTag);
            sb.append(" db=");
            sb.append(iSQLiteDatabase.getDatabaseName());
            multiDBTransactionOperateManager.logd(StringBuilderCache.release(sb));
            if (iSQLiteDatabase.inTransaction()) {
                if (z) {
                    try {
                        iSQLiteDatabase.setTransactionSuccessful();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.tra17.mul58", "endtra4", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("endTransaction failed tag=");
                        sb2.append(transactionTag);
                        multiDBTransactionOperateManager.loge(StringBuilderCache.release(sb2), e);
                        IMMonitor.LIZLLL(multiDBTransactionOperateManager.imSdkContext, e);
                        multiDBTransactionOperateManager.getReportManager().l3("endTransaction", e, null, dbType);
                        return;
                    }
                }
                iSQLiteDatabase.endTransaction();
                multiDBTransactionOperateManager.getReportManager().n3(dbType, "endTransaction");
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("endTransaction failed tag=");
            sb3.append(transactionTag);
            sb3.append(" inTransaction=false");
            multiDBTransactionOperateManager.loge(StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("endTransaction failed db=null tag=");
        sb4.append(transactionTag);
        multiDBTransactionOperateManager.logi(StringBuilderCache.release(sb4));
    }

    public final long n3(ContentValues contentValues, ISQLiteDatabase iSQLiteDatabase, String str, String str2) throws Exception {
        try {
            return iSQLiteDatabase.S1(str, str2, contentValues);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.pro15.bas7", "insinn", "java/lang/Exception", ProfileManager.VERSION);
            if (!(e instanceof WCDBException) && !(e instanceof SQLException)) {
                throw e;
            }
            loge("Error inserting ", e, false);
            return -1L;
        }
    }

    public final long r3(ContentValues contentValues, ISQLiteDatabase iSQLiteDatabase, String str, String str2) throws Exception {
        try {
            return iSQLiteDatabase.p(str, str2, contentValues);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.pro15.bas7", "repinn", "java/lang/Exception", ProfileManager.VERSION);
            if (!(e instanceof WCDBException) && !(e instanceof SQLException)) {
                throw e;
            }
            loge("Error replacing", e, false);
            return -1L;
        }
    }

    public final boolean i3(ISQLiteDatabase iSQLiteDatabase, String tableName, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        if (tableName.length() == 0) {
            return false;
        }
        getReportManager().m3();
        if (iSQLiteDatabase != null && iSQLiteDatabase.isOpen()) {
            try {
                int iDelete = iSQLiteDatabase.delete(tableName, str, strArr);
                getReportManager().n3(l3(), "delete");
                if (iDelete > 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.pro15.bas7", "del", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete, table:");
                sb.append(tableName);
                sb.append(", whereClause:");
                sb.append(str);
                loge(StringBuilderCache.release(sb), th);
                o3(th);
                getReportManager().l3("delete", th, null, l3());
            }
        }
        return false;
    }

    public final long m3(ContentValues contentValues, ISQLiteDatabase iSQLiteDatabase, String tableName, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (tableName.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return -1L;
        }
        getReportManager().m3();
        if (iSQLiteDatabase != null && iSQLiteDatabase.isOpen()) {
            try {
                long jN3 = n3(contentValues, iSQLiteDatabase, tableName, str);
                getReportManager().n3(l3(), "insert");
                return jN3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.pro15.bas7", "ins", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert, table:");
                sb.append(tableName);
                sb.append(", nullColumnHack:");
                sb.append(str);
                loge(StringBuilderCache.release(sb), th);
                o3(th);
                getReportManager().l3("insert", th, null, l3());
            }
        }
        return -1L;
    }

    public final ICursor p3(ISQLiteDatabase iSQLiteDatabase, String sql, String[] strArr, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        Intrinsics.checkNotNullParameter(sql, "sql");
        getReportManager().m3();
        if (iSQLiteDatabase == null || !iSQLiteDatabase.isOpen()) {
            return null;
        }
        try {
            iCursorRawQuery = iSQLiteDatabase.rawQuery(sql, strArr);
            try {
                getReportManager().n3(l3(), "rawQuery");
                return iCursorRawQuery;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.pro15.bas7", "raq", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rawQuery:");
                sb.append(sql);
                loge(StringBuilderCache.release(sb), th);
                o3(th);
                getReportManager().l3("rawQuery", th, null, l3());
                if (z) {
                    throw th;
                }
                return iCursorRawQuery;
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = null;
        }
    }

    public final long q3(ContentValues contentValues, ISQLiteDatabase iSQLiteDatabase, String tableName, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (tableName.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return -1L;
        }
        getReportManager().m3();
        if (iSQLiteDatabase != null && iSQLiteDatabase.isOpen()) {
            try {
                long jR3 = r3(contentValues, iSQLiteDatabase, tableName, str);
                getReportManager().n3(l3(), "replace");
                return jR3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.pro15.bas7", "rep", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("replace, table:");
                sb.append(tableName);
                sb.append(", nullColumnHack:");
                sb.append(str);
                loge(StringBuilderCache.release(sb), th);
                o3(th);
                getReportManager().l3("replace", th, null, l3());
            }
        }
        return -1L;
    }

    public final int s3(ISQLiteDatabase iSQLiteDatabase, String tableName, ContentValues contentValues, String str, String[] strArr) {
        boolean z;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (tableName.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return -1;
        }
        getReportManager().m3();
        if (iSQLiteDatabase != null && iSQLiteDatabase.isOpen()) {
            try {
                int iUpdate = iSQLiteDatabase.update(tableName, contentValues, str, strArr);
                getReportManager().n3(l3(), "update");
                return iUpdate;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.pro15.bas7", "u", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update, table:");
                sb.append(tableName);
                sb.append(", whereClause:");
                sb.append(str);
                loge(StringBuilderCache.release(sb), th);
                o3(th);
                getReportManager().l3("update", th, null, l3());
            }
        }
        return -1;
    }
}
