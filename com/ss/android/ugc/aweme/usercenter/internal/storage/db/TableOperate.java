package com.ss.android.ugc.aweme.usercenter.internal.storage.db;

import X.AbstractC380560EpH;
import X.C379350EnK;
import X.C380600EpL;
import X.C380640EpP;
import X.InterfaceC378680EmF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class TableOperate<E extends AbstractC380560EpH> implements InterfaceC378680EmF<E> {
    public final UCTable LIZ;
    public final C380600EpL<? extends IBaseDao<E>> LIZIZ;
    public final C380640EpP LIZJ;

    @Override // X.InterfaceC378680EmF
    public final boolean LIZ() {
        IBaseDao<E> iBaseDaoLIZIZ = this.LIZIZ.LIZIZ();
        if (iBaseDaoLIZIZ == null) {
            C379350EnK.LIZJ("db operate, db dao not available");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("db operate, table drop start, ");
        sb.append(this.LIZ);
        C379350EnK.LIZJ(StringBuilderCache.release(sb));
        boolean zLIZJ = this.LIZJ.LIZJ("delete_table", new ALambdaS839S0100000_8(iBaseDaoLIZIZ, 419));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("db operate, table drop finish ");
        sb2.append(zLIZJ);
        sb2.append(", ");
        sb2.append(this.LIZ);
        C379350EnK.LIZJ(StringBuilderCache.release(sb2));
        return zLIZJ;
    }

    @Override // X.InterfaceC378680EmF
    public final boolean LIZIZ(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        IBaseDao<E> iBaseDaoLIZIZ = this.LIZIZ.LIZIZ();
        if (iBaseDaoLIZIZ == null) {
            C379350EnK.LIZJ("db operate, db dao not available");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("db operate, table create start ");
        sb.append(this.LIZ);
        C379350EnK.LIZJ(StringBuilderCache.release(sb));
        boolean zLIZJ = this.LIZJ.LIZJ("create_table", new ALambdaS184S1100000_8((IBaseDao) iBaseDaoLIZIZ, sql, (String) 14));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("db operate, table create finish ");
        sb2.append(zLIZJ);
        sb2.append(", ");
        sb2.append(this.LIZ);
        C379350EnK.LIZJ(StringBuilderCache.release(sb2));
        return zLIZJ;
    }

    public TableOperate(UCTable table, ReentrantReadWriteLock lock, C380600EpL<? extends IBaseDao<E>> safeDbDao) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(safeDbDao, "safeDbDao");
        this.LIZ = table;
        this.LIZIZ = safeDbDao;
        this.LIZJ = new C380640EpP(table, String.valueOf(table), lock, safeDbDao);
    }
}
