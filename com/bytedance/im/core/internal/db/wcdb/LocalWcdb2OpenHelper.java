package com.bytedance.im.core.internal.db.wcdb;

import O.O;
import android.content.Context;
import android.database.DatabaseUtils;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.abtest.FTSDBAbConfig;
import com.bytedance.im.core.client.IMClient;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.delegate.ILocalWcdbOpenHelper;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.exp.ImSdkDiskCleanExp;
import com.bytedance.im.core.exp.ImSdkEnableAutoVacuumExp;
import com.bytedance.im.core.internal.db.base.IMDbHelperMultiInstanceExt;
import com.bytedance.im.core.internal.db.wcdb.LocalWcdb2OpenHelper;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.repair.db.DBRepairModel;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.report.ReportManager;
import com.bytedance.im.core.search.FTSDBAB;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.compat.SQLiteCipherSpec;
import com.tencent.wcdb.compat.SQLiteDatabase;
import com.tencent.wcdb.compat.SQLiteOpenHelper;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.winq.StatementAttach;
import com.tencent.wcdb.winq.StatementDetach;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class LocalWcdb2OpenHelper extends SQLiteOpenHelper implements IOpenHelper, ILocalWcdbOpenHelper {
    public static final int LJIIJ;
    public final SQLiteDatabaseWCDB2Impl LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final MultiInstanceInnerObject LJ;
    public final IMSdkContext LJFF;
    public final LocalDatabaseErrorWCDB2Handler LJI;
    public final DbType LJII;
    public final Database.ExceptionTracer LJIIIIZZ;
    public final Database.BusyTracer LJIIIZ;

    public static class MultiInstanceInnerObject extends MultiInstanceBaseObject {
        public final DBRepairModel g3() {
            return getDBRepairModel();
        }

        public final IMClient h3() {
            return getIMClient();
        }

        public final IIMSdkDBHelper i3() {
            return getIMDBHelper();
        }

        public final IMDbHelperMultiInstanceExt j3() {
            return super.getIMDbHelperMultiInstanceExt();
        }

        public final IMPerfMonitor k3() {
            return super.getIMPerfMonitor();
        }

        public final ReportManager l3() {
            return super.getReportManager();
        }

        public final SPUtils m3() {
            return super.getSPUtils();
        }

        public MultiInstanceInnerObject(IMSdkContext iMSdkContext) {
            super(iMSdkContext);
        }
    }

    public final SQLiteDatabaseWCDB2Impl LIZ() {
        this.LIZ.a = getDatabaseName();
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl = this.LIZ;
        sQLiteDatabaseWCDB2Impl.b = getWritableDatabase();
        return sQLiteDatabaseWCDB2Impl;
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void close() {
        LIZIZ("WCDB2-msg-LocalWcdb2OpenHelper,close");
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl = this.LIZ;
        if (sQLiteDatabaseWCDB2Impl != null) {
            sQLiteDatabaseWCDB2Impl.close();
        }
        Database.globalTraceBusy(null, 0.0d);
    }

    static {
        int blockSizeLong;
        try {
            blockSizeLong = (int) new StatFs(Environment.getDataDirectory().getAbsolutePath()).getBlockSizeLong();
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.wc.LocalWcdb2OpenHelper", "<clinit>", "java/lang/RuntimeException", ProfileManager.VERSION);
            blockSizeLong = 4096;
        }
        LJIIJ = blockSizeLong;
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper
    public final ISQLiteDatabase getIWritableDatabase() {
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl;
        try {
            this.LIZ.a = getDatabaseName();
            ImSdkDiskCleanExp imSdkDiskCleanExp = ImSdkDiskCleanExp.LIZ;
            IMSdkContext iMSdkContext = this.LJFF;
            imSdkDiskCleanExp.getClass();
            if (ImSdkDiskCleanExp.LIZ(iMSdkContext)) {
                try {
                    sQLiteDatabaseWCDB2Impl = this.LIZ;
                    sQLiteDatabaseWCDB2Impl.b = getWritableDatabase();
                } catch (WCDBException e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.wc.LocalWcdb2OpenHelper", "giwridat", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                    this.LJFF.getBridge().onDiskFullDbCorruption(true, "openDB", e, null);
                }
            } else {
                sQLiteDatabaseWCDB2Impl = this.LIZ;
                sQLiteDatabaseWCDB2Impl.b = getWritableDatabase();
            }
            if (this.LJ.h3().getOptions().allowDBReconstructExp) {
                this.LJ.g3().n3("", true);
                LruCache<String, String> lruCache = this.LJ.g3().f7864m;
                if (lruCache != null) {
                    lruCache.evictAll();
                }
            }
            return sQLiteDatabaseWCDB2Impl;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.db.wc.LocalWcdb2OpenHelper", "giwridat", "java/lang/Exception", ProfileManager.VERSION);
            if (this.LJ.h3().getOptions().allowDBReconstructExp) {
                this.LJ.g3().n3(e2.getMessage(), false);
                DBRepairModel dBRepairModelG3 = this.LJ.g3();
                String message = e2.getMessage();
                if (message != null) {
                    LruCache<String, String> lruCache2 = dBRepairModelG3.f7864m;
                    if (lruCache2 != null) {
                        lruCache2.put(message, message);
                    }
                } else {
                    dBRepairModelG3.getClass();
                }
            }
            this.LJ.k3().a4(e2, this.LJII);
            this.LJFF.getIMLogInternal().e("WCDB2-msg-LocalWcdb2OpenHelper,getIWritableDatabase", e2);
            return null;
        }
    }

    /* renamed from: com.bytedance.im.core.internal.db.wcdb.LocalWcdb2OpenHelper$1, reason: invalid class name */
    public class AnonymousClass1 implements Database.ExceptionTracer {
        public AnonymousClass1() {
        }

        @Override // com.tencent.wcdb.core.Database.ExceptionTracer
        public final void onTrace(final WCDBException wCDBException) {
            String stringForLog = wCDBException.toStringForLog();
            if (!TextUtils.isEmpty(stringForLog) && stringForLog.contains("UNIQUE constraint failed")) {
                return;
            }
            LocalWcdb2OpenHelper.this.LJFF.LJFF().LLIIIZ().execute(new Runnable() { // from class: X.14sU
                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    int iValue;
                    LocalWcdb2OpenHelper.AnonymousClass1 anonymousClass1 = this.a;
                    WCDBException wCDBException2 = wCDBException;
                    anonymousClass1.getClass();
                    WCDBException.Level level = wCDBException2.level;
                    WCDBException.Level level2 = WCDBException.Level.Error;
                    if (level != level2 && level != WCDBException.Level.Fatal) {
                        LocalWcdb2OpenHelper.this.LIZIZ(wCDBException2.toStringForLog());
                    } else {
                        LocalWcdb2OpenHelper.this.LJFF.getIMLogInternal().e("WCDBException", wCDBException2);
                    }
                    WCDBException.Level level3 = wCDBException2.level;
                    String strName = "";
                    if (level3 == null) {
                        string = "";
                    } else {
                        string = level3.toString();
                    }
                    WCDBException.Code code = wCDBException2.code;
                    if (code != null) {
                        iValue = code.value();
                    } else {
                        iValue = -1;
                    }
                    String stringForLog2 = wCDBException2.toStringForLog();
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(LocalWcdb2OpenHelper.this.LJFF);
                    teaEventMonitorBuilder.LIZ = "imsdk_wcdb2_error";
                    teaEventMonitorBuilder.LIZ(string, "wcdb_error_level");
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(iValue), "wcdb_error_code");
                    teaEventMonitorBuilder.LIZ(stringForLog2, "wcdb_error_msg");
                    teaEventMonitorBuilder.LIZ(LocalWcdb2OpenHelper.this.getDatabaseName(), "db_name");
                    DbType dbType = LocalWcdb2OpenHelper.this.LJII;
                    if (dbType != null) {
                        strName = dbType.name();
                    }
                    teaEventMonitorBuilder.LIZ(strName, "db_type");
                    WCDBException.Level level4 = wCDBException2.level;
                    if (level4 != level2 && level4 != WCDBException.Level.Fatal) {
                        if (level4 == WCDBException.Level.Warning) {
                            teaEventMonitorBuilder.LJ(0.01f);
                            return;
                        } else if (level4 == WCDBException.Level.Notice) {
                            teaEventMonitorBuilder.LJ(1.0E-4f);
                            return;
                        } else {
                            teaEventMonitorBuilder.LJ(1.0E-6f);
                            return;
                        }
                    }
                    teaEventMonitorBuilder.LJFF();
                }
            });
        }
    }

    /* renamed from: com.bytedance.im.core.internal.db.wcdb.LocalWcdb2OpenHelper$2, reason: invalid class name */
    public class AnonymousClass2 implements Database.BusyTracer {
        public AnonymousClass2() {
        }

        @Override // com.tencent.wcdb.core.Database.BusyTracer
        public final void onTrace(final long j, final String str, final long j2, final String str2) {
            LocalWcdb2OpenHelper.this.LJFF.LJFF().LLIIIZ().execute(new Runnable() { // from class: X.14sS
                @Override // java.lang.Runnable
                public final void run() {
                    LocalWcdb2OpenHelper.AnonymousClass2 anonymousClass2 = this.a;
                    long j3 = j;
                    String str3 = str;
                    long j4 = j2;
                    String str4 = str2;
                    anonymousClass2.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tid=");
                    sb.append(j4);
                    sb.append(",path=");
                    sb.append(str3);
                    sb.append(",tag=");
                    sb.append(j3);
                    String strRelease = StringBuilderCache.release(sb);
                    if (j3 == 2) {
                        LocalWcdb2OpenHelper.this.LJ.l3().o3(str4, j3, str3, strRelease, LocalWcdb2OpenHelper.this.LJII);
                        LocalWcdb2OpenHelper localWcdb2OpenHelper = LocalWcdb2OpenHelper.this;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("WCDB2-msg-LocalWcdb2OpenHelper,onConnectionPoolBusy-msg, sql:");
                        sb2.append(str4);
                        sb2.append(" is waiting,msg:");
                        sb2.append(strRelease);
                        localWcdb2OpenHelper.LIZIZ(StringBuilderCache.release(sb2));
                        return;
                    }
                    LocalWcdb2OpenHelper.this.LJ.k3().q3(j3, str4, str3, strRelease);
                    LocalWcdb2OpenHelper localWcdb2OpenHelper2 = LocalWcdb2OpenHelper.this;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("WCDB2-msg-LocalWcdb2OpenHelper,onConnectionPoolBusy-contact, sql:");
                    sb3.append(str4);
                    sb3.append(" is waiting,msg:");
                    sb3.append(strRelease);
                    localWcdb2OpenHelper2.LIZIZ(StringBuilderCache.release(sb3));
                }
            });
        }
    }

    /* renamed from: com.bytedance.im.core.internal.db.wcdb.LocalWcdb2OpenHelper$3, reason: invalid class name */
    public class AnonymousClass3 implements Database.PerformanceTracer {
        public AnonymousClass3() {
        }

        @Override // com.tencent.wcdb.core.Database.PerformanceTracer
        public final void onTrace(final long j, final String str, final long j2, final String str2, final Database.PerformanceInfo performanceInfo) {
            LocalWcdb2OpenHelper.this.LJFF.LJFF().LLIIIZ().execute(new Runnable() { // from class: X.14sO
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    LocalWcdb2OpenHelper.AnonymousClass3 anonymousClass3 = this.a;
                    long j3 = j;
                    String str3 = str;
                    long j4 = j2;
                    String str4 = str2;
                    Database.PerformanceInfo performanceInfo2 = performanceInfo;
                    anonymousClass3.getClass();
                    long millis = TimeUnit.NANOSECONDS.toMillis(performanceInfo2.costInNanoseconds);
                    int sqlStatementType = DatabaseUtils.getSqlStatementType(str4);
                    if (millis >= 1500 || (LocalWcdb2OpenHelper.this.LJFF.isDebug() && millis > 50)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("WCDB2-msg-LocalWcdb2OpenHelper,_DBTag=");
                        sb.append(j3);
                        sb.append("_handleId=");
                        sb.append(j4);
                        sb.append("_path=");
                        sb.append(str3);
                        sb.append("_cost");
                        sb.append(millis);
                        sb.append("ms_sql=");
                        sb.append(str4);
                        LocalWcdb2OpenHelper.this.LJFF.getIMLogInternal().i(StringBuilderCache.release(sb));
                    }
                    ReportManager reportManagerL3 = LocalWcdb2OpenHelper.this.LJ.l3();
                    if (reportManagerL3.getIMClient().getOptions().reportDBMetricByTea) {
                        IMPerfMonitor iMPerfMonitor = reportManagerL3.getIMPerfMonitor();
                        if (IMMonitor.LIZIZ(iMPerfMonitor.imSdkContext, "im_sdk_db_sql_cost", 5.0E-4f)) {
                            if (!iMPerfMonitor.getIMDBManager().o3() && !iMPerfMonitor.getIMDBHelper().isEncrypt()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                            teaEventMonitorBuilder.LIZ = "im_sdk_db_sql_cost";
                            teaEventMonitorBuilder.LIZ(str4, "tag");
                            teaEventMonitorBuilder.LIZ(Long.valueOf(millis), "cost_time");
                            teaEventMonitorBuilder.LIZ(Integer.valueOf(sqlStatementType), "type");
                            teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "encrypted");
                            teaEventMonitorBuilder.LIZIZ(iMPerfMonitor.h3());
                            teaEventMonitorBuilder.LIZ(Long.valueOf(j3), "database_tag");
                            teaEventMonitorBuilder.LIZ(str3, "database_path");
                            teaEventMonitorBuilder.LJFF();
                        }
                    }
                }
            });
        }
    }

    public final void LIZIZ(String str) {
        this.LJFF.getIMLogInternal().i(str);
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WCDB2-msg-LocalWcdb2OpenHelper,onOpen ");
        sb.append(sQLiteDatabase.getPath());
        LIZIZ(StringBuilderCache.release(sb));
        IIMSdkDBHelper iIMSdkDBHelperI3 = this.LJ.i3();
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl = this.LIZ;
        sQLiteDatabaseWCDB2Impl.b = sQLiteDatabase;
        iIMSdkDBHelperI3.LLJJLIIIJLLLLLLLZ(sQLiteDatabaseWCDB2Impl);
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        LIZIZ("WCDB2-msg-LocalWcdb2OpenHelper,onConfigure");
        Database innerDB = sQLiteDatabase.getInnerDB();
        ImSdkEnableAutoVacuumExp imSdkEnableAutoVacuumExp = ImSdkEnableAutoVacuumExp.LIZ;
        IMSdkContext iMSdkContext = this.LJFF;
        imSdkEnableAutoVacuumExp.getClass();
        if (ImSdkEnableAutoVacuumExp.LIZ(iMSdkContext)) {
            innerDB.enableAutoVacuum(false);
        }
        FTSDBAbConfig fTSDBAbConfigLIZ = FTSDBAB.LIZ(this.LJFF);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WCDB2-msg-LocalWcdb2OpenHelper, addTokenizer ");
        sb.append(fTSDBAbConfigLIZ.LIZJ());
        LIZIZ(StringBuilderCache.release(sb));
        if (fTSDBAbConfigLIZ.LIZJ() != null) {
            innerDB.addTokenizer(fTSDBAbConfigLIZ.LIZJ());
        }
        innerDB.setTag(2L);
        Database.globalTraceBusy(this.LJIIIZ, 30000.0d);
        innerDB.enableAutoBackup(true);
        innerDB.traceException(this.LJIIIIZZ);
        innerDB.setFullSQLTraceEnable(this.LJFF.isDebug());
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        File databasePath;
        long jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WCDB2-msg-LocalWcdb2OpenHelper,onCreate mEncrypted:");
        sb.append(this.LIZJ);
        sb.append(", mOldDatabaseName:");
        sb.append(this.LIZIZ);
        LIZIZ(StringBuilderCache.release(sb));
        this.LIZ.a = getDatabaseName();
        this.LIZ.b = sQLiteDatabase;
        if (this.LIZJ && !TextUtils.isEmpty(this.LIZIZ)) {
            IMDbHelperMultiInstanceExt iMDbHelperMultiInstanceExtJ3 = this.LJ.j3();
            String str = this.LIZIZ;
            Context context = iMDbHelperMultiInstanceExtJ3.getIMClient().getContext();
            if (context != null && (databasePath = context.getDatabasePath(str)) != null && databasePath.exists() && this.LIZLLL) {
                SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("WCDB2-msg-LocalWcdb2OpenHelper,migrate start with encrypted:");
                sb2.append(this.LIZJ);
                LIZIZ(StringBuilderCache.release(sb2));
                long length = databasePath.length();
                try {
                    this.LJ.i3().onMigrateStart();
                    SPUtils sPUtilsM3 = this.LJ.m3();
                    sPUtilsM3.a.putBoolean(sPUtilsM3.f4("key_msg_db_migrate_start"), true);
                    SPUtils sPUtilsM32 = this.LJ.m3();
                    sPUtilsM32.a.putBoolean(sPUtilsM32.f4("msg_db_migrate_success"), false);
                    SPUtils sPUtilsM33 = this.LJ.m3();
                    sPUtilsM33.a.putLong(sPUtilsM33.f4("msg_db_migrate_count"), Long.valueOf(sPUtilsM33.G3() + 1));
                    SPUtils sPUtilsM34 = this.LJ.m3();
                    sPUtilsM34.a.putLong(sPUtilsM34.f4("msg_db_migrate_time"), Long.valueOf(System.currentTimeMillis()));
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseWCDB2Impl.b;
                    sQLiteDatabase2.endTransaction();
                    Database innerDB = sQLiteDatabase2.getInnerDB();
                    StatementAttach statementAttach = new StatementAttach();
                    statementAttach.attach(databasePath.getPath());
                    statementAttach.key("");
                    statementAttach.as("old");
                    innerDB.execute(statementAttach);
                    if (this.LJ.h3().getOptions().enableWal) {
                        sQLiteDatabase2.beginTransactionNonExclusive();
                    } else {
                        sQLiteDatabase2.beginTransaction();
                    }
                    com.tencent.wcdb.compat.DatabaseUtils.stringForQuery(sQLiteDatabase2, "SELECT sqlcipher_export('main', 'old');", null);
                    sQLiteDatabase2.setTransactionSuccessful();
                    sQLiteDatabase2.endTransaction();
                    int iLongForQuery = (int) com.tencent.wcdb.compat.DatabaseUtils.longForQuery(sQLiteDatabase2, "PRAGMA old.user_version;", null);
                    Database innerDB2 = sQLiteDatabase2.getInnerDB();
                    StatementDetach statementDetach = new StatementDetach();
                    statementDetach.detach("old");
                    innerDB2.execute(statementDetach);
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    try {
                        HashMap map = new HashMap();
                        map.put("cost_time", Long.valueOf(jCurrentTimeMillis));
                        map.put("db_size", Long.valueOf(length));
                        this.LJ.k3().C3("migrate", "0", map, "", this.LIZJ);
                        SPUtils sPUtilsM35 = this.LJ.m3();
                        sPUtilsM35.a.putBoolean(sPUtilsM35.f4("msg_db_migrate_success"), true);
                        this.LJ.i3().onMigrateEnd(true);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("WCDB2-msg-LocalWcdb2OpenHelper,migrate finish: costTime:");
                        sb3.append(jCurrentTimeMillis);
                        sb3.append(", dbSize:");
                        sb3.append(length);
                        LIZIZ(StringBuilderCache.release(sb3));
                        if (this.LJ.h3().getOptions().enableWal) {
                            sQLiteDatabase2.beginTransactionNonExclusive();
                        } else {
                            sQLiteDatabase2.beginTransaction();
                        }
                        int dBVersion = this.LJFF.getIMDBHelper().getDBVersion();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("WCDB2-msg-LocalWcdb2OpenHelper,after migrate, oldVersion:");
                        sb4.append(iLongForQuery);
                        sb4.append(", newVersion:");
                        sb4.append(dBVersion);
                        LIZIZ(StringBuilderCache.release(sb4));
                        if (iLongForQuery > dBVersion) {
                            this.LJ.i3().onDowngrade(sQLiteDatabaseWCDB2Impl, iLongForQuery, dBVersion);
                        } else if (iLongForQuery < dBVersion) {
                            this.LJ.i3().onUpgrade(sQLiteDatabaseWCDB2Impl, iLongForQuery, dBVersion);
                        }
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.wc.LocalWcdb2OpenHelper", "mig1", "java/lang/Throwable", ProfileManager.VERSION);
                        this.LJ.i3().onMigrateEnd(false);
                        HashMap map2 = new HashMap();
                        map2.put("cost_time", Long.valueOf(jCurrentTimeMillis));
                        map2.put("db_size", Long.valueOf(length));
                        this.LJ.k3().D3("migrate", ProfileManager.VERSION, this.LIZJ, false, th.getMessage(), true, map2);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("WCDB2-msg-LocalWcdb2OpenHelper,migrate failed encrypted:");
                        sb5.append(this.LIZJ);
                        this.LJFF.getIMLogInternal().e(StringBuilderCache.release(sb5), th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    jCurrentTimeMillis = 0;
                }
            } else {
                this.LJ.i3().onCreate(this.LIZ);
            }
        } else {
            this.LJ.i3().onCreate(this.LIZ);
        }
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper
    public final Pair<Boolean, String> doReconstructDB(String str, Function1<Integer, Unit> function1) {
        LIZIZ("WCDB2-msg-LocalWcdb2OpenHelper,doReconstructDB start");
        if (this.LJI.b.get()) {
            return new Pair<>(Boolean.FALSE, "LocalWcdb2OpenHelper doReconstructDB Failed, DB is Repairing");
        }
        this.LJI.b.set(true);
        try {
            close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.wc.LocalWcdb2OpenHelper", "doReconstructDB", "java/lang/Throwable", ProfileManager.VERSION);
            this.LJFF.getIMLogInternal().e("WCDB2-msg-LocalWcdb2OpenHelper,doReconstructDB close db failed");
        }
        this.LJ.h3().reconstruct(str, function1);
        LIZIZ(O.C("WCDB2-msg-LocalWcdb2OpenHelper,doReconstructDB end", str));
        this.LJI.b.set(false);
        return new Pair<>(Boolean.TRUE, "");
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        LIZIZ("WCDB2-msg-LocalWcdb2OpenHelper,onUpgrade");
        this.LIZ.a = getDatabaseName();
        IIMSdkDBHelper iIMSdkDBHelperI3 = this.LJ.i3();
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl = this.LIZ;
        sQLiteDatabaseWCDB2Impl.b = sQLiteDatabase;
        iIMSdkDBHelperI3.onUpgrade(sQLiteDatabaseWCDB2Impl, i, i2);
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.LJFF.getIMLogInternal().e("WCDB2-msg-LocalWcdb2OpenHelper,onDowngrade");
        this.LIZ.a = getDatabaseName();
        IIMSdkDBHelper iIMSdkDBHelperI3 = this.LJ.i3();
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl = this.LIZ;
        sQLiteDatabaseWCDB2Impl.b = sQLiteDatabase;
        iIMSdkDBHelperI3.onDowngrade(sQLiteDatabaseWCDB2Impl, i, i2);
    }

    public LocalWcdb2OpenHelper(IMSdkContext iMSdkContext, Context context, String str, int i, DbType dbType) {
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        sQLiteCipherSpec.setPageSize(LJIIJ);
        super(context, str, null, sQLiteCipherSpec, i, iMSdkContext.LJIJ());
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJIIIIZZ = new AnonymousClass1();
        this.LJIIIZ = new AnonymousClass2();
        new AnonymousClass3();
        this.LJFF = iMSdkContext;
        this.LJI = iMSdkContext.LJIJ();
        this.LJ = new MultiInstanceInnerObject(iMSdkContext);
        this.LIZ = new SQLiteDatabaseWCDB2Impl(iMSdkContext, null, dbType);
        this.LJII = dbType;
        LIZIZ("WCDB2-msg-LocalWcdb2OpenHelper,constructor, not encrypted");
        this.LIZIZ = str;
    }

    public LocalWcdb2OpenHelper(IMSdkContext iMSdkContext, Context context, String str, byte[] bArr, int i, DbType dbType) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypted_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        sQLiteCipherSpec.setPageSize(LJIIJ);
        super(context, strRelease, bArr, sQLiteCipherSpec, i, iMSdkContext.LJIJ());
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJIIIIZZ = new AnonymousClass1();
        this.LJIIIZ = new AnonymousClass2();
        new AnonymousClass3();
        this.LJFF = iMSdkContext;
        this.LJI = iMSdkContext.LJIJ();
        this.LJ = new MultiInstanceInnerObject(iMSdkContext);
        this.LIZ = new SQLiteDatabaseWCDB2Impl(iMSdkContext, null, dbType);
        this.LJII = dbType;
        LIZIZ("WCDB2-msg-LocalWcdb2OpenHelper,constructor, encrypted");
        this.LIZIZ = str;
        this.LIZJ = true;
    }

    public LocalWcdb2OpenHelper(IMSdkContext iMSdkContext, Context context, String str, byte[] bArr, int i, boolean z, DbType dbType) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypted_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        sQLiteCipherSpec.setPageSize(LJIIJ);
        super(context, strRelease, bArr, sQLiteCipherSpec, i, iMSdkContext.LJIJ());
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJIIIIZZ = new AnonymousClass1();
        this.LJIIIZ = new AnonymousClass2();
        new AnonymousClass3();
        this.LJFF = iMSdkContext;
        this.LJI = iMSdkContext.LJIJ();
        this.LJ = new MultiInstanceInnerObject(iMSdkContext);
        this.LIZ = new SQLiteDatabaseWCDB2Impl(iMSdkContext, null, dbType);
        this.LJII = dbType;
        LIZIZ("WCDB2-msg-LocalWcdb2OpenHelper,constructor, encrypted");
        this.LIZLLL = z;
        this.LIZIZ = str;
        this.LIZJ = true;
    }
}
