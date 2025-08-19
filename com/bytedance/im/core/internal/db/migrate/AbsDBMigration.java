package com.bytedance.im.core.internal.db.migrate;

import O.O;
import X.C20443714sK;
import X.C20443814sL;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.db.DbTask;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.core.Database;
import java.io.File;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes37.dex */
public abstract class AbsDBMigration extends MultiInstanceBaseObject implements Handler.Callback {
    public static final Set<Integer> p;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public volatile long i;
    public volatile boolean j;
    public volatile boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7843m;
    public volatile Database n;
    public boolean o;

    public static final class Companion {
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return g3(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public abstract Map<String, String> n3();

    public abstract Map<String, String> p3();

    public abstract String q3();

    public abstract String r3();

    public abstract String s3();

    public abstract String t3();

    public abstract void w3(ISQLiteDatabase iSQLiteDatabase);

    public final String l3() {
        if (this.o) {
            return "Rollback";
        }
        return "Migrate";
    }

    public final long m3() {
        Object objP3 = getSPUtils().P3(this.b, -1L);
        Intrinsics.checkNotNullExpressionValue(objP3, "getValue(...)");
        return ((Number) objP3).longValue();
    }

    public final long o3() {
        Object objP3 = getSPUtils().P3(this.e, -1L);
        Intrinsics.checkNotNullExpressionValue(objP3, "getValue(...)");
        return ((Number) objP3).longValue();
    }

    public final void x3() {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_split_db_config_migration";
        teaEventMonitorBuilder.LIZ(l3(), "tag");
        teaEventMonitorBuilder.LIZ(this.a, "db_name");
        teaEventMonitorBuilder.LJFF();
    }

    static {
        new Companion();
        p = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(WCDBException.Code.Corrupt.value()), Integer.valueOf(WCDBException.Code.Full.value()), Integer.valueOf(WCDBException.Code.NotADatabase.value())});
    }

    public final void j3() {
        IHostUtils hostUtils = getHostUtils();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger");
        sb.append(l3());
        hostUtils.postTaskAfterBootFinish(StringBuilderCache.release(sb), new ALambdaS872S0100000_41(this, 61));
    }

    public final synchronized void reset() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.h);
        sb.append(" reset");
        logi(StringBuilderCache.release(sb));
        if (this.k) {
            QmiHandler.removeMessages2((Handler) this.f7843m.getValue(), 1);
        }
        this.j = false;
        this.o = false;
        this.k = false;
    }

    public final boolean D3() {
        SPUtils sPUtils = getSPUtils();
        String str = this.c;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) sPUtils.P3(str, bool)).booleanValue()) {
            logi(this.h, "已经迁移完成, 不再配置迁移");
            return false;
        }
        if (((Boolean) getSPUtils().P3(this.d, bool)).booleanValue()) {
            String str2 = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append(" 已经开始过迁移, 则继续配置迁移");
            logi(str2, StringBuilderCache.release(sb));
            return true;
        }
        if (o3() > 0) {
            getSPUtils().remove(this.f);
            getSPUtils().remove(this.e);
            getSPUtils().remove(this.g);
            String str3 = this.h;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.a);
            sb2.append(" 重置回滚状态");
            logi(str3, StringBuilderCache.release(sb2));
        }
        getSPUtils().W4(Boolean.TRUE, this.d);
        getSPUtils().W4(Long.valueOf(System.currentTimeMillis()), this.b);
        String str4 = this.h;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.a);
        sb3.append(" 命中实验, 配置迁移");
        logi(str4, StringBuilderCache.release(sb3));
        x3();
        return true;
    }

    public final boolean E3() {
        SPUtils sPUtils = getSPUtils();
        String str = this.g;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) sPUtils.P3(str, bool)).booleanValue()) {
            String str2 = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append(" 已经回滚完成, 不再配置回滚");
            logi(str2, StringBuilderCache.release(sb));
            return false;
        }
        if (((Boolean) sPUtils.P3(this.f, bool)).booleanValue()) {
            String str3 = this.h;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.a);
            sb2.append(" 已经开始过回滚迁移, 则继续配置回滚");
            logi(str3, StringBuilderCache.release(sb2));
            return true;
        }
        if (m3() > 0) {
            sPUtils.W4(Boolean.TRUE, this.f);
            sPUtils.W4(Long.valueOf(System.currentTimeMillis()), this.e);
            getSPUtils().remove(this.d);
            getSPUtils().remove(this.b);
            getSPUtils().remove(this.c);
            String str4 = this.h;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.a);
            sb3.append(" 开始过迁移, 配置回滚并重置迁移状态");
            logi(str4, StringBuilderCache.release(sb3));
            x3();
            return true;
        }
        String str5 = this.h;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.a);
        sb4.append(" 没有开始过迁移, 不用配置回滚");
        logi(str5, StringBuilderCache.release(sb4));
        return false;
    }

    public final void A3(long j) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_split_db_migration_total_cost";
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "cost_time");
        teaEventMonitorBuilder.LIZ(l3(), "tag");
        teaEventMonitorBuilder.LIZ(this.a, "db_name");
        teaEventMonitorBuilder.LJFF();
    }

    public final void y3(long j) {
        if (IMMonitor.LIZIZ(this.imSdkContext, "im_sdk_split_db_migration_cost", 0.01f)) {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_split_db_migration_cost";
            teaEventMonitorBuilder.LIZ(Long.valueOf(j), "cost_time");
            teaEventMonitorBuilder.LIZ(l3(), "tag");
            teaEventMonitorBuilder.LIZ(this.a, "db_name");
            teaEventMonitorBuilder.LJFF();
        }
    }

    public final synchronized void F3(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!this.k) {
            return;
        }
        if (!this.j) {
            this.j = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.h);
            sb.append(" trigger from [");
            sb.append(from);
            sb.append(']');
            logi(StringBuilderCache.release(sb));
            ((Handler) this.f7843m.getValue()).sendEmptyMessageDelayed(1, 2000L);
        }
    }

    public final boolean g3(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1) {
            if (!this.k) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.h);
                sb.append(" skip step not config migration");
                logi(StringBuilderCache.release(sb));
                return true;
            }
            Database database = this.n;
            if (database != null) {
                if (!database.isMigrated()) {
                    if (k3(database, 100)) {
                        ((Handler) this.f7843m.getValue()).sendEmptyMessageDelayed(1, this.l);
                    }
                    return true;
                }
                String str = this.h;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isMigrated ");
                sb2.append(database.getPath());
                logi(str, StringBuilderCache.release(sb2));
                return true;
            }
            new ALambdaS872S0100000_41(this, 62);
            return true;
        }
        return false;
    }

    public final void C3(ISQLiteDatabase iSQLiteDatabase) {
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl;
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl2;
        if ((iSQLiteDatabase instanceof SQLiteDatabaseWCDB2Impl) && (sQLiteDatabaseWCDB2Impl = (SQLiteDatabaseWCDB2Impl) iSQLiteDatabase) != null) {
            Database innerDB = sQLiteDatabaseWCDB2Impl.b.getInnerDB();
            this.n = innerDB;
            DbTask.f7856m.set(Boolean.TRUE);
            try {
                try {
                    ((SQLiteDatabaseWCDB2Impl) iSQLiteDatabase).beginTransaction();
                    w3(iSQLiteDatabase);
                    ((SQLiteDatabaseWCDB2Impl) iSQLiteDatabase).setTransactionSuccessful();
                    sQLiteDatabaseWCDB2Impl2 = (SQLiteDatabaseWCDB2Impl) iSQLiteDatabase;
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.mig1.AbsDBMigration", "rollback", "java/lang/Throwable", ProfileManager.VERSION);
                        new StringBuilder();
                        loge(O.C(this.h, " rollback error"), th);
                        z3("recreate_table_rollback", th);
                        sQLiteDatabaseWCDB2Impl2 = (SQLiteDatabaseWCDB2Impl) iSQLiteDatabase;
                    } catch (Throwable th2) {
                        try {
                            ((SQLiteDatabaseWCDB2Impl) iSQLiteDatabase).endTransaction();
                            throw th2;
                        } finally {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.mig1.AbsDBMigration", "rollback", "java/lang/Throwable", ProfileManager.VERSION);
                            z3("recreate_table_end_transaction", th);
                        }
                    }
                }
                sQLiteDatabaseWCDB2Impl2.endTransaction();
            } catch (Throwable th3) {
            }
            try {
                try {
                    Intrinsics.checkNotNull(innerDB);
                    i3(innerDB);
                } finally {
                    DbTask.Companion.LIZ();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.mig1.AbsDBMigration", "rollback", "java/lang/Exception", ProfileManager.VERSION);
                z3("configRollback", e);
            }
            return;
        }
        loge(this.h, "not wddb2 impl db");
    }

    public final void h3(Database database) {
        File databasePath;
        Context context = getContext();
        if (context != null && (databasePath = context.getDatabasePath(q3())) != null) {
            if (!databasePath.exists()) {
                String str = this.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("source db file not exists ");
                sb.append(q3());
                logi(str, StringBuilderCache.release(sb));
                getSPUtils().W4(Boolean.TRUE, this.c);
                return;
            }
            String absolutePath = databasePath.getAbsolutePath();
            if (absolutePath == null) {
                return;
            }
            String strR3 = r3();
            Database.setDefaultCipherVersion(Database.CipherVersion.version3);
            String str2 = this.h;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("config migrate ");
            sb2.append(absolutePath);
            sb2.append(" password: ");
            sb2.append(strR3);
            logi(str2, StringBuilderCache.release(sb2));
            byte[] bytes = strR3.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            database.addMigrationSource(absolutePath, bytes, new Database.MigrationFilter() { // from class: com.bytedance.im.core.internal.db.migrate.AbsDBMigration$configMigrate$1
                @Override // com.tencent.wcdb.core.Database.MigrationFilter
                public final void filterMigrate(Database.MigrationInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    if (this.LIZ.n3().containsKey(info.table)) {
                        info.sourceTable = this.LIZ.n3().get(info.table);
                    }
                    AbsDBMigration absDBMigration = this.LIZ;
                    String str3 = absDBMigration.h;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("filterMigrate table:");
                    sb3.append(info.table);
                    sb3.append(" source:");
                    sb3.append(info.sourceTable);
                    absDBMigration.logi(str3, StringBuilderCache.release(sb3));
                }
            });
            database.setNotificationWhenMigrated(new Database.MigrationNotification() { // from class: com.bytedance.im.core.internal.db.migrate.AbsDBMigration$configMigrate$2
                @Override // com.tencent.wcdb.core.Database.MigrationNotification
                public final void onMigrated(Database database2, Database.MigrationInfo migrationInfo) {
                    Intrinsics.checkNotNullParameter(database2, "<unused var>");
                    if (migrationInfo == null) {
                        AbsDBMigration absDBMigration = this.LIZ;
                        absDBMigration.logi(absDBMigration.h, "migrated finish");
                        this.LIZ.getSPUtils().W4(Boolean.TRUE, this.LIZ.c);
                        this.LIZ.A3(System.currentTimeMillis() - this.LIZ.m3());
                        return;
                    }
                    AbsDBMigration absDBMigration2 = this.LIZ;
                    String str3 = absDBMigration2.h;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("migrated table ");
                    sb3.append(migrationInfo.sourceTable);
                    absDBMigration2.logi(str3, StringBuilderCache.release(sb3));
                    this.LIZ.B3(System.currentTimeMillis() - this.LIZ.m3(), migrationInfo.sourceTable);
                }
            });
            k3(database, 1);
            this.k = true;
            logi(this.h, "step once migration");
            j3();
        }
    }

    public final void i3(Database database) {
        File databasePath;
        Context context = getContext();
        if (context != null && (databasePath = context.getDatabasePath(s3())) != null) {
            if (!databasePath.exists()) {
                String str = this.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("source db file not exists ");
                sb.append(s3());
                logi(str, StringBuilderCache.release(sb));
                getSPUtils().W4(Boolean.TRUE, this.g);
                return;
            }
            String absolutePath = databasePath.getAbsolutePath();
            if (absolutePath == null) {
                return;
            }
            String strT3 = t3();
            Database.setDefaultCipherVersion(Database.CipherVersion.version3);
            String str2 = this.h;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("config rollback ");
            sb2.append(absolutePath);
            sb2.append(" password: ");
            sb2.append(strT3);
            logi(str2, StringBuilderCache.release(sb2));
            byte[] bytes = strT3.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            database.addMigrationSource(absolutePath, bytes, new Database.MigrationFilter() { // from class: com.bytedance.im.core.internal.db.migrate.AbsDBMigration$configRollback$1
                @Override // com.tencent.wcdb.core.Database.MigrationFilter
                public final void filterMigrate(Database.MigrationInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    if (this.LIZ.p3().containsKey(info.table)) {
                        info.sourceTable = this.LIZ.p3().get(info.table);
                    }
                    AbsDBMigration absDBMigration = this.LIZ;
                    String str3 = absDBMigration.h;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("filterMigrate rollback table:");
                    sb3.append(info.table);
                    sb3.append(" source:");
                    sb3.append(info.sourceTable);
                    absDBMigration.logi(str3, StringBuilderCache.release(sb3));
                }
            });
            database.setNotificationWhenMigrated(new Database.MigrationNotification() { // from class: com.bytedance.im.core.internal.db.migrate.AbsDBMigration$configRollback$2
                @Override // com.tencent.wcdb.core.Database.MigrationNotification
                public final void onMigrated(Database database2, Database.MigrationInfo migrationInfo) {
                    Intrinsics.checkNotNullParameter(database2, "<unused var>");
                    if (migrationInfo == null) {
                        AbsDBMigration absDBMigration = this.LIZ;
                        absDBMigration.logi(absDBMigration.h, "rollback finish");
                        this.LIZ.getSPUtils().W4(Boolean.TRUE, this.LIZ.g);
                        this.LIZ.A3(System.currentTimeMillis() - this.LIZ.o3());
                        final AbsDBMigration absDBMigration2 = this.LIZ;
                        absDBMigration2.execute("deleteAfterRollback", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.migrate.AbsDBMigration$configRollback$2.1
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                AbsDBMigration absDBMigration3 = absDBMigration2;
                                try {
                                    Context context2 = absDBMigration3.getContext();
                                    if (context2 != null) {
                                        context2.deleteDatabase(absDBMigration3.s3());
                                        new StringBuilder();
                                        context2.deleteDatabase(O.C(absDBMigration3.s3(), "-wal"));
                                        new StringBuilder();
                                        context2.deleteDatabase(O.C(absDBMigration3.s3(), "-shm"));
                                        new StringBuilder();
                                        context2.deleteDatabase(O.C(absDBMigration3.s3(), "-mbak"));
                                        new StringBuilder();
                                        absDBMigration3.logi(O.C(absDBMigration3.h, " deleteAfterRollback ", absDBMigration3.s3()));
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.mig1.AbsDBMigration", "deleteAfterRollback", "java/lang/Exception", ProfileManager.VERSION);
                                    new StringBuilder();
                                    absDBMigration3.loge(O.C(absDBMigration3.h, " delete new db error"), e);
                                    absDBMigration3.z3("deleteDatabase", e);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    AbsDBMigration absDBMigration3 = this.LIZ;
                    String str3 = absDBMigration3.h;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("rollback table ");
                    sb3.append(migrationInfo.sourceTable);
                    absDBMigration3.logi(str3, StringBuilderCache.release(sb3));
                    this.LIZ.B3(System.currentTimeMillis() - this.LIZ.o3(), migrationInfo.sourceTable);
                }
            });
            k3(database, 1);
            this.k = true;
            logi(this.h, "step once rollback");
            j3();
        }
    }

    public final void u3(ISQLiteDatabase iSQLiteDatabase) {
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl;
        SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl2;
        if ((iSQLiteDatabase instanceof SQLiteDatabaseWCDB2Impl) && (sQLiteDatabaseWCDB2Impl = (SQLiteDatabaseWCDB2Impl) iSQLiteDatabase) != null) {
            Database innerDB = sQLiteDatabaseWCDB2Impl.b.getInnerDB();
            this.n = innerDB;
            DbTask.f7856m.set(Boolean.TRUE);
            try {
                try {
                    ((SQLiteDatabaseWCDB2Impl) iSQLiteDatabase).beginTransaction();
                    w3(iSQLiteDatabase);
                    ((SQLiteDatabaseWCDB2Impl) iSQLiteDatabase).setTransactionSuccessful();
                    sQLiteDatabaseWCDB2Impl2 = (SQLiteDatabaseWCDB2Impl) iSQLiteDatabase;
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.mig1.AbsDBMigration", "mig1", "java/lang/Throwable", ProfileManager.VERSION);
                        new StringBuilder();
                        loge(O.C(this.h, " migrate error"), th);
                        z3("recreate_table_migrate", th);
                        sQLiteDatabaseWCDB2Impl2 = (SQLiteDatabaseWCDB2Impl) iSQLiteDatabase;
                    } catch (Throwable th2) {
                        try {
                            ((SQLiteDatabaseWCDB2Impl) iSQLiteDatabase).endTransaction();
                            throw th2;
                        } finally {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.mig1.AbsDBMigration", "mig1", "java/lang/Throwable", ProfileManager.VERSION);
                            z3("recreate_table_end_transaction", th);
                        }
                    }
                }
                sQLiteDatabaseWCDB2Impl2.endTransaction();
            } catch (Throwable th3) {
            }
            try {
                try {
                    Intrinsics.checkNotNull(innerDB);
                    h3(innerDB);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.mig1.AbsDBMigration", "mig1", "java/lang/Exception", ProfileManager.VERSION);
                    new StringBuilder();
                    loge(O.C(this.h, " migrate error"), e);
                    z3("configMigrate", e);
                }
                return;
            } finally {
                DbTask.Companion.LIZ();
            }
        }
        loge(this.h, "not wddb2 impl db");
    }

    public final void B3(long j, String str) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_split_db_migration_table_cost";
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "cost_time");
        teaEventMonitorBuilder.LIZ(l3(), "tag");
        teaEventMonitorBuilder.LIZ(this.a, "db_name");
        teaEventMonitorBuilder.LIZ(str, "table");
        teaEventMonitorBuilder.LJFF();
    }

    public final void z3(String str, Throwable th) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_split_db_migration_error";
        teaEventMonitorBuilder.LIZ(l3(), "tag");
        teaEventMonitorBuilder.LIZ(this.a, "db_name");
        teaEventMonitorBuilder.LIZ(str, "task_name");
        if (th != null) {
            if (th instanceof WCDBException) {
                WCDBException wCDBException = (WCDBException) th;
                teaEventMonitorBuilder.LIZ(wCDBException.toStringForLog(), "wcdb_error_msg");
                WCDBException.Code code = wCDBException.code;
                WCDBException.ExtendCode extendCode = wCDBException.extendCode();
                if (code != null) {
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(code.value()), "wcdb_error_code");
                }
                if (extendCode != null) {
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(extendCode.value()), "extend_error_code");
                }
            } else {
                teaEventMonitorBuilder.LIZ(th.getMessage(), "error_msg");
            }
        }
        teaEventMonitorBuilder.LJFF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsDBMigration(IMSdkContext context, String name) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("kv_migrate_start_time_");
        sb.append(name);
        this.b = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("kv_migrate_finish_");
        sb2.append(name);
        this.c = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("kv_migrate_start_");
        sb3.append(name);
        this.d = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("kv_rollback_start_time_");
        sb4.append(name);
        this.e = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("kv_rollback_start_");
        sb5.append(name);
        this.f = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("kv_rollback_finish_");
        sb6.append(name);
        this.g = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("DBMigration.");
        sb7.append(name);
        this.h = StringBuilderCache.release(sb7);
        this.i = -1L;
        this.l = 2000L;
        this.f7843m = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 287));
    }

    public final boolean k3(Database database, int i) {
        boolean z = true;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            database.stepMigration(i);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.h);
            sb.append(" step");
            sb.append(l3());
            sb.append(" cost ");
            sb.append(jCurrentTimeMillis2);
            logd(StringBuilderCache.release(sb));
            this.l = Math.min(2 * jCurrentTimeMillis2, 2000L);
            y3(jCurrentTimeMillis2);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.mig1.AbsDBMigration", "domig1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.h);
            sb2.append(" doMigrate error");
            loge(StringBuilderCache.release(sb2), e, false);
            z3("stepMigration", e);
            if (e instanceof WCDBException) {
                WCDBException.Code code = ((WCDBException) e).code;
                if (code != null && p.contains(Integer.valueOf(code.value()))) {
                    z = false;
                }
                if (code.value() == WCDBException.Code.NotADatabase.value()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.h);
                    sb3.append(" not database uid:");
                    sb3.append(getUid());
                    sb3.append(" path:");
                    sb3.append(database.getPath());
                    loge(StringBuilderCache.release(sb3));
                }
            }
            return z;
        }
    }

    public final synchronized void v3(C20443814sL getSourceDB, C20443714sK getTargetDB, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(getSourceDB, "getSourceDB");
        Intrinsics.checkNotNullParameter(getTargetDB, "getTargetDB");
        if (!z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.o = z2;
        if (this.i == getUid()) {
            return;
        }
        this.i = getUid();
        if (this.i < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.h);
            sb.append(" invalid uid:");
            sb.append(this.i);
            loge(StringBuilderCache.release(sb));
            z3("invalid_uid", null);
            return;
        }
        if (z) {
            if (!D3()) {
                logi(this.h, "no need migrate");
                return;
            }
            ISQLiteDatabase iSQLiteDatabase = (ISQLiteDatabase) getTargetDB.invoke();
            if (iSQLiteDatabase == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.h);
                sb2.append(" migrate failed get db");
                loge(StringBuilderCache.release(sb2));
                this.i = -1L;
            } else {
                u3(iSQLiteDatabase);
            }
        } else {
            if (!E3()) {
                logi(this.h, "no need rollback");
                return;
            }
            ISQLiteDatabase iSQLiteDatabase2 = getSourceDB.a;
            if (iSQLiteDatabase2 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.h);
                sb3.append(" rollback failed get db");
                loge(StringBuilderCache.release(sb3));
                this.i = -1L;
            } else {
                C3(iSQLiteDatabase2);
            }
        }
    }
}
