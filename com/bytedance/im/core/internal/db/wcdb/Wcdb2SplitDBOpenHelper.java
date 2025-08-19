package com.bytedance.im.core.internal.db.wcdb;

import X.C20445014sX;
import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.splitdb.repair.SplitDBRepairModel;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.report.ReportManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.compat.DatabaseErrorHandler;
import com.tencent.wcdb.compat.SQLiteCipherSpec;
import com.tencent.wcdb.compat.SQLiteDatabase;
import com.tencent.wcdb.compat.SQLiteOpenHelper;
import com.tencent.wcdb.core.Database;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public final class Wcdb2SplitDBOpenHelper extends SQLiteOpenHelper implements IOpenHelper {
    public final IMSdkContext LIZ;
    public final BaseIMDBHelper LIZIZ;
    public final DbType LIZJ;
    public final Lazy LIZLLL;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final SQLiteDatabaseWCDB2Impl LIZ() {
        return (SQLiteDatabaseWCDB2Impl) this.LIZLLL.getValue();
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void close() {
        Database.globalTraceBusy(null, 0.0d);
        LIZ().i3();
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper
    public final ISQLiteDatabase getIWritableDatabase() {
        try {
            SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2ImplLIZ = LIZ();
            sQLiteDatabaseWCDB2ImplLIZ.b = getWritableDatabase();
            sQLiteDatabaseWCDB2ImplLIZ.a = getDatabaseName();
            if (this.LIZ.LJIIIZ.getOptions().allowDBReconstructExp) {
                IMSdkContext iMSdkContext = this.LIZ;
                iMSdkContext.getClass();
                ((SplitDBRepairModel) iMSdkContext.LJIILJJIL(SplitDBRepairModel.class)).m3("", true);
                IMSdkContext iMSdkContext2 = this.LIZ;
                iMSdkContext2.getClass();
                LruCache<String, String> lruCache = ((SplitDBRepairModel) iMSdkContext2.LJIILJJIL(SplitDBRepairModel.class)).b;
                if (lruCache != null) {
                    lruCache.evictAll();
                }
            }
            return sQLiteDatabaseWCDB2ImplLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.wc.Wcdb2SplitDBOpenHelper", "giwridat", "java/lang/Exception", ProfileManager.VERSION);
            if (this.LIZ.LJIIIZ.getOptions().allowDBReconstructExp) {
                IMSdkContext iMSdkContext3 = this.LIZ;
                iMSdkContext3.getClass();
                ((SplitDBRepairModel) iMSdkContext3.LJIILJJIL(SplitDBRepairModel.class)).m3(e.getMessage(), false);
                IMSdkContext iMSdkContext4 = this.LIZ;
                iMSdkContext4.getClass();
                SplitDBRepairModel splitDBRepairModel = (SplitDBRepairModel) iMSdkContext4.LJIILJJIL(SplitDBRepairModel.class);
                String message = e.getMessage();
                if (message != null) {
                    LruCache<String, String> lruCache2 = splitDBRepairModel.b;
                    if (lruCache2 != null) {
                        lruCache2.put(message, message);
                    }
                } else {
                    splitDBRepairModel.getClass();
                }
            }
            this.LIZ.getIIMUtilService().getIMPerfMonitor().a4(e, this.LIZJ);
            this.LIZ.getIMLogInternal().e("getIWritableDatabase", e);
            return null;
        }
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            LIZ().b = sQLiteDatabase;
            LIZ().a = getDatabaseName();
            this.LIZIZ.onCreate(LIZ());
        }
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        Database innerDB;
        super.onConfigure(sQLiteDatabase);
        LIZ().b = sQLiteDatabase;
        LIZ().a = getDatabaseName();
        IMLogInternal iMLogInternal = this.LIZ.getIMLogInternal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigure_splitDb_name=");
        sb.append(getDatabaseName());
        iMLogInternal.i(StringBuilderCache.release(sb));
        if (sQLiteDatabase != null && (innerDB = sQLiteDatabase.getInnerDB()) != null) {
            innerDB.setTag(4L);
            innerDB.enableAutoBackup(true);
            innerDB.setFullSQLTraceEnable(this.LIZ.isDebug());
            Database.globalTraceBusy(new Database.BusyTracer() { // from class: com.bytedance.im.core.internal.db.wcdb.Wcdb2SplitDBOpenHelper$onConfigure$busyTracer$1
                @Override // com.tencent.wcdb.core.Database.BusyTracer
                public final void onTrace(long j, String path, long j2, String sql) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    Intrinsics.checkNotNullParameter(sql, "sql");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tid=");
                    sb2.append(j2);
                    sb2.append(",path=");
                    sb2.append(path);
                    sb2.append(",tag=");
                    sb2.append(j);
                    String strRelease = StringBuilderCache.release(sb2);
                    if (j == 4) {
                        IMSdkContext iMSdkContext = this.LIZ.LIZ;
                        iMSdkContext.getClass();
                        ((ReportManager) iMSdkContext.LJIILJJIL(ReportManager.class)).o3(sql, j, path, strRelease, this.LIZ.LIZJ);
                        IMLogInternal iMLogInternal2 = this.LIZ.LIZ.getIMLogInternal();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("WCDB2-Wcdb2SplitDBOpenHelper, onConnectionPoolBusy-msg, sql:");
                        sb3.append(sql);
                        sb3.append(" is waiting,msg:");
                        sb3.append(strRelease);
                        iMLogInternal2.i(StringBuilderCache.release(sb3));
                        return;
                    }
                    this.LIZ.LIZ.getIIMUtilService().getIMPerfMonitor().q3(j, sql, path, strRelease);
                    IMLogInternal iMLogInternal3 = this.LIZ.LIZ.getIMLogInternal();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("WCDB2-Wcdb2SplitDBOpenHelper, onConnectionPoolBusy-contact, sql:");
                    sb4.append(sql);
                    sb4.append(" is waiting,msg:");
                    sb4.append(strRelease);
                    iMLogInternal3.i(StringBuilderCache.release(sb4));
                }
            }, 30000.0d);
            innerDB.traceException(new Database.ExceptionTracer() { // from class: com.bytedance.im.core.internal.db.wcdb.Wcdb2SplitDBOpenHelper.onConfigure.1
                @Override // com.tencent.wcdb.core.Database.ExceptionTracer
                public final void onTrace(WCDBException exception) {
                    String string;
                    int iValue;
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    String stringForLog = exception.toStringForLog();
                    Intrinsics.checkNotNullExpressionValue(stringForLog, "toStringForLog(...)");
                    if (!TextUtils.isEmpty(stringForLog) && StringsKt__StringsKt.contains$default((CharSequence) stringForLog, (CharSequence) "UNIQUE constraint failed", false, 2, (Object) null)) {
                        return;
                    }
                    WCDBException.Level level = exception.level;
                    if (level != WCDBException.Level.Error && level != WCDBException.Level.Fatal) {
                        Wcdb2SplitDBOpenHelper.this.LIZ.getIMLogInternal().i(exception.toStringForLog());
                    } else {
                        Wcdb2SplitDBOpenHelper.this.LIZ.getIMLogInternal().e("WCDBException", exception);
                    }
                    WCDBException.Level level2 = exception.level;
                    if (level2 != null) {
                        string = level2.toString();
                    } else {
                        string = "";
                    }
                    Intrinsics.checkNotNull(string);
                    WCDBException.Code code = exception.code;
                    if (code != null) {
                        iValue = code.value();
                    } else {
                        iValue = -1;
                    }
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(Wcdb2SplitDBOpenHelper.this.LIZ);
                    teaEventMonitorBuilder.LIZ = "imsdk_wcdb2_error";
                    teaEventMonitorBuilder.LIZ(string, "wcdb_error_level");
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(iValue), "wcdb_error_code");
                    teaEventMonitorBuilder.LIZ(stringForLog, "wcdb_error_msg");
                    teaEventMonitorBuilder.LIZ(Wcdb2SplitDBOpenHelper.this.getDatabaseName(), "db_name");
                    teaEventMonitorBuilder.LIZ(Wcdb2SplitDBOpenHelper.this.LIZJ.name(), "db_type");
                    WCDBException.Level level3 = exception.level;
                    if (level3 != null) {
                        int i = C20445014sX.LIZ[level3.ordinal()];
                        if (i != 1 && i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    teaEventMonitorBuilder.LJ(1.0E-4f);
                                    return;
                                }
                            } else {
                                teaEventMonitorBuilder.LJ(0.01f);
                                return;
                            }
                        } else {
                            teaEventMonitorBuilder.LJFF();
                            return;
                        }
                    }
                    teaEventMonitorBuilder.LJ(1.0E-6f);
                }
            });
        }
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper
    public final Pair<Boolean, String> doReconstructDB(String str, Function1<? super Integer, Unit> repairedDbState) {
        Intrinsics.checkNotNullParameter(repairedDbState, "repairedDbState");
        return new Pair<>(Boolean.TRUE, "");
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        super.onDowngrade(sQLiteDatabase, i, i2);
        this.LIZIZ.onDowngrade(LIZ(), i, i2);
    }

    @Override // com.tencent.wcdb.compat.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            BaseIMDBHelper baseIMDBHelper = this.LIZIZ;
            SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2ImplLIZ = LIZ();
            baseIMDBHelper.getClass();
            try {
                baseIMDBHelper.K3(sQLiteDatabaseWCDB2ImplLIZ, i, i2);
                baseIMDBHelper.getIMPerfMonitor().F3(null, true, true, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.bas6", "oupg", "java/lang/Throwable", ProfileManager.VERSION);
                baseIMDBHelper.getIMPerfMonitor().F3(th, false, true, true);
                throw th;
            }
        }
    }

    public Wcdb2SplitDBOpenHelper(IMSdkContext imSdkContext, BaseIMDBHelper imDbHelper, Context context, String name, byte[] bArr, int i, DbType dbType, DatabaseErrorHandler databaseErrorHandler) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(imDbHelper, "imDbHelper");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        sQLiteCipherSpec.setPageSize(LocalWcdb2OpenHelper.LJIIJ);
        super(context, name, bArr, sQLiteCipherSpec, i, databaseErrorHandler);
        this.LIZ = imSdkContext;
        this.LIZIZ = imDbHelper;
        this.LIZJ = dbType;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 72));
    }
}
