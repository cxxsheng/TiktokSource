package com.ss.android.ugc.aweme.localize.core.storage.db.dao;

import X.C377670Ekc;
import X.C377780Ekn;
import X.C377800Ekp;
import X.C377810Ekq;
import X.C377820Ekr;
import X.C377860Ekv;
import X.C377910El0;
import X.C377990El8;
import X.InterfaceC376930EjQ;
import X.InterfaceC377530EkO;
import X.InterfaceC377640EkZ;
import X.InterfaceC377900Ekz;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.mob.DbSqlOperateMobBuilder;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.core.storage.db.LocalizeDbManager;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import java.security.SecureRandom;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class StorageDaoWrapper<V extends InterfaceC377530EkO> {
    public final String LIZ;
    public final SafeDbDao<V> LIZIZ;
    public final Function1<InterfaceC377640EkZ<V>, InterfaceC376930EjQ<V>> LIZJ;
    public final Lazy LIZLLL;

    public static C377670Ekc LJFF() {
        return C377820Ekr.LIZ(new LocalizeDbException("empty dao", 0));
    }

    public final InterfaceC376930EjQ<V> LJI() {
        if (!this.LIZIZ.LIZJ && !LocalizeDbManager.LIZIZ) {
            return (InterfaceC376930EjQ) this.LIZLLL.getValue();
        }
        return null;
    }

    public final String LJII(StorageOperateParam param) {
        String strLJIIIIZZ;
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC376930EjQ<V> interfaceC376930EjQLJI = LJI();
        if (interfaceC376930EjQLJI == null || (strLJIIIIZZ = interfaceC376930EjQLJI.LJIIIIZZ()) == null) {
            return "";
        }
        return strLJIIIIZZ;
    }

    public final <V> C377670Ekc<V> LIZJ(StorageOperateParam storageOperateParam) {
        boolean z;
        C377860Ekv c377860Ekv = storageOperateParam.LIZ;
        if (c377860Ekv != null && c377860Ekv.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String table = this.LIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        if (!C377800Ekp.LIZIZ.LIZLLL()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("禁止ui线程操作db表:");
        sb.append(table);
        LocalizeUtils.LIZLLL(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("db operate is not allow in ui thread, ");
        sb2.append(this.LIZ);
        return C377820Ekr.LIZ(new LocalizeDbException(StringBuilderCache.release(sb2), -1));
    }

    public final C377670Ekc<Integer> LIZLLL(C377810Ekq whereExpression, StorageOperateParam param) {
        String str;
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Intrinsics.checkNotNullParameter(param, "param");
        C377670Ekc<V> c377670EkcLIZJ = LIZJ(param);
        if (c377670EkcLIZJ != null) {
            return c377670EkcLIZJ;
        }
        InterfaceC376930EjQ<V> interfaceC376930EjQLJI = LJI();
        if (interfaceC376930EjQLJI == null) {
            return LJFF();
        }
        if (whereExpression.LIZ) {
            str = "read_id_all";
        } else {
            str = "read_id";
        }
        return LIZ(param, str, new ALambdaS533S0200000_8((InterfaceC376930EjQ) interfaceC376930EjQLJI, whereExpression, (C377810Ekq) 49));
    }

    public final C377670Ekc<Unit> LJIIIIZZ(List<? extends V> items, StorageOperateParam param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        C377670Ekc<V> c377670EkcLIZJ = LIZJ(param);
        if (c377670EkcLIZJ != null) {
            return c377670EkcLIZJ;
        }
        InterfaceC376930EjQ<V> interfaceC376930EjQLJI = LJI();
        if (interfaceC376930EjQLJI == null) {
            return LJFF();
        }
        C377670Ekc<Unit> c377670EkcLIZIZ = LIZIZ(param, "overwrite", new ALambdaS533S0200000_8(interfaceC376930EjQLJI, items, 51));
        InterfaceC377900Ekz interfaceC377900EkzLIZ = C377800Ekp.LIZIZ.LIZ();
        if (interfaceC377900EkzLIZ != null) {
            interfaceC377900EkzLIZ.LIZ(interfaceC376930EjQLJI, items, "overwrite", 0);
        }
        return c377670EkcLIZIZ;
    }

    public final C377670Ekc LJIIIZ(C377810Ekq whereExpression, StorageOperateParam param) {
        String str;
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Intrinsics.checkNotNullParameter(param, "param");
        C377670Ekc<V> c377670EkcLIZJ = LIZJ(param);
        if (c377670EkcLIZJ != null) {
            return c377670EkcLIZJ;
        }
        InterfaceC376930EjQ<V> interfaceC376930EjQLJI = LJI();
        if (interfaceC376930EjQLJI == null) {
            return LJFF();
        }
        if (whereExpression.LIZ) {
            str = "read_all";
        } else {
            str = "read_row";
        }
        return LIZ(param, str, new ALambdaS282S0300000_8((InterfaceC376930EjQ) interfaceC376930EjQLJI, (InterfaceC376930EjQ<InterfaceC377530EkO>) whereExpression, (C377810Ekq) null, (C377990El8) 37));
    }

    public final C377670Ekc<Unit> LJ(C377810Ekq whereExpression, StorageOperateParam param) {
        String str;
        List listLIZIZ;
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Intrinsics.checkNotNullParameter(param, "param");
        C377670Ekc<V> c377670EkcLIZJ = LIZJ(param);
        if (c377670EkcLIZJ != null) {
            return c377670EkcLIZJ;
        }
        InterfaceC376930EjQ<V> interfaceC376930EjQLJI = LJI();
        if (interfaceC376930EjQLJI == null) {
            return LJFF();
        }
        if (whereExpression.LIZ) {
            str = "delete_all";
        } else {
            str = "delete";
        }
        C377800Ekp c377800Ekp = C377800Ekp.LIZIZ;
        InterfaceC377900Ekz interfaceC377900EkzLIZ = c377800Ekp.LIZ();
        if (interfaceC377900EkzLIZ != null) {
            listLIZIZ = interfaceC377900EkzLIZ.LIZIZ(interfaceC376930EjQLJI, whereExpression);
        } else {
            listLIZIZ = null;
        }
        C377670Ekc<Unit> c377670EkcLIZIZ = LIZIZ(param, str, new ALambdaS533S0200000_8((InterfaceC376930EjQ) interfaceC376930EjQLJI, whereExpression, (C377810Ekq) 50));
        InterfaceC377900Ekz interfaceC377900EkzLIZ2 = c377800Ekp.LIZ();
        if (interfaceC377900EkzLIZ2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(param.LIZIZ);
            sb.append('_');
            sb.append(str);
            interfaceC377900EkzLIZ2.LIZ(interfaceC376930EjQLJI, listLIZIZ, StringBuilderCache.release(sb), c377670EkcLIZIZ.LIZ());
        }
        return c377670EkcLIZIZ;
    }

    public final C377670Ekc<Unit> LJIIJJI(List<? extends V> items, StorageOperateParam param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        C377670Ekc<V> c377670EkcLIZJ = LIZJ(param);
        if (c377670EkcLIZJ != null) {
            return c377670EkcLIZJ;
        }
        InterfaceC376930EjQ<V> interfaceC376930EjQLJI = LJI();
        if (interfaceC376930EjQLJI == null) {
            return LJFF();
        }
        C377670Ekc<Unit> c377670EkcLIZIZ = LIZIZ(param, "update", new ALambdaS533S0200000_8(interfaceC376930EjQLJI, items, 52));
        InterfaceC377900Ekz interfaceC377900EkzLIZ = C377800Ekp.LIZIZ.LIZ();
        if (interfaceC377900EkzLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(param.LIZIZ);
            sb.append("_update");
            interfaceC377900EkzLIZ.LIZ(interfaceC376930EjQLJI, items, StringBuilderCache.release(sb), c377670EkcLIZIZ.LIZ());
        }
        return c377670EkcLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StorageDaoWrapper(String tableName, SafeDbDao<V> safeDao, Function1<? super InterfaceC377640EkZ<V>, ? extends InterfaceC376930EjQ<V>> daoTransform) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(safeDao, "safeDao");
        Intrinsics.checkNotNullParameter(daoTransform, "daoTransform");
        this.LIZ = tableName;
        this.LIZIZ = safeDao;
        this.LIZJ = daoTransform;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 315));
    }

    public final <T extends C377670Ekc<?>> T LIZ(StorageOperateParam storageOperateParam, String str, Function0<? extends T> function0) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        T tInvoke = function0.invoke();
        Lazy<SecureRandom> lazy = DbSqlOperateMobBuilder.LJII;
        String table = this.LIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        DbSqlOperateMobBuilder dbSqlOperateMobBuilder = new DbSqlOperateMobBuilder(table, false);
        dbSqlOperateMobBuilder.LIZLLL = SystemClock.elapsedRealtime() - jElapsedRealtime;
        dbSqlOperateMobBuilder.LIZ(storageOperateParam);
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        dbSqlOperateMobBuilder.LIZJ = str;
        dbSqlOperateMobBuilder.LIZIZ(tInvoke);
        return tInvoke;
    }

    public final <T extends C377670Ekc<?>> T LIZIZ(StorageOperateParam storageOperateParam, String str, Function0<? extends T> function0) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        T tInvoke = function0.invoke();
        Lazy<SecureRandom> lazy = DbSqlOperateMobBuilder.LJII;
        String table = this.LIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        DbSqlOperateMobBuilder dbSqlOperateMobBuilder = new DbSqlOperateMobBuilder(table, true);
        dbSqlOperateMobBuilder.LIZLLL = SystemClock.elapsedRealtime() - jElapsedRealtime;
        dbSqlOperateMobBuilder.LIZ(storageOperateParam);
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        dbSqlOperateMobBuilder.LIZJ = str;
        dbSqlOperateMobBuilder.LIZIZ(tInvoke);
        return tInvoke;
    }

    public final C377670Ekc<List<C377780Ekn>> LJIIJ(List<String> columns, C377810Ekq whereExpression, StorageOperateParam param) {
        String str;
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Intrinsics.checkNotNullParameter(param, "param");
        C377670Ekc<V> c377670EkcLIZJ = LIZJ(param);
        if (c377670EkcLIZJ != null) {
            return c377670EkcLIZJ;
        }
        InterfaceC376930EjQ<V> interfaceC376930EjQLJI = LJI();
        if (interfaceC376930EjQLJI == null) {
            return LJFF();
        }
        if (whereExpression.LIZ) {
            str = "read_id_all";
        } else {
            str = "read_id";
        }
        return LIZ(param, str, new ALambdaS282S0300000_8((InterfaceC376930EjQ) interfaceC376930EjQLJI, (List) columns, (List<String>) whereExpression, (C377810Ekq) 38));
    }

    public final C377670Ekc<Unit> LJIIL(C377910El0 columnValue, C377810Ekq whereExpression, StorageOperateParam param) {
        Intrinsics.checkNotNullParameter(columnValue, "columnValue");
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        Intrinsics.checkNotNullParameter(param, "param");
        C377670Ekc<V> c377670EkcLIZJ = LIZJ(param);
        if (c377670EkcLIZJ != null) {
            return c377670EkcLIZJ;
        }
        InterfaceC376930EjQ<V> interfaceC376930EjQLJI = LJI();
        if (interfaceC376930EjQLJI == null) {
            return LJFF();
        }
        return LIZIZ(param, "update_column", new ALambdaS282S0300000_8((InterfaceC376930EjQ) interfaceC376930EjQLJI, columnValue, (C377910El0) whereExpression, (C377810Ekq) 39));
    }
}
