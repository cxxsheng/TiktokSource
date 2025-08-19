package com.bytedance.im.core.internal.db.base;

import android.content.ContentValues;
import android.database.SQLException;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.base.WCDBException;
import java.util.UnknownFormatConversionException;

/* loaded from: classes37.dex */
public abstract class AbsDBProxy extends MultiInstanceBaseObject implements IIMDBProxy {
    public abstract DbType h3();

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final boolean isInTransaction() {
        ISQLiteDatabase database = getDatabase();
        if (database != null && database.inTransaction()) {
            return true;
        }
        return false;
    }

    public AbsDBProxy(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final boolean execSQL(String str) {
        return execSQL(str, null);
    }

    public final void i3(Throwable th) {
        IMMonitor.LIZLLL(this.imSdkContext, th);
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final ISQLiteStatement compileStatement(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        getReportManager().m3();
        ISQLiteDatabase database = getDatabase();
        if (database != null && database.isOpen()) {
            try {
                ISQLiteStatement iSQLiteStatementCompileStatement = database.compileStatement(str);
                getReportManager().n3(h3(), "compile_statement");
                return iSQLiteStatementCompileStatement;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "com4sta25", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMDBProxy compileStatement:");
                sb.append(str);
                loge(StringBuilderCache.release(sb), e);
                i3(e);
                getReportManager().l3("compile_statement", e, null, h3());
            }
        }
        return null;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final ISQLiteDatabase startTransaction(String str) {
        ISQLiteDatabase database = getDatabase();
        if (database != null && database.inTransaction()) {
            return null;
        }
        getReportManager().m3();
        if (database != null && database.isOpen()) {
            try {
                if (getIMClient().getOptions().enableWal) {
                    database.beginTransactionNonExclusive();
                } else {
                    database.beginTransaction();
                }
                getReportManager().n3(h3(), "startTransaction");
                return database;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "sttra4", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMDBProxy  startTransaction failed tag=");
                sb.append(str);
                loge(StringBuilderCache.release(sb), e);
                i3(e);
                getReportManager().l3("startTransaction", e, null, h3());
                return database;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMDBProxy startTransaction failed, db=null tag=");
        sb2.append(str);
        logi(StringBuilderCache.release(sb2));
        return null;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final void monitorDBException(ISQLiteStatement iSQLiteStatement, Throwable th) {
        IMMonitor.LIZLLL(this.imSdkContext, th);
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final ICursor rawQuery(String str, String[] strArr) {
        return j3(str, false, strArr);
    }

    public final String g3(ContentValues contentValues, Exception exc) {
        if (contentValues != null && (exc instanceof UnknownFormatConversionException)) {
            try {
                return contentValues.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "gcon2vastr2", "java/lang/Exception", ProfileManager.VERSION);
                loge("replace content values exception", e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final boolean execSQL(String str, String[] strArr) {
        getReportManager().m3();
        ISQLiteDatabase database = getDatabase();
        if (database != null && database.isOpen()) {
            try {
                database.execSQL(str, strArr);
                getReportManager().n3(h3(), "execSQL");
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "exe1sql", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMDBProxy execSQL:");
                sb.append(str);
                loge(StringBuilderCache.release(sb), e);
                i3(e);
                getReportManager().l3("execSQL", e, null, h3());
                return false;
            }
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final boolean delete(String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        getReportManager().m3();
        ISQLiteDatabase database = getDatabase();
        if (database != null && database.isOpen()) {
            try {
                int iDelete = database.delete(str, str2, strArr);
                getReportManager().n3(h3(), "delete");
                if (iDelete <= 0) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "del", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMDBProxy delete, table:");
                sb.append(str);
                sb.append(", whereClause:");
                sb.append(str2);
                loge(StringBuilderCache.release(sb), e);
                i3(e);
                getReportManager().l3("delete", e, null, h3());
            }
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final void endTransaction2(ISQLiteDatabase iSQLiteDatabase, String str, boolean z) {
        if (iSQLiteDatabase != null && iSQLiteDatabase.isOpen()) {
            getReportManager().m3();
            try {
                if (iSQLiteDatabase.inTransaction()) {
                    if (z) {
                        iSQLiteDatabase.setTransactionSuccessful();
                    }
                    iSQLiteDatabase.endTransaction();
                    if (!z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IMDBProxy endTransaction2, failed tag=");
                        sb.append(str);
                        loge(StringBuilderCache.release(sb));
                    }
                    getReportManager().n3(h3(), "endTransaction2");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "endtra41", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMDBProxy endTransaction2 failed tag=");
                sb2.append(str);
                loge(StringBuilderCache.release(sb2), e);
                i3(e);
                getReportManager().l3("endTransaction2", e, null, h3());
            }
        }
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final long insert(String str, String str2, ContentValues contentValues) {
        long jS1;
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        getReportManager().m3();
        ISQLiteDatabase database = getDatabase();
        if (database != null) {
            try {
                if (database.isOpen()) {
                    try {
                        jS1 = database.S1(str, str2, contentValues);
                    } catch (SQLException | WCDBException e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "insinn", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                        jS1 = -1;
                    }
                    getReportManager().n3(h3(), "insert");
                    return jS1;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.db.ba.AbsDBProxy", "ins", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMDBProxy insert, table:");
                sb.append(str);
                sb.append(", nullColumnHack:");
                sb.append(str2);
                loge(StringBuilderCache.release(sb), e2);
                i3(e2);
                getReportManager().l3("insert", e2, g3(contentValues, e2), h3());
            }
        }
        return -1L;
    }

    public final ICursor j3(String str, boolean z, String[] strArr) throws Exception {
        ICursor iCursorRawQuery;
        getReportManager().m3();
        ISQLiteDatabase database = getDatabase();
        if (database == null || !database.isOpen()) {
            return null;
        }
        try {
            iCursorRawQuery = database.rawQuery(str, strArr);
        } catch (Exception e) {
            e = e;
            iCursorRawQuery = null;
        }
        try {
            getReportManager().n3(h3(), "rawQuery");
            return iCursorRawQuery;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "raq", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMDBProxy rawQuery:");
            sb.append(str);
            loge(StringBuilderCache.release(sb), e);
            i3(e);
            getReportManager().l3("rawQuery", e, null, h3());
            if (z) {
                throw e;
            }
            return iCursorRawQuery;
        }
    }

    public final int k3(ContentValues contentValues, String str, String[] strArr) {
        if (TextUtils.isEmpty("conversation_list")) {
            return -1;
        }
        getReportManager().m3();
        ISQLiteDatabase database = getDatabase();
        if (database != null && database.isOpen()) {
            try {
                int iUpdate = database.update("conversation_list", contentValues, str, strArr);
                getReportManager().n3(h3(), "update");
                return iUpdate;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "uwchuid", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMDBProxy update, table:");
                sb.append("conversation_list");
                sb.append(", whereClause:");
                sb.append(str);
                loge(StringBuilderCache.release(sb), e);
                i3(e);
                getReportManager().l3("update", e, g3(contentValues, e), h3());
            }
        }
        return -1;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final long replace(String str, String str2, ContentValues contentValues) {
        long jP;
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        getReportManager().m3();
        ISQLiteDatabase database = getDatabase();
        if (database != null) {
            try {
                if (database.isOpen()) {
                    try {
                        jP = database.p(str, str2, contentValues);
                    } catch (SQLException | WCDBException e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "repinn", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                        loge("IMDBProxy Error replacing ", e, false);
                        jP = -1;
                    }
                    getReportManager().n3(h3(), "replace");
                    return jP;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.db.ba.AbsDBProxy", "rep", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMDBProxy replace, table:");
                sb.append(str);
                sb.append(", nullColumnHack:");
                sb.append(str2);
                loge(StringBuilderCache.release(sb), e2);
                i3(e2);
                getReportManager().l3("replace", e2, g3(contentValues, e2), h3());
            }
        }
        return -1L;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final long replaceWithCheckUid(String str, String str2, ContentValues contentValues, long j) {
        long jP;
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        getReportManager().m3();
        ISQLiteDatabase database = getDatabase();
        if (database != null) {
            try {
                if (database.isOpen()) {
                    try {
                        jP = database.p(str, str2, contentValues);
                    } catch (SQLException | WCDBException e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "repinn", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                        loge("IMDBProxy Error replacing ", e, false);
                        jP = -1;
                    }
                    getReportManager().n3(h3(), "replace");
                    return jP;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.db.ba.AbsDBProxy", "repwchuid", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMDBProxy replace, table:");
                sb.append(str);
                sb.append(", nullColumnHack:");
                sb.append(str2);
                loge(StringBuilderCache.release(sb), e2);
                i3(e2);
                getReportManager().l3("replace", e2, g3(contentValues, e2), h3());
            }
        }
        return -1L;
    }

    @Override // com.bytedance.im.core.internal.db.base.IIMDBProxy
    public final int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        getReportManager().m3();
        ISQLiteDatabase database = getDatabase();
        if (database != null && database.isOpen()) {
            try {
                int iUpdate = database.update(str, contentValues, str2, strArr);
                getReportManager().n3(h3(), "update");
                return iUpdate;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.AbsDBProxy", "u", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMDBProxy update, table:");
                sb.append(str);
                sb.append(", whereClause:");
                sb.append(str2);
                loge(StringBuilderCache.release(sb), e);
                i3(e);
                getReportManager().l3("update", e, g3(contentValues, e), h3());
            }
        }
        return -1;
    }
}
