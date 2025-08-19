package com.ss.android.ugc.aweme.usercenter.internal.storage.db;

import X.AbstractC380560EpH;
import X.C378650EmC;
import X.C379350EnK;
import X.C379650Eno;
import X.C379760Enz;
import X.C380600EpL;
import X.C380640EpP;
import X.C453470Hja;
import X.InterfaceC379770Eo0;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DbLocalWriteOperate<E extends AbstractC380560EpH> implements InterfaceC379770Eo0<E> {
    public final UCTable LIZ;
    public final String LIZIZ;
    public final C380600EpL<? extends IBaseDao<E>> LIZJ;
    public final C380640EpP LIZLLL;

    public final IBaseDao<E> LIZIZ() {
        IBaseDao<E> iBaseDaoLIZIZ = this.LIZJ.LIZIZ();
        if (iBaseDaoLIZIZ == null) {
            C379350EnK.LJI("write_local, db dao not available");
        }
        return iBaseDaoLIZIZ;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LIZ(List<? extends E> list) {
        return C379760Enz.LIZJ(this, list);
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJIIIIZZ(Function1<? super List<? extends E>, Unit> function1) {
        IBaseDao<E> iBaseDaoLIZIZ = LIZIZ();
        if (iBaseDaoLIZIZ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("write_local, ");
        sb.append(this.LIZIZ);
        sb.append(", deleteAll");
        C379350EnK.LJI(StringBuilderCache.release(sb));
        Object objLIZIZ = this.LIZLLL.LIZIZ("query", new ALambdaS839S0100000_8(iBaseDaoLIZIZ, 413));
        if (Result.m1872isFailureimpl(objLIZIZ)) {
            objLIZIZ = null;
        }
        List<? extends E> listEmptyList = (List) objLIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (function1 != null) {
            function1.invoke(listEmptyList);
        }
        return LIZLLL(listEmptyList);
    }

    public final boolean LIZLLL(List<? extends E> list) {
        IBaseDao<E> iBaseDaoLIZIZ = LIZIZ();
        boolean zLIZLLL = false;
        if (iBaseDaoLIZIZ == null) {
            return false;
        }
        if (UserCenterConfigDowngradeSettings.LIZ().LJIIIZ()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC380560EpH) it.next()).LIZ());
            }
            zLIZLLL = this.LIZLLL.LIZLLL("delete", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, arrayList, (List<String>) 62));
        } else {
            IBaseDao<E> iBaseDaoLIZIZ2 = LIZIZ();
            if (iBaseDaoLIZIZ2 != null && !list.isEmpty()) {
                long jLIZJ = UserCenterUtils.LIZJ();
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    AbstractC380560EpH abstractC380560EpH = (AbstractC380560EpH) it2.next();
                    abstractC380560EpH.LIZJ = true;
                    abstractC380560EpH.LIZ = jLIZJ;
                }
                zLIZLLL = this.LIZLLL.LIZLLL("update", new ALambdaS533S0200000_8(iBaseDaoLIZIZ2, list, (List<String>) 63));
            }
        }
        PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
        UCTable table = this.LIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        TableUnifyStateManager.LIZJ.onNext(table);
        return zLIZLLL;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJI(List<String> list, Function1<? super List<? extends E>, Unit> function1) {
        return C379760Enz.LIZ(this, list, function1);
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LIZJ(List<? extends E> items, C378650EmC param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        IBaseDao<E> iBaseDaoLIZIZ = LIZIZ();
        if (iBaseDaoLIZIZ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("write_local, ");
        sb.append(this.LIZIZ);
        sb.append(", upsert ");
        sb.append(UserCenterUtils.LIZIZ(items));
        C379350EnK.LJI(StringBuilderCache.release(sb));
        if (items.isEmpty()) {
            return true;
        }
        Object objLIZIZ = this.LIZLLL.LIZIZ("query", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, items, (List<String>) 66));
        if (Result.m1872isFailureimpl(objLIZIZ)) {
            objLIZIZ = null;
        }
        Map mapEmptyMap = (Map) objLIZIZ;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        long jLIZJ = UserCenterUtils.LIZJ();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            AbstractC380560EpH abstractC380560EpH = (AbstractC380560EpH) it.next();
            abstractC380560EpH.LIZJ = false;
            abstractC380560EpH.LIZ = jLIZJ;
            AbstractC380560EpH abstractC380560EpH2 = (AbstractC380560EpH) mapEmptyMap.get(abstractC380560EpH.getPrimaryKey());
            if (abstractC380560EpH2 != null) {
                abstractC380560EpH.LIZIZ = abstractC380560EpH2.LIZIZ;
            }
        }
        boolean zLIZLLL = this.LIZLLL.LIZLLL("update", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, items, (List<String>) 67));
        PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
        UCTable table = this.LIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        TableUnifyStateManager.LIZJ.onNext(table);
        return zLIZLLL;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJFF(List<? extends E> items, C378650EmC param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        IBaseDao<E> iBaseDaoLIZIZ = LIZIZ();
        if (iBaseDaoLIZIZ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("write_local, ");
        sb.append(this.LIZIZ);
        sb.append(", update ");
        sb.append(UserCenterUtils.LIZIZ(items));
        C379350EnK.LJI(StringBuilderCache.release(sb));
        if (items.isEmpty()) {
            return true;
        }
        Object objLIZIZ = this.LIZLLL.LIZIZ("query", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, items, (List<String>) 64));
        if (Result.m1872isFailureimpl(objLIZIZ)) {
            objLIZIZ = null;
        }
        Map mapEmptyMap = (Map) objLIZIZ;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        long jLIZJ = UserCenterUtils.LIZJ();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            AbstractC380560EpH abstractC380560EpH = (AbstractC380560EpH) it.next();
            abstractC380560EpH.LIZJ = false;
            abstractC380560EpH.LIZ = jLIZJ;
            AbstractC380560EpH abstractC380560EpH2 = (AbstractC380560EpH) mapEmptyMap.get(abstractC380560EpH.getPrimaryKey());
            if (abstractC380560EpH2 != null) {
                abstractC380560EpH.LIZIZ = abstractC380560EpH2.LIZIZ;
            }
        }
        boolean zLIZLLL = this.LIZLLL.LIZLLL("update", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, items, (List<String>) 65));
        PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
        UCTable table = this.LIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        TableUnifyStateManager.LIZJ.onNext(table);
        return zLIZLLL;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJIIIZ(List<String> primaryKeys, C378650EmC param, Function1<? super List<? extends E>, Unit> function1) {
        Intrinsics.checkNotNullParameter(primaryKeys, "primaryKeys");
        Intrinsics.checkNotNullParameter(param, "param");
        IBaseDao<E> iBaseDaoLIZIZ = LIZIZ();
        if (iBaseDaoLIZIZ == null) {
            return false;
        }
        if (this.LIZ.getConfig().LIZLLL) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(primaryKeys, 10));
            Iterator<T> it = primaryKeys.iterator();
            while (it.hasNext()) {
                arrayList.add(C453470Hja.LIZJ((String) it.next()));
            }
            primaryKeys = arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("write_local, ");
        sb.append(this.LIZIZ);
        sb.append(", delete ");
        sb.append(UserCenterUtils.LJ(primaryKeys));
        C379350EnK.LJI(StringBuilderCache.release(sb));
        Object objLIZIZ = this.LIZLLL.LIZIZ("query", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, primaryKeys, (List<String>) 61));
        if (Result.m1872isFailureimpl(objLIZIZ)) {
            objLIZIZ = null;
        }
        List<? extends E> listEmptyList = (List) objLIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (function1 != null) {
            function1.invoke(listEmptyList);
        }
        return LIZLLL(listEmptyList);
    }

    public DbLocalWriteOperate(UCTable table, String logTag, ReentrantReadWriteLock lock, C380600EpL<? extends IBaseDao<E>> safeDbDao) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(safeDbDao, "safeDbDao");
        this.LIZ = table;
        this.LIZIZ = logTag;
        this.LIZJ = safeDbDao;
        C380640EpP c380640EpP = new C380640EpP(table, logTag, lock, safeDbDao);
        c380640EpP.LJ = true;
        this.LIZLLL = c380640EpP;
    }
}
