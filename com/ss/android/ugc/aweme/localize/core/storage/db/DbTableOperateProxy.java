package com.ss.android.ugc.aweme.localize.core.storage.db;

import X.AbstractC376660Eiz;
import X.AbstractC377830Eks;
import X.C0FCX;
import X.C376300EiP;
import X.C376310EiQ;
import X.C376670Ej0;
import X.C376680Ej1;
import X.C376760Ej9;
import X.C377170Ejo;
import X.C377590EkU;
import X.C377670Ekc;
import X.C377770Ekm;
import X.C377780Ekn;
import X.C377810Ekq;
import X.C377820Ekr;
import X.C377880Ekx;
import X.C377910El0;
import X.C377930El2;
import X.C378200ElT;
import X.C378280Elb;
import X.C378310Ele;
import X.InterfaceC377530EkO;
import X.InterfaceC377570EkS;
import X.InterfaceC377620EkX;
import X.InterfaceC377680Ekd;
import X.InterfaceC377890Eky;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.core.storage.change.DataChangeManager;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.core.storage.db.dao.StorageDaoWrapper;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS129S0400000_8;
import kotlin.jvm.internal.ALambdaS88S0400000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes54.dex */
public final class DbTableOperateProxy<E extends InterfaceC377530EkO> implements InterfaceC377620EkX<E> {
    public final String LIZ;
    public final StorageDaoWrapper<E> LIZIZ;
    public final String LIZJ;
    public InterfaceC377680Ekd<E> LIZLLL;

    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<Unit> LJI(StorageOperateParam param) {
        InterfaceC377680Ekd<E> interfaceC377680Ekd;
        Intrinsics.checkNotNullParameter(param, "param");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.DELETE_ALL, this.LIZJ, param);
        storageActionLog.LIZLLL();
        C377670Ekc<Unit> c377670EkcLJ = this.LIZIZ.LJ(C377590EkU.LIZ(), param);
        storageActionLog.LIZJ(c377670EkcLJ, null);
        if (c377670EkcLJ.LIZJ() && (interfaceC377680Ekd = this.LIZLLL) != null) {
            interfaceC377680Ekd.LIZIZ();
        }
        LJIIL(c377670EkcLJ, param, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        return c377670EkcLJ;
    }

    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<Integer> LJ(C377810Ekq whereFilter, StorageOperateParam param) {
        Intrinsics.checkNotNullParameter(whereFilter, "whereFilter");
        Intrinsics.checkNotNullParameter(param, "param");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.COUNT, this.LIZJ, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAll:");
        sb.append(whereFilter.LIZ);
        storageActionLog.LJFF(StringBuilderCache.release(sb));
        storageActionLog.LIZLLL();
        C377670Ekc<Integer> c377670EkcLIZLLL = this.LIZIZ.LIZLLL(whereFilter, param);
        storageActionLog.LIZJ(c377670EkcLIZLLL, AFLambdaS353S0000000_1.get$arr$(328));
        return c377670EkcLIZLLL;
    }

    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<List<E>> LJIIIIZZ(AbstractC377830Eks condition, StorageOperateParam param) {
        C377670Ekc<List<E>> c377670EkcLJIIIZ;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(param, "param");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.QUERY, this.LIZJ, param);
        storageActionLog.LJFF = condition;
        storageActionLog.LIZLLL();
        if (condition instanceof C376310EiQ) {
            c377670EkcLJIIIZ = LJIIJJI(((C376310EiQ) condition).LIZIZ, param);
        } else {
            c377670EkcLJIIIZ = this.LIZIZ.LJIIIZ(LJIILJJIL(condition, param), param);
        }
        storageActionLog.LIZJ(c377670EkcLJIIIZ, new ALambdaS892S0100000_8((C377670Ekc) c377670EkcLJIIIZ, 302));
        return c377670EkcLJIIIZ;
    }

    public final C377670Ekc<Unit> LJIILIIL(List<? extends E> list, StorageOperateParam storageOperateParam) {
        InterfaceC377570EkS interfaceC377570EkS;
        Lazy lazy = TableConfigHelper.LIZ;
        C376760Ej9 c376760Ej9LJ = TableConfigHelper.LJ(this.LIZJ);
        if (c376760Ej9LJ != null && (interfaceC377570EkS = c376760Ej9LJ.LJFF) != null) {
            List<String> listLIZ = interfaceC377570EkS.LIZ();
            if (!listLIZ.isEmpty()) {
                CollectionsKt___CollectionsKt.chunked(list, CameraPositionSearchWaitTime.DEFAULT, new ALambdaS88S0400000_8((DbTableOperateProxy) this, (DbTableOperateProxy<InterfaceC377530EkO>) listLIZ, (List<String>) storageOperateParam, (StorageOperateParam) interfaceC377570EkS, (InterfaceC377570EkS) 5));
            }
        }
        return this.LIZIZ.LJIIJJI(list, storageOperateParam);
    }

    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<Unit> LIZIZ(List<? extends E> items, StorageOperateParam param) {
        InterfaceC377680Ekd<E> interfaceC377680Ekd;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.REPLACE, this.LIZJ, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataItems:");
        sb.append(LocalizeUtils.LIZIZ(items));
        storageActionLog.LJFF(StringBuilderCache.release(sb));
        storageActionLog.LIZLLL();
        C377670Ekc<Unit> c377670EkcLJIILIIL = LJIILIIL(items, param);
        storageActionLog.LIZJ(c377670EkcLJIILIIL, null);
        if (c377670EkcLJIILIIL.LIZJ() && (interfaceC377680Ekd = this.LIZLLL) != null) {
            interfaceC377680Ekd.LIZ(items);
        }
        LJIIL(c377670EkcLJIILIIL, param, items, CollectionsKt__CollectionsKt.emptyList());
        return c377670EkcLJIILIIL;
    }

    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<E> LJFF(String primaryKey, StorageOperateParam param) {
        Intrinsics.checkNotNullParameter(primaryKey, "primaryKey");
        Intrinsics.checkNotNullParameter(param, "param");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.QUERY_BY_ID, this.LIZJ, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(primaryKey);
        storageActionLog.LJFF(StringBuilderCache.release(sb));
        storageActionLog.LIZLLL();
        C377670Ekc c377670EkcLJIIIZ = this.LIZIZ.LJIIIZ(C377590EkU.LIZIZ(new C378310Ele(this.LIZIZ.LJII(param), primaryKey)), param);
        Object objFirstOrNull = null;
        storageActionLog.LIZJ(c377670EkcLJIIIZ, null);
        if (c377670EkcLJIIIZ.LIZJ()) {
            List list = (List) c377670EkcLJIIIZ.LIZ;
            if (list != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
            }
            return C377820Ekr.LIZIZ(objFirstOrNull);
        }
        LocalizeDbException localizeDbException = c377670EkcLJIIIZ.LIZIZ;
        if (localizeDbException == null) {
            localizeDbException = new LocalizeDbException("unknown", 0);
        }
        return C377820Ekr.LIZ(localizeDbException);
    }

    public final C377810Ekq LJIILJJIL(AbstractC377830Eks abstractC377830Eks, StorageOperateParam storageOperateParam) {
        if (abstractC377830Eks instanceof C376300EiP) {
            return C377590EkU.LIZ();
        }
        if (abstractC377830Eks instanceof C376310EiQ) {
            return C377590EkU.LIZIZ(new C378280Elb(this.LIZIZ.LJII(storageOperateParam), ((C376310EiQ) abstractC377830Eks).LIZIZ));
        }
        if (abstractC377830Eks instanceof C377880Ekx) {
            C377810Ekq c377810EkqLIZ = C377590EkU.LIZ();
            c377810EkqLIZ.LIZJ = ((C377880Ekx) abstractC377830Eks).LIZIZ;
            return c377810EkqLIZ;
        }
        if (abstractC377830Eks instanceof C377770Ekm) {
            C377770Ekm c377770Ekm = (C377770Ekm) abstractC377830Eks;
            C377810Ekq c377810EkqLIZIZ = C377590EkU.LIZIZ(c377770Ekm.LIZIZ);
            c377810EkqLIZIZ.LIZJ = c377770Ekm.LIZJ;
            return c377810EkqLIZIZ;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0Ekc<java.util.List<E extends X.0EkO>>] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    public final C377670Ekc<List<E>> LJIIJJI(List<String> list, StorageOperateParam storageOperateParam) {
        ?? EmptyList = (C377670Ekc<List<E>>) null;
        if (OutAbilityKt.LIZIZ().LIZIZ()) {
            C377670Ekc<List<E>> c377670EkcLJIIIZ = this.LIZIZ.LJIIIZ(C377590EkU.LIZ(), storageOperateParam);
            if (c377670EkcLJIIIZ.LIZJ()) {
                List<E> list2 = c377670EkcLJIIIZ.LIZ;
                if (list2 != null) {
                    EmptyList = (C377670Ekc<List<E>>) new ArrayList();
                    for (Object obj : list2) {
                        if (list.contains(((InterfaceC377530EkO) obj).getPrimaryKey())) {
                            EmptyList.add(obj);
                        }
                    }
                }
                if (EmptyList == 0) {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                return C377820Ekr.LIZIZ(EmptyList);
            }
            return c377670EkcLJIIIZ;
        }
        int iLIZIZ = OutAbilityKt.LIZIZ().LIZJ().LIZIZ();
        if (list.size() < iLIZIZ) {
            return this.LIZIZ.LJIIIZ(C377590EkU.LIZIZ(new C378280Elb(this.LIZIZ.LJII(storageOperateParam), list)), storageOperateParam);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt___CollectionsKt.chunked(list, iLIZIZ).iterator();
        while (it.hasNext()) {
            C377670Ekc c377670EkcLJIIIZ2 = this.LIZIZ.LJIIIZ(C377590EkU.LIZIZ(new C378280Elb(this.LIZIZ.LJII(storageOperateParam), (List) it.next())), storageOperateParam);
            if (c377670EkcLJIIIZ2.LIZJ()) {
                List listEmptyList = (List) c377670EkcLJIIIZ2.LIZ;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(listEmptyList);
            } else {
                EmptyList = (C377670Ekc<List<E>>) c377670EkcLJIIIZ2;
            }
        }
        if (!arrayList.isEmpty()) {
            return C377820Ekr.LIZIZ(arrayList);
        }
        return EmptyList == 0 ? C377820Ekr.LIZIZ(CollectionsKt__CollectionsKt.emptyList()) : (C377670Ekc<List<E>>) EmptyList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0Ekd, X.0Ekd<E extends X.0EkO>] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.ss.android.ugc.aweme.localize.core.storage.db.DbTableOperateProxy, com.ss.android.ugc.aweme.localize.core.storage.db.DbTableOperateProxy<E extends X.0EkO>] */
    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<Unit> LIZLLL(AbstractC376660Eiz condition, StorageOperateParam param) {
        ?? EmptyList;
        InterfaceC377680Ekd<E> interfaceC377680Ekd;
        String str;
        InterfaceC377680Ekd<E> interfaceC377680Ekd2;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(param, "param");
        if (condition instanceof C376670Ej0) {
            StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.DELETE_BY_ID, this.LIZJ, param);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ids: ");
            C376670Ej0 c376670Ej0 = (C376670Ej0) condition;
            sb.append(LocalizeUtils.LIZIZ(c376670Ej0.LIZ));
            storageActionLog.LJFF(StringBuilderCache.release(sb));
            storageActionLog.LIZLLL();
            List<String> list = c376670Ej0.LIZ;
            C377670Ekc<Unit> c377670EkcLJ = this.LIZIZ.LJ(C377590EkU.LIZIZ(new C378280Elb(this.LIZIZ.LJII(param), list)), param);
            if (c377670EkcLJ.LIZJ() && (interfaceC377680Ekd2 = this.LIZLLL) != null) {
                interfaceC377680Ekd2.LIZLLL(list);
            }
            storageActionLog.LIZJ(c377670EkcLJ, null);
            LJIIL(c377670EkcLJ, param, CollectionsKt__CollectionsKt.emptyList(), c376670Ej0.LIZ);
            return c377670EkcLJ;
        }
        if (condition instanceof C376680Ej1) {
            StorageActionLog storageActionLog2 = new StorageActionLog(DbOperateMethod.DELETE_CONDITION, this.LIZJ, param);
            storageActionLog2.LIZLLL();
            storageActionLog2.LIZ("step1 queryColumns start");
            C376680Ej1 c376680Ej1 = (C376680Ej1) condition;
            C377670Ekc<List<C377780Ekn>> c377670EkcLJIIJ = LJIIJ(CollectionsKt__CollectionsJVMKt.listOf(this.LIZIZ.LJII(param)), new C377770Ekm(c376680Ej1.LIZ, null), param);
            storageActionLog2.LJ("deleteByFilter start");
            C377670Ekc<Unit> c377670EkcLJ2 = this.LIZIZ.LJ(C377590EkU.LIZIZ(c376680Ej1.LIZ), param);
            storageActionLog2.LIZJ(c377670EkcLJ2, null);
            List<C377780Ekn> list2 = c377670EkcLJIIJ.LIZ;
            if (list2 != null) {
                EmptyList = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    C378200ElT c378200ElTLIZ = ((C377780Ekn) it.next()).LIZ();
                    if (c378200ElTLIZ != null) {
                        Object obj = c378200ElTLIZ.LIZ;
                        if ((obj instanceof String) && (str = (String) obj) != null && str.length() > 0) {
                            EmptyList.add(str);
                        }
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (c377670EkcLJIIJ.LIZJ() && c377670EkcLJ2.LIZJ() && (interfaceC377680Ekd = this.LIZLLL) != 0) {
                interfaceC377680Ekd.LIZLLL(EmptyList);
            }
            LJIIL(c377670EkcLJ2, param, CollectionsKt__CollectionsKt.emptyList(), EmptyList);
            return c377670EkcLJ2;
        }
        return C377820Ekr.LIZ(new LocalizeDbException("not support", 0));
    }

    public DbTableOperateProxy(String uid, StorageDaoWrapper<E> dao, String table) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(table, "table");
        this.LIZ = uid;
        this.LIZIZ = dao;
        this.LIZJ = table;
    }

    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<Unit> LIZJ(List<? extends E> items, StorageOperateParam param, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.OVERWRITE, this.LIZJ, param);
        storageActionLog.LIZLLL();
        C377670Ekc<Unit> c377670EkcLJIIIIZZ = this.LIZIZ.LJIIIIZZ(items, param);
        storageActionLog.LIZJ(c377670EkcLJIIIIZZ, null);
        if (c377670EkcLJIIIIZZ.LIZJ()) {
            InterfaceC377680Ekd<E> interfaceC377680Ekd = this.LIZLLL;
            if (interfaceC377680Ekd != null) {
                interfaceC377680Ekd.LIZJ(items);
            }
            function0.invoke();
            LJIIL(c377670EkcLJIIIIZZ, param, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        return c377670EkcLJIIIIZZ;
    }

    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<Unit> LJIIIZ(C377910El0 columnValue, AbstractC377830Eks condition, StorageOperateParam param) {
        Intrinsics.checkNotNullParameter(columnValue, "columnValue");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(param, "param");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.UPDATE_COLUMN, this.LIZJ, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("columnInfo:");
        sb.append(columnValue.LIZ);
        sb.append(':');
        sb.append(columnValue.LIZIZ.LIZIZ());
        storageActionLog.LJFF(StringBuilderCache.release(sb));
        storageActionLog.LIZLLL();
        C377670Ekc<Unit> c377670EkcLJIIL = this.LIZIZ.LJIIL(columnValue, LJIILJJIL(condition, param), param);
        storageActionLog.LIZJ(c377670EkcLJIIL, null);
        return c377670EkcLJIIL;
    }

    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<List<C377780Ekn>> LJIIJ(List<String> columns, AbstractC377830Eks condition, StorageOperateParam param) {
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(param, "param");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.QUERY_COLUMNS, this.LIZJ, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("columns:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(columns, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(249), 31, null));
        storageActionLog.LJFF(StringBuilderCache.release(sb));
        storageActionLog.LJFF = condition;
        storageActionLog.LIZLLL();
        C377670Ekc<List<C377780Ekn>> c377670EkcLJIIJ = this.LIZIZ.LJIIJ(columns, LJIILJJIL(condition, param), param);
        storageActionLog.LIZJ(c377670EkcLJIIJ, AFLambdaS360S0000000_8.get$arr$(248));
        return c377670EkcLJIIJ;
    }

    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<Unit> LJII(AbstractC377830Eks condition, StorageOperateParam param, Function1<? super E, Unit> modifier) {
        C377670Ekc<List<E>> c377670EkcLJIIIZ;
        InterfaceC377680Ekd<E> interfaceC377680Ekd;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.FIND_AND_MODIFY, this.LIZJ, param);
        storageActionLog.LJFF = condition;
        storageActionLog.LIZLLL();
        if (condition instanceof C376310EiQ) {
            c377670EkcLJIIIZ = LJIIJJI(((C376310EiQ) condition).LIZIZ, param);
        } else {
            c377670EkcLJIIIZ = this.LIZIZ.LJIIIZ(LJIILJJIL(condition, param), param);
        }
        if (!c377670EkcLJIIIZ.LIZJ()) {
            storageActionLog.LIZ("step find failed");
            storageActionLog.LIZJ(c377670EkcLJIIIZ, null);
            return C377820Ekr.LIZ(new LocalizeDbException("find failed", 0));
        }
        List<E> listEmptyList = c377670EkcLJIIIZ.LIZ;
        if (listEmptyList != null) {
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                modifier.invoke((Object) it.next());
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realReplace, ");
            sb.append(LocalizeUtils.LIZIZ(listEmptyList));
            storageActionLog.LJ(StringBuilderCache.release(sb));
            C377670Ekc<Unit> c377670EkcLJIILIIL = LJIILIIL(listEmptyList, param);
            storageActionLog.LIZJ(c377670EkcLJIILIIL, null);
            if (c377670EkcLJIILIIL.LIZJ() && (interfaceC377680Ekd = this.LIZLLL) != null) {
                interfaceC377680Ekd.LIZ(listEmptyList);
            }
            LJIIL(c377670EkcLJIILIIL, param, listEmptyList, CollectionsKt__CollectionsKt.emptyList());
            return c377670EkcLJIILIIL;
        }
        C377670Ekc<Unit> c377670EkcLIZIZ = C377820Ekr.LIZIZ(Unit.INSTANCE);
        storageActionLog.LIZ("data not found, no need update");
        storageActionLog.LIZJ(c377670EkcLIZIZ, null);
        return c377670EkcLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC377620EkX
    public final C377670Ekc<Unit> LIZ(List<? extends E> items, StorageOperateParam param, InterfaceC377890Eky<E> handler) {
        InterfaceC377680Ekd<E> interfaceC377680Ekd;
        InterfaceC377530EkO interfaceC377530EkO;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(handler, "handler");
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.UPDATE_CONFLICT, this.LIZJ, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataItems:");
        sb.append(LocalizeUtils.LIZIZ(items));
        storageActionLog.LJFF(StringBuilderCache.release(sb));
        storageActionLog.LIZLLL();
        storageActionLog.LIZ("step 1 findByIds start, ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC377530EkO) it.next()).getPrimaryKey());
        }
        C377670Ekc<List<E>> c377670EkcLJIIJJI = LJIIJJI(arrayList, param);
        LinkedHashMap linkedHashMap = null;
        if (!c377670EkcLJIIJJI.LIZJ()) {
            storageActionLog.LIZ("first step findByIds failed");
            storageActionLog.LIZJ(c377670EkcLJIIJJI, null);
            return C377820Ekr.LIZ(new LocalizeDbException("find failed", 0));
        }
        List list = (List) c377670EkcLJIIJJI.LIZ;
        if (list != null) {
            linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((InterfaceC377530EkO) obj).getPrimaryKey(), obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it2 = items.iterator();
        while (it2.hasNext()) {
            InterfaceC377530EkO interfaceC377530EkO2 = (InterfaceC377530EkO) it2.next();
            String primaryKey = interfaceC377530EkO2.getPrimaryKey();
            if (linkedHashMap != null && (interfaceC377530EkO = (InterfaceC377530EkO) linkedHashMap.get(primaryKey)) != null) {
                handler.LIZ(interfaceC377530EkO, interfaceC377530EkO2);
                interfaceC377530EkO2 = interfaceC377530EkO;
            }
            arrayList2.add(interfaceC377530EkO2);
        }
        storageActionLog.LJ("realReplace");
        C377670Ekc<Unit> c377670EkcLJIILIIL = LJIILIIL(arrayList2, param);
        storageActionLog.LIZJ(c377670EkcLJIILIIL, new ALambdaS892S0100000_8(items, (List<? extends C0FCX>) 303));
        if (c377670EkcLJIILIIL.LIZJ() && (interfaceC377680Ekd = this.LIZLLL) != null) {
            interfaceC377680Ekd.LIZ(items);
        }
        LJIIL(c377670EkcLJIILIIL, param, items, CollectionsKt__CollectionsKt.emptyList());
        return c377670EkcLJIILIIL;
    }

    public final void LJIIL(C377670Ekc<Unit> c377670Ekc, StorageOperateParam storageOperateParam, List<? extends E> list, List<String> list2) {
        if (c377670Ekc.LIZJ()) {
            MutableSharedFlow<C377170Ejo> mutableSharedFlow = DataChangeManager.LIZ;
            DataChangeManager.LIZIZ(new C377930El2(this.LIZ, this.LIZJ));
            if ((!list.isEmpty()) || (!list2.isEmpty())) {
                DataChangeManager.LIZJ(this.LIZJ, new ALambdaS129S0400000_8((DbTableOperateProxy) this, storageOperateParam, (StorageOperateParam) list, (List) list2, (List<String>) 1));
            }
        }
    }
}
