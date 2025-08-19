package com.ss.android.ugc.aweme.localize.core.storage;

import X.C376760Ej9;
import X.C376850EjI;
import X.C376980EjV;
import X.C377490EkK;
import X.C377660Ekb;
import X.C387380F0r;
import X.InterfaceC371120Ea3;
import X.InterfaceC376920EjP;
import X.InterfaceC376930EjQ;
import X.InterfaceC377340Ek5;
import X.InterfaceC377510EkM;
import X.InterfaceC377530EkO;
import X.InterfaceC377620EkX;
import X.InterfaceC377640EkZ;
import X.InterfaceC377680Ekd;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.core.storage.db.DbTableOperateProxy;
import com.ss.android.ugc.aweme.localize.core.storage.db.dao.SafeDbDao;
import com.ss.android.ugc.aweme.localize.core.storage.db.dao.StorageDaoWrapper;
import com.ss.android.ugc.aweme.localize.core.storage.memory.LocalizeMemoryCache;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class TableStorageV2<E extends InterfaceC377530EkO> implements InterfaceC376920EjP<E> {
    public final String LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC376920EjP
    public final String getTargetUid() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC376920EjP
    public final InterfaceC377510EkM<E> LIZIZ() {
        return ((LocalizeMemoryCache) this.LIZLLL.getValue()).LIZ();
    }

    @Override // X.InterfaceC376920EjP
    public final InterfaceC377620EkX<E> LIZJ() {
        return (InterfaceC377620EkX) this.LJI.getValue();
    }

    @Override // X.InterfaceC376920EjP
    public final InterfaceC377620EkX<E> LIZLLL() {
        return (InterfaceC377620EkX) this.LJ.getValue();
    }

    @Override // X.InterfaceC376920EjP
    public final InterfaceC377620EkX<E> LJ() {
        return (InterfaceC377620EkX) this.LJFF.getValue();
    }

    @Override // X.InterfaceC376920EjP
    public final void release() {
        LocalizeMemoryCache localizeMemoryCache = (LocalizeMemoryCache) this.LIZLLL.getValue();
        if (localizeMemoryCache.LIZIZ) {
            C377490EkK c377490EkKLIZIZ = localizeMemoryCache.LIZIZ();
            c377490EkKLIZIZ.LIZIZ.clear();
            c377490EkKLIZIZ.LIZ = false;
        }
        ((SafeDbDao) this.LJII.getValue()).LIZJ = true;
    }

    @Override // X.InterfaceC376920EjP
    public final Object LIZ(Continuation<? super Unit> continuation) {
        Object objLIZJ = ((LocalizeMemoryCache) this.LIZLLL.getValue()).LIZJ("preload", continuation);
        if (objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZJ;
        }
        return Unit.INSTANCE;
    }

    public final InterfaceC377620EkX<E> LJFF(Function1<? super InterfaceC377640EkZ<E>, ? extends InterfaceC376930EjQ<E>> function1) {
        if (!C376850EjI.LIZ(this.LIZ, true)) {
            ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
            LocalizeLog.LIZLLL(this.LIZ).LIZ(C376980EjV.LIZIZ, "getDaoSafely null, table not enable");
            return new C377660Ekb();
        }
        DbTableOperateProxy dbTableOperateProxy = new DbTableOperateProxy(this.LIZIZ, new StorageDaoWrapper(this.LIZ, (SafeDbDao) this.LJII.getValue(), new ALambdaS892S0100000_8(function1, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 301)), this.LIZ);
        if (((C376760Ej9) this.LIZJ.getValue()).LIZLLL) {
            final InterfaceC377510EkM<E> interfaceC377510EkMLIZIZ = LIZIZ();
            dbTableOperateProxy.LIZLLL = (InterfaceC377680Ekd<E>) new InterfaceC377680Ekd<V>(interfaceC377510EkMLIZIZ) { // from class: X.0EkL
                public final InterfaceC377510EkM<V> LIZ;

                @Override // X.InterfaceC377680Ekd
                public final void LIZIZ() {
                    this.LIZ.deleteAll();
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC377510EkMLIZIZ, "memory");
                    this.LIZ = interfaceC377510EkMLIZIZ;
                }

                @Override // X.InterfaceC377680Ekd
                public final void LIZ(List<? extends V> items) {
                    Intrinsics.checkNotNullParameter(items, "items");
                    this.LIZ.LIZIZ(items);
                }

                @Override // X.InterfaceC377680Ekd
                public final void LIZJ(List items) {
                    Intrinsics.checkNotNullParameter(items, "items");
                    this.LIZ.LIZLLL(items, true);
                }

                @Override // X.InterfaceC377680Ekd
                public final void LIZLLL(List<String> ids) {
                    Intrinsics.checkNotNullParameter(ids, "ids");
                    this.LIZ.delete(ids);
                }
            };
        }
        return dbTableOperateProxy;
    }

    public TableStorageV2(Class entityClass, String tableName, String uid) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        this.LIZ = tableName;
        this.LIZIZ = uid;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorageV2<InterfaceC377530EkO>) 306));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorageV2<InterfaceC377530EkO>) 308));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorageV2<InterfaceC377530EkO>) 311));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorageV2<InterfaceC377530EkO>) 309));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorageV2<InterfaceC377530EkO>) 312));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorageV2<InterfaceC377530EkO>) 310));
    }
}
