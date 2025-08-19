package com.ss.android.ugc.aweme.localize.data.database.wcdb;

import X.C20445214sZ;
import X.C376570Eiq;
import X.C376760Ej9;
import X.C376950EjS;
import X.C376970EjU;
import X.C377670Ekc;
import X.C377820Ekr;
import X.C378060ElF;
import X.C380580EpJ;
import X.InterfaceC376580Eir;
import X.InterfaceC377640EkZ;
import X.InterfaceC378030ElC;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.localize.common.mob.DbMobOperateMobBuilder;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.orm.TableBinding;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.ALambdaS137S1200000_8;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS90S1200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class WCDBDatabase implements InterfaceC376580Eir {
    public final String LIZ;
    public final InterfaceC378030ElC LIZIZ;
    public final Lazy LIZJ;
    public final ConcurrentHashMap<String, TableBinding<?>> LIZLLL;

    @Override // X.InterfaceC376580Eir
    public final C377670Ekc<Unit> close() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C377670Ekc<Unit> c377670EkcLJI = LJI(new ALambdaS839S0100000_8(this, 316));
        DbMobOperateMobBuilder dbMobOperateMobBuilder = new DbMobOperateMobBuilder("db");
        dbMobOperateMobBuilder.LIZJ = "close";
        dbMobOperateMobBuilder.LIZLLL = SystemClock.elapsedRealtime() - jElapsedRealtime;
        dbMobOperateMobBuilder.LIZ(c377670EkcLJI, false);
        return c377670EkcLJI;
    }

    public final Database LJ() {
        C377670Ekc<?> c377670EkcLIZ;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Database database = new Database(AppContextManager.INSTANCE.getApplicationContext().getDatabasePath(this.LIZ).getAbsolutePath());
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = "relation_user_center_passphrase".getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        database.setCipherKey(bytes, 4096, Database.CipherVersion.version4);
        C377670Ekc<?> c377670EkcLJI = LJI(new ALambdaS839S0100000_8(database, 317));
        DbMobOperateMobBuilder dbMobOperateMobBuilder = new DbMobOperateMobBuilder("db");
        dbMobOperateMobBuilder.LIZJ = "create";
        dbMobOperateMobBuilder.LIZLLL = SystemClock.elapsedRealtime() - jElapsedRealtime;
        boolean zLIZ = dbMobOperateMobBuilder.LIZ(c377670EkcLJI, false);
        List<C376760Ej9> listLIZIZ = this.LIZIZ.LIZIZ();
        C376950EjS c376950EjSLIZ = LocalizeLog.LIZ();
        C376970EjU c376970EjU = C376970EjU.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createTables for db:");
        sb.append(this.LIZ);
        sb.append(", tableCount:");
        sb.append(listLIZIZ.size());
        c376950EjSLIZ.LIZ(c376970EjU, StringBuilderCache.release(sb));
        for (C376760Ej9 c376760Ej9 : listLIZIZ) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            TableBinding<?> tableBindingLJFF = LJFF(c376760Ej9);
            String table = c376760Ej9.LIZ;
            if (tableBindingLJFF != null) {
                c377670EkcLIZ = LJI(new ALambdaS137S1200000_8(database, (Database) table, (String) tableBindingLJFF, (TableBinding<?>) 4));
                c377670EkcLIZ.LIZLLL(new ALambdaS90S1200000_8((TableBinding) tableBindingLJFF, (TableBinding<?>) table, (String) this, (WCDBDatabase) 4));
                ALambdaS134S1100000_8 aLambdaS134S1100000_8 = new ALambdaS134S1100000_8(this, table, 14);
                LocalizeDbException localizeDbException = c377670EkcLIZ.LIZIZ;
                if (!c377670EkcLIZ.LIZJ() && localizeDbException != null) {
                    aLambdaS134S1100000_8.invoke(localizeDbException);
                }
            } else {
                this.LIZIZ.LIZ(table, false);
                LocalizeLog.LIZLLL(table).LIZ(C376970EjU.LIZIZ, "create table failed, getTableBinding null");
                c377670EkcLIZ = C377820Ekr.LIZ(new LocalizeDbException("getTableBinding null", -2));
            }
            Lazy<SecureRandom> lazy = DbMobOperateMobBuilder.LJ;
            Intrinsics.checkNotNullParameter(table, "table");
            DbMobOperateMobBuilder dbMobOperateMobBuilder2 = new DbMobOperateMobBuilder("table");
            dbMobOperateMobBuilder2.LIZIZ = table;
            dbMobOperateMobBuilder2.LIZJ = "create";
            dbMobOperateMobBuilder2.LIZLLL = SystemClock.elapsedRealtime() - jElapsedRealtime2;
            dbMobOperateMobBuilder2.LIZ(c377670EkcLIZ, zLIZ);
        }
        database.traceException(new Database.ExceptionTracer() { // from class: X.0ElD
            @Override // com.tencent.wcdb.core.Database.ExceptionTracer
            public final void onTrace(WCDBException it) {
                String string;
                Intrinsics.checkNotNullParameter(it, "it");
                LocalizeDbException exception = C20445214sZ.LIZ(it);
                C378070ElG c378070ElG = new C378070ElG();
                String str = this.LIZ.LIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c378070ElG.LIZ = str;
                Intrinsics.checkNotNullParameter(exception, "exception");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("error_code", Integer.valueOf(exception.getErrorCode()));
                String message = exception.getMessage();
                String str2 = "";
                if (message == null) {
                    message = "";
                }
                linkedHashMap.put("error_msg", message);
                WCDBException.Level level = it.level;
                if (level != null && (string = level.toString()) != null) {
                    str2 = string;
                }
                linkedHashMap.put("error_level", str2);
                linkedHashMap.put("db_name", c378070ElG.LIZ);
                OutAbilityKt.LIZ().LIZJ("uc_db_global_error_track", linkedHashMap);
            }
        });
        return database;
    }

    public final TableBinding<?> LJFF(C376760Ej9 c376760Ej9) {
        TableBinding<?> tableBindingPutIfAbsent;
        ConcurrentHashMap<String, TableBinding<?>> concurrentHashMap = this.LIZLLL;
        String str = c376760Ej9.LIZ;
        TableBinding<?> tableBindingLIZ = concurrentHashMap.get(str);
        if (tableBindingLIZ == null && (tableBindingPutIfAbsent = concurrentHashMap.putIfAbsent(str, (tableBindingLIZ = C380580EpJ.LIZ(c376760Ej9)))) != null) {
            tableBindingLIZ = tableBindingPutIfAbsent;
        }
        return tableBindingLIZ;
    }

    @Override // X.InterfaceC376580Eir
    public final C377670Ekc<Unit> LIZ(String tableName) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C377670Ekc<Unit> c377670EkcLJI = LJI(new ALambdaS184S1100000_8(this, tableName, 9));
        Lazy<SecureRandom> lazy = DbMobOperateMobBuilder.LJ;
        DbMobOperateMobBuilder dbMobOperateMobBuilder = new DbMobOperateMobBuilder("table");
        dbMobOperateMobBuilder.LIZIZ = tableName;
        dbMobOperateMobBuilder.LIZJ = "delete";
        dbMobOperateMobBuilder.LIZLLL = SystemClock.elapsedRealtime() - jElapsedRealtime;
        dbMobOperateMobBuilder.LIZ(c377670EkcLJI, false);
        return c377670EkcLJI;
    }

    public static C377670Ekc LJI(Function0 function0) {
        Object objCreateFailure;
        LocalizeDbException localizeDbException;
        try {
            objCreateFailure = function0.invoke();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.dat.dat1.wc.WCDBDatabase", "runAction", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return C377820Ekr.LIZIZ(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            return C377820Ekr.LIZ(C20445214sZ.LIZ(thM1869exceptionOrNullimpl));
        }
        Throwable runtimeException = new RuntimeException("failed");
        if (runtimeException instanceof LocalizeDbException) {
            localizeDbException = (LocalizeDbException) runtimeException;
        } else {
            String message = runtimeException.getMessage();
            if (message == null) {
                message = "";
            }
            localizeDbException = new LocalizeDbException(message, 0);
        }
        return new C377670Ekc(null, localizeDbException);
    }

    @Override // X.InterfaceC376580Eir
    public final List<C378060ElF> LIZJ(String sql) throws LocalizeDbException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(sql, "sql");
        try {
            objCreateFailure = new ALambdaS184S1100000_8(this, sql, 10).invoke();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.dat.dat1.wc.WCDBDatabase", "runDbActionByThrow", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                List<Value[]> list = (List) objCreateFailure;
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (Value[] valueArr : list) {
                        Intrinsics.checkNotNull(valueArr);
                        ArrayList arrayList2 = new ArrayList(valueArr.length);
                        for (Value value : valueArr) {
                            String text = value.getText();
                            if (text == null) {
                                text = "";
                            }
                            arrayList2.add(text);
                        }
                        arrayList.add(new C378060ElF(arrayList2));
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            throw C20445214sZ.LIZ(null);
        }
        throw C20445214sZ.LIZ(thM1869exceptionOrNullimpl);
    }

    public WCDBDatabase(String dbName, C376570Eiq initTableListener) {
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        Intrinsics.checkNotNullParameter(initTableListener, "initTableListener");
        this.LIZ = dbName;
        this.LIZIZ = initTableListener;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 318));
        this.LIZLLL = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC376580Eir
    public final C377670Ekc<Unit> LIZIZ(String tableName, C376760Ej9 config) {
        C377670Ekc<Unit> c377670EkcLIZ;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(config, "config");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TableBinding<?> tableBindingLJFF = LJFF(config);
        if (tableBindingLJFF != null) {
            c377670EkcLIZ = LJI(new ALambdaS137S1200000_8(this, (WCDBDatabase) tableName, (String) tableBindingLJFF, (TableBinding<?>) 5));
        } else {
            c377670EkcLIZ = C377820Ekr.LIZ(new LocalizeDbException("getTableBinding null", -2));
        }
        Lazy<SecureRandom> lazy = DbMobOperateMobBuilder.LJ;
        String table = config.LIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        DbMobOperateMobBuilder dbMobOperateMobBuilder = new DbMobOperateMobBuilder("table");
        dbMobOperateMobBuilder.LIZIZ = table;
        dbMobOperateMobBuilder.LIZJ = "create";
        dbMobOperateMobBuilder.LIZLLL = SystemClock.elapsedRealtime() - jElapsedRealtime;
        dbMobOperateMobBuilder.LIZ(c377670EkcLIZ, false);
        return c377670EkcLIZ;
    }

    @Override // X.InterfaceC376580Eir
    public final C377670Ekc<InterfaceC377640EkZ<?>> LIZLLL(String tableName, C376760Ej9 config) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(config, "config");
        TableBinding<?> tableBindingLJFF = LJFF(config);
        Database database = (Database) this.LIZJ.getValue();
        if (database == null) {
            return C377820Ekr.LIZ(new LocalizeDbException("getTableDao failed, db null", 100001));
        }
        if (tableBindingLJFF != null) {
            return C377820Ekr.LIZIZ(new WCDBTableDao(database, tableName, tableBindingLJFF));
        }
        LocalizeLog.LIZLLL(tableName).LIZ(C376970EjU.LIZIZ, "getTableDao failed, binding null");
        return C377820Ekr.LIZ(new LocalizeDbException("get tableBinding failed", -2));
    }
}
