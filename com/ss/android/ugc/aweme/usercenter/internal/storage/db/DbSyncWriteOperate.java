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
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DbSyncWriteOperate<E extends AbstractC380560EpH> implements InterfaceC379770Eo0<E> {
    public final UCTable LIZ;
    public final String LIZIZ;
    public final C380600EpL<? extends IBaseDao<E>> LIZJ;
    public final C380640EpP LIZLLL;

    public final IBaseDao<E> LIZIZ() {
        IBaseDao<E> iBaseDaoLIZIZ = this.LIZJ.LIZIZ();
        if (iBaseDaoLIZIZ == null) {
            C379350EnK.LJI("write_sync, db dao not available");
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
        sb.append("write_sync, ");
        sb.append(this.LIZIZ);
        sb.append(", deleteAll");
        C379350EnK.LJI(StringBuilderCache.release(sb));
        if (function1 != null) {
            Object objLIZIZ = this.LIZLLL.LIZIZ("query_all", new ALambdaS839S0100000_8(iBaseDaoLIZIZ, 417));
            if (Result.m1872isFailureimpl(objLIZIZ) || objLIZIZ == null) {
                objLIZIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            function1.invoke(objLIZIZ);
        }
        boolean zLIZLLL = this.LIZLLL.LIZLLL("delete_all", new ALambdaS839S0100000_8(iBaseDaoLIZIZ, 418));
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
        sb.append("write_sync, ");
        sb.append(this.LIZIZ);
        sb.append(", upsert ");
        sb.append(UserCenterUtils.LIZIZ(items));
        C379350EnK.LJI(StringBuilderCache.release(sb));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            AbstractC380560EpH abstractC380560EpH = (AbstractC380560EpH) it.next();
            abstractC380560EpH.LIZJ = false;
            abstractC380560EpH.LIZ = 0L;
            abstractC380560EpH.LIZIZ = UserCenterUtils.LIZJ();
        }
        boolean zLIZLLL = this.LIZLLL.LIZLLL("update", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, items, (List<String>) 72));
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
        sb.append("write_sync, ");
        sb.append(this.LIZIZ);
        sb.append(", update ");
        sb.append(UserCenterUtils.LIZIZ(items));
        C379350EnK.LJI(StringBuilderCache.release(sb));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            AbstractC380560EpH abstractC380560EpH = (AbstractC380560EpH) it.next();
            abstractC380560EpH.LIZJ = false;
            abstractC380560EpH.LIZ = 0L;
            abstractC380560EpH.LIZIZ = UserCenterUtils.LIZJ();
        }
        boolean zLIZLLL = this.LIZLLL.LIZLLL("update", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, items, (List<String>) 71));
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
        sb.append("write_sync, ");
        sb.append(this.LIZIZ);
        sb.append(", delete ");
        sb.append(UserCenterUtils.LJ(primaryKeys));
        C379350EnK.LJI(StringBuilderCache.release(sb));
        if (function1 != null) {
            Object objLIZIZ = this.LIZLLL.LIZIZ("query", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, primaryKeys, (List<String>) 69));
            if (Result.m1872isFailureimpl(objLIZIZ) || objLIZIZ == null) {
                objLIZIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            function1.invoke(objLIZIZ);
        }
        boolean zLIZLLL = this.LIZLLL.LIZLLL("delete", new ALambdaS533S0200000_8(iBaseDaoLIZIZ, primaryKeys, (List<String>) 70));
        PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
        UCTable table = this.LIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        TableUnifyStateManager.LIZJ.onNext(table);
        return zLIZLLL;
    }

    public DbSyncWriteOperate(UCTable table, String logTag, ReentrantReadWriteLock lock, C380600EpL<? extends IBaseDao<E>> safeDbDao) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(safeDbDao, "safeDbDao");
        this.LIZ = table;
        this.LIZIZ = logTag;
        this.LIZJ = safeDbDao;
        this.LIZLLL = new C380640EpP(table, logTag, lock, safeDbDao);
    }
}
