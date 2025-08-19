package com.bytedance.im.core.internal.db.splitdb;

import X.C20416214nt;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.model.TriggerSchema;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wcdb.Wcdb2SplitDBOpenHelper;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.IIMDBHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.compat.DatabaseErrorHandler;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes37.dex */
public abstract class BaseIMDBHelper extends SplitDaoProvider implements IIMDBHelper {
    public static final Companion f = new Companion();
    public final DbType a;
    public final boolean b;
    public volatile IOpenHelper c;
    public String d;
    public final Lazy e;

    public abstract String E3();

    public void J3() {
    }

    public abstract void K3(SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl, int i, int i2);

    public abstract int getVersion();

    public abstract void onDowngrade(ISQLiteDatabase iSQLiteDatabase, int i, int i2);

    public void y3(IOpenHelper iOpenHelper) {
    }

    public final String G3() {
        if (getBridge().isMainProcess()) {
            return "";
        }
        return "sub_";
    }

    public final long I3() {
        long uid = getUid();
        long jR3 = getSPUtils().r3();
        if (getDebugConfigUtils().isDebug() && jR3 > 0) {
            return jR3;
        }
        return uid;
    }

    public final synchronized void close() {
        IOpenHelper iOpenHelper = this.c;
        if (iOpenHelper != null) {
            try {
                getMainThreadReporter().g3();
                iOpenHelper.close();
                this.c = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.bas6", "clo", "java/lang/Exception", ProfileManager.VERSION);
                loge("close", e);
            }
        }
    }

    public final String getPassword() {
        long jI3 = I3();
        if (jI3 <= 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byte");
        sb.append(jI3);
        sb.append("imwcdb");
        sb.append(jI3);
        sb.append("dance");
        return StringBuilderCache.release(sb);
    }

    public final IOpenHelper A3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createOpenHelper, dbName=");
        sb.append(E3());
        logi(StringBuilderCache.release(sb));
        getIMClient().getBridge().doDBProxy();
        IMSdkContext iMSdkContext = this.imSdkContext;
        Context context = getIMClient().getContext();
        String strE3 = E3();
        byte[] bytes = getPassword().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        this.c = new Wcdb2SplitDBOpenHelper(iMSdkContext, this, context, strE3, bytes, getVersion(), this.a, (DatabaseErrorHandler) this.e.getValue());
        y3(this.c);
        return this.c;
    }

    public final Pair<Long, Long> F3() {
        long jConvertToKB;
        long j;
        Context context;
        File databasePath;
        long jConvertToKB2 = 0;
        try {
            context = getIMClient().getContext();
        } catch (Exception e) {
            e = e;
            jConvertToKB = 0;
        }
        if (context != null && (databasePath = context.getDatabasePath(E3())) != null && databasePath.exists() && databasePath.isFile()) {
            jConvertToKB = getCommonUtil().convertToKB(databasePath.length());
            try {
                File file = new File(databasePath.getParent(), "-wal");
                if (file.exists() && file.isFile()) {
                    jConvertToKB2 = getCommonUtil().convertToKB(file.length());
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.bas6", "gdbfisi", "java/lang/Exception", ProfileManager.VERSION);
                loge("getDbFileSize", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                j = jConvertToKB2;
                jConvertToKB2 = jConvertToKB;
                return new Pair<>(Long.valueOf(jConvertToKB2), Long.valueOf(j));
            }
            j = jConvertToKB2;
            jConvertToKB2 = jConvertToKB;
            return new Pair<>(Long.valueOf(jConvertToKB2), Long.valueOf(j));
        }
        j = 0;
        return new Pair<>(Long.valueOf(jConvertToKB2), Long.valueOf(j));
    }

    public final synchronized IOpenHelper H3() {
        String str;
        ISQLiteDatabase iWritableDatabase;
        try {
            getMainThreadReporter().g3();
        } finally {
            return this.c;
        }
        if (I3() <= 0) {
            return null;
        }
        String strE3 = E3();
        if (!Intrinsics.areEqual(strE3, this.d)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("previousDBName=");
            sb.append(this.d);
            sb.append(", create newDb=");
            sb.append(strE3);
            logi(StringBuilderCache.release(sb));
            this.d = strE3;
            this.c = null;
        }
        if (this.c == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start to createDBHelper ");
            sb2.append(this.d);
            logi(StringBuilderCache.release(sb2));
            this.c = A3();
            IOpenHelper iOpenHelper = this.c;
            if (iOpenHelper != null && (iWritableDatabase = iOpenHelper.getIWritableDatabase()) != null && iWritableDatabase.isOpen()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            getIMPerfMonitor().D3("im_db_create_helper", str, true, true, "", false, new LinkedHashMap());
            return this.c;
        }
        return this.c;
    }

    public final boolean x3() {
        String string;
        String lowerCase;
        boolean zAreEqual = false;
        ISQLiteDatabase iSQLiteDatabaseLLJLLL = LLJLLL(false);
        if (iSQLiteDatabaseLLJLLL == null) {
            return false;
        }
        ICursor iCursor = null;
        try {
            try {
                ICursor iCursorRawQuery = iSQLiteDatabaseLLJLLL.rawQuery("PRAGMA integrity_check", null);
                if (iCursorRawQuery != null) {
                    if (iCursorRawQuery.moveToFirst()) {
                        string = iCursorRawQuery.getString(0);
                        if (string == null) {
                            lowerCase = null;
                        } else {
                            try {
                                Locale locale = Locale.getDefault();
                                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                lowerCase = string.toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            } catch (Exception e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.bas6", "chint14", "java/lang/Exception", ProfileManager.VERSION);
                                loge("checkIntegrity", e);
                                IMMonitor.LIZLLL(this.imSdkContext, e);
                                Companion companion = f;
                                IMSdkContext iMSdkContext = this.imSdkContext;
                                companion.getClass();
                                Companion.LIZ(iMSdkContext, null);
                                logi("IMDB checkIntegrity result:" + zAreEqual + ' ' + string + ", db:" + E3());
                                return zAreEqual;
                            }
                        }
                        zAreEqual = Intrinsics.areEqual(lowerCase, "ok");
                        iCursor = string;
                    }
                    string = iCursor;
                    iCursor = iCursorRawQuery;
                } else {
                    string = null;
                }
            } catch (Exception e2) {
                e = e2;
                string = null;
            }
            logi("IMDB checkIntegrity result:" + zAreEqual + ' ' + string + ", db:" + E3());
            return zAreEqual;
        } finally {
            Companion companion2 = f;
            IMSdkContext iMSdkContext2 = this.imSdkContext;
            companion2.getClass();
            Companion.LIZ(iMSdkContext2, null);
        }
    }

    public void onCreate(ISQLiteDatabase iSQLiteDatabase) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMDBHelper onCreate has_db:");
        if (iSQLiteDatabase != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        sb.append(E3());
        logi(StringBuilderCache.release(sb));
    }

    public synchronized ISQLiteDatabase LLJLLL(boolean z) {
        IOpenHelper iOpenHelperH3 = H3();
        if (iOpenHelperH3 == null) {
            return null;
        }
        try {
            return iOpenHelperH3.getIWritableDatabase();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.bas6", "gdat", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a.name());
            sb.append(" getDatabase error");
            loge(StringBuilderCache.release(sb), th);
            getReportManager().l3("iWritableDatabase", th, null, this.a);
            return null;
        }
    }

    public static final class Companion {
        public static void LIZ(IMSdkContext imSdkContext, ICursor iCursor) {
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            if (iCursor != null) {
                try {
                    iCursor.close();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.bas57", "clo", "java/lang/Exception", ProfileManager.VERSION);
                    imSdkContext.getIMLogInternal().e("close cursor", e);
                    IMMonitor.LIZLLL(imSdkContext, e);
                }
            }
        }
    }

    public final void C3(ISQLiteDatabase db, DbSchema dbSchema) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(dbSchema, "dbSchema");
        Iterator<T> it = dbSchema.LIZIZ.values().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((TableSchema) it.next()).LIZLLL.values().iterator();
            while (it2.hasNext()) {
                db.execSQL(((TriggerSchema) it2.next()).LIZIZ);
            }
        }
    }

    public final void D3(SQLiteDatabaseWCDB2Impl db, String sql) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(sql, "sql");
        try {
            db.execSQL(sql);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.bas6", "exesaf2", "java/lang/Throwable", ProfileManager.VERSION);
            loge("executeSafety", th);
            IMMonitor.LIZLLL(this.imSdkContext, th);
            C20416214nt.LIZ(this.imSdkContext, th);
        }
    }

    public final void z3(ISQLiteDatabase db, DbSchema dbSchema) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(dbSchema, "dbSchema");
        Iterator<T> it = dbSchema.LIZIZ.values().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((TableSchema) it.next()).LIZJ.values().iterator();
            while (it2.hasNext()) {
                db.execSQL(((IndexSchema) it2.next()).LIZ());
            }
        }
    }

    public final void B3(ISQLiteDatabase db, DbSchema dbSchema) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(dbSchema, "dbSchema");
        Iterator<T> it = dbSchema.LIZIZ.values().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((TableSchema) it.next()).LJ.iterator();
            while (it2.hasNext()) {
                db.execSQL((String) it2.next());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create_time_");
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE TABLE IF NOT EXISTS ");
        sb2.append(strRelease);
        sb2.append("(id INTEGER)");
        db.execSQL(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseIMDBHelper(IMSdkContext imSdkContext, DbType dbType, boolean z) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        this.a = dbType;
        this.b = z;
        this.d = "";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS566S0200000_41(this, imSdkContext, 30));
    }

    public static void w3(BaseIMDBHelper baseIMDBHelper, SQLiteDatabaseWCDB2Impl db, String tableName, String columnName, String type) {
        baseIMDBHelper.getClass();
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("ALTER TABLE " + tableName + " ADD COLUMN " + columnName + ' ' + type);
            if ("".length() > 0) {
                sb.append(" DEFAULT ".concat(""));
            }
            db.execSQL(sb.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.bas6", "altsaf2", "java/lang/Throwable", ProfileManager.VERSION);
            baseIMDBHelper.loge("alterSafety", th);
            IMMonitor.LIZLLL(baseIMDBHelper.imSdkContext, th);
            C20416214nt.LIZ(baseIMDBHelper.imSdkContext, th);
        }
    }
}
