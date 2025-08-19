package com.ss.android.ugc.aweme.usercenter.internal.storage.db;

import X.AbstractC380560EpH;
import X.C379350EnK;
import X.C380600EpL;
import X.C380640EpP;
import X.C380650EpQ;
import X.C453470Hja;
import X.InterfaceC379390EnO;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DbOriginReadOperate<E extends AbstractC380560EpH> implements InterfaceC379390EnO<E> {
    public final UCTable LIZ;
    public final C380600EpL<? extends IBaseDao<E>> LIZIZ;
    public final C380640EpP LIZJ;

    public final IBaseDao<E> LIZ() {
        IBaseDao<E> iBaseDaoLIZIZ = this.LIZIZ.LIZIZ();
        if (iBaseDaoLIZIZ == null) {
            C379350EnK.LIZLLL("origin, db dao not available");
        }
        return iBaseDaoLIZIZ;
    }

    @Override // X.InterfaceC379390EnO
    public final List<E> LIZLLL() {
        Object objLJIIJ = LJIIJ();
        if (Result.m1872isFailureimpl(objLJIIJ)) {
            objLJIIJ = null;
        }
        List<E> list = (List) objLJIIJ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC379390EnO
    public final Object LJIIJ() {
        IBaseDao<E> iBaseDaoLIZ = LIZ();
        if (iBaseDaoLIZ == null) {
            return C380650EpQ.LIZ();
        }
        return this.LIZJ.LIZIZ("query_all", new ALambdaS839S0100000_8(iBaseDaoLIZ, 414));
    }

    @Override // X.InterfaceC379390EnO
    public final int LJIIL() {
        Object objLIZIZ;
        IBaseDao<E> iBaseDaoLIZ = LIZ();
        if (iBaseDaoLIZ == null) {
            objLIZIZ = C380650EpQ.LIZ();
        } else {
            objLIZIZ = this.LIZJ.LIZIZ("query_count", new ALambdaS839S0100000_8(iBaseDaoLIZ, 415));
        }
        if (Result.m1872isFailureimpl(objLIZIZ)) {
            objLIZIZ = null;
        }
        Integer num = (Integer) objLIZIZ;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC379390EnO
    public final Object LJ(String whereSelector) {
        Intrinsics.checkNotNullParameter(whereSelector, "whereSelector");
        IBaseDao<E> iBaseDaoLIZ = LIZ();
        if (iBaseDaoLIZ == null) {
            return C380650EpQ.LIZ();
        }
        return this.LIZJ.LIZIZ("query_count", new ALambdaS184S1100000_8((IBaseDao) iBaseDaoLIZ, whereSelector, (String) 12));
    }

    @Override // X.InterfaceC379390EnO
    public final Map<String, E> LJII(List<String> list) {
        Object objLJIIJJI = LJIIJJI(list);
        if (Result.m1872isFailureimpl(objLJIIJJI)) {
            objLJIIJJI = null;
        }
        Map<String, E> map = (Map) objLJIIJJI;
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    @Override // X.InterfaceC379390EnO
    public final Object LJIIJJI(List<String> list) {
        if (list != null && !list.isEmpty()) {
            IBaseDao<E> iBaseDaoLIZ = LIZ();
            if (iBaseDaoLIZ == null) {
                return C380650EpQ.LIZ();
            }
            if (this.LIZ.getConfig().LIZLLL) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(C453470Hja.LIZJ((String) it.next()));
                }
                list = arrayList;
            }
            return this.LIZJ.LIZIZ("query", new ALambdaS533S0200000_8(iBaseDaoLIZ, list, (List<String>) 68));
        }
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Result.m1866constructorimpl(mapEmptyMap);
        return mapEmptyMap;
    }

    @Override // X.InterfaceC379390EnO
    public final Object query(String str) {
        boolean z;
        Object objCreateFailure;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Result.m1866constructorimpl(null);
            objCreateFailure = null;
        } else {
            Object objLJIIJJI = LJIIJJI(CollectionsKt__CollectionsJVMKt.listOf(str));
            if (Result.m1873isSuccessimpl(objLJIIJJI)) {
                if (Result.m1872isFailureimpl(objLJIIJJI)) {
                    objLJIIJJI = null;
                }
                Map map = (Map) objLJIIJJI;
                if (map != null) {
                    objCreateFailure = map.get(str);
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } else {
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJIIJJI);
                if (thM1869exceptionOrNullimpl == null) {
                    thM1869exceptionOrNullimpl = new RuntimeException("queryWithResp error");
                }
                objCreateFailure = ResultKt.createFailure(thM1869exceptionOrNullimpl);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }

    public DbOriginReadOperate(UCTable table, ReentrantReadWriteLock lock, C380600EpL<? extends IBaseDao<E>> safeDbDao) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(safeDbDao, "safeDbDao");
        this.LIZ = table;
        this.LIZIZ = safeDbDao;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(table);
        sb.append("_origin");
        this.LIZJ = new C380640EpP(table, StringBuilderCache.release(sb), lock, safeDbDao);
    }
}
