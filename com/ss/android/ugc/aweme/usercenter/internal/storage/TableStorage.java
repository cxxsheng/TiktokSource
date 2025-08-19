package com.ss.android.ugc.aweme.usercenter.internal.storage;

import X.AbstractC380560EpH;
import X.C378720EmJ;
import X.C379760Enz;
import X.C379790Eo2;
import X.C379800Eo3;
import X.C379840Eo7;
import X.C380600EpL;
import X.C380650EpQ;
import X.InterfaceC378680EmF;
import X.InterfaceC379220En7;
import X.InterfaceC379390EnO;
import X.InterfaceC379550Ene;
import X.InterfaceC379560Enf;
import X.InterfaceC379770Eo0;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterAndroidDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterGlobalLockEnable;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.db.DbLocalWriteOperate;
import com.ss.android.ugc.aweme.usercenter.internal.storage.db.DbSyncWriteOperate;
import com.ss.android.ugc.aweme.usercenter.internal.storage.db.MemoryAndDbWriteOperate;
import com.ss.android.ugc.aweme.usercenter.internal.storage.db.TableOperate;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public abstract class TableStorage<M extends InterfaceC379220En7, E extends AbstractC380560EpH> implements InterfaceC379550Ene<M, E> {
    public final String LIZ;
    public final UCTable LIZIZ;
    public final ReentrantReadWriteLock LIZJ;
    public final Lazy LIZLLL;
    public final C379840Eo7<M> LJ;
    public final C379790Eo2<M> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public long LJIIIZ;

    public abstract C380600EpL<? extends IBaseDao<E>> LJIIJ();

    public abstract M LJIIJJI(E e);

    @Override // X.InterfaceC379550Ene
    public final String getTargetUid() {
        return this.LIZ;
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379390EnO<E> LJ() {
        return (InterfaceC379390EnO) this.LJII.getValue();
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379390EnO<E> LJI() {
        return (InterfaceC379390EnO) this.LJI.getValue();
    }

    @Override // X.InterfaceC379550Ene
    public final boolean LJII() {
        C379800Eo3<M> c379800Eo3LJIIL = LJIIL();
        if (c379800Eo3LJIIL == null || !c379800Eo3LJIIL.LIZJ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379770Eo0<M> LJIIIIZZ() {
        C379800Eo3<M> c379800Eo3LJIIL = LJIIL();
        if (c379800Eo3LJIIL == null) {
            return this.LJFF;
        }
        return c379800Eo3LJIIL;
    }

    public final C379800Eo3<M> LJIIL() {
        return (C379800Eo3) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC379550Ene
    public final void release() {
        C379800Eo3<M> c379800Eo3LJIIL = LJIIL();
        if (c379800Eo3LJIIL != null) {
            c379800Eo3LJIIL.LJIILJJIL();
        }
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC378680EmF<E> LIZIZ() {
        return new TableOperate(this.LIZIZ, this.LIZJ, (C380600EpL) this.LJIIIIZZ.getValue());
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379560Enf<M> LJFF() {
        C379800Eo3<M> c379800Eo3LJIIL = LJIIL();
        if (this.LIZIZ.getConfig().LIZ) {
            if (c379800Eo3LJIIL != null) {
                if (!c379800Eo3LJIIL.LIZJ && LJIILIIL()) {
                    BuildersKt__Builders_commonKt.launch$default((CoroutineScope) UCCoroutineTools.LIZJ.getValue(), null, null, new TableStorage$loadMemoryWithLimit$1(this, null), 3, null);
                }
                return c379800Eo3LJIIL;
            }
        } else if (c379800Eo3LJIIL != null) {
            return c379800Eo3LJIIL;
        }
        return this.LJ;
    }

    @Override // X.InterfaceC379550Ene
    public final boolean LJIIIZ() {
        if (!this.LIZIZ.getConfig().LIZ || !LJIILIIL()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(", loadMemoryWithLimit when read");
        UserCenterUtils.LJFF(StringBuilderCache.release(sb));
        return LJIILJJIL("ensure_load");
    }

    public final boolean LJIILIIL() {
        if (UserCenterAndroidDowngradeSettings.LIZ().LJ()) {
            if ((this.LJIIIZ == 0 || SystemClock.elapsedRealtime() - this.LJIIIZ >= UserCenterAndroidDowngradeSettings.LIZ().LJFF()) && C378720EmJ.LIZIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC379550Ene
    public final void LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LJIILJJIL(from);
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379770Eo0<E> LIZJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String str = this.LIZ;
        UCTable uCTable = this.LIZIZ;
        C379800Eo3<M> c379800Eo3LJIIL = LJIIL();
        UCTable uCTable2 = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append("->");
        sb.append(from);
        return new MemoryAndDbWriteOperate(str, uCTable, c379800Eo3LJIIL, new DbLocalWriteOperate(uCTable2, StringBuilderCache.release(sb), this.LIZJ, (C380600EpL) this.LJIIIIZZ.getValue()), new ALambdaS892S0100000_8((TableStorage) this, 399));
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379770Eo0<E> LIZLLL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String str = this.LIZ;
        UCTable uCTable = this.LIZIZ;
        C379800Eo3<M> c379800Eo3LJIIL = LJIIL();
        UCTable uCTable2 = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append("->");
        sb.append(from);
        return new MemoryAndDbWriteOperate(str, uCTable, c379800Eo3LJIIL, new DbSyncWriteOperate(uCTable2, StringBuilderCache.release(sb), this.LIZJ, (C380600EpL) this.LJIIIIZZ.getValue()), new ALambdaS892S0100000_8((TableStorage) this, 400));
    }

    public final boolean LJIILJJIL(String str) {
        C379800Eo3<M> c379800Eo3LJIIL = LJIIL();
        if (c379800Eo3LJIIL == null) {
            return false;
        }
        if (this.LIZIZ.getConfig().LIZ && this.LIZIZ.hasSync()) {
            if (this.LIZIZ.isMigrateNewArch()) {
                return false;
            }
            this.LJIIIZ = SystemClock.elapsedRealtime();
            Object objLJIIJ = LJI().LJIIJ();
            String message = null;
            if (Result.m1872isFailureimpl(objLJIIJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append(", loadIntoMemory from:");
                sb.append(str);
                sb.append(" failed, db read error, ");
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJIIJ);
                if (thM1869exceptionOrNullimpl != null) {
                    message = thM1869exceptionOrNullimpl.getMessage();
                }
                sb.append(message);
                UserCenterUtils.LJFF(StringBuilderCache.release(sb));
                return true;
            }
            if (Result.m1872isFailureimpl(objLJIIJ)) {
                objLJIIJ = null;
            }
            List listEmptyList = (List) objLJIIJ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listEmptyList) {
                if (!((AbstractC380560EpH) obj).LIZIZ()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(LJIIJJI((AbstractC380560EpH) it.next()));
            }
            c379800Eo3LJIIL.LJIILJJIL();
            C379760Enz.LIZJ(c379800Eo3LJIIL, arrayList2);
            c379800Eo3LJIIL.LIZJ = true;
            c379800Eo3LJIIL.LJIILIIL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZIZ);
            sb2.append(", loadIntoMemory from:");
            sb2.append(str);
            sb2.append(", count=");
            sb2.append(arrayList2.size());
            UserCenterUtils.LJFF(StringBuilderCache.release(sb2));
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LIZIZ);
        sb3.append(", loadIntoMemory from:");
        sb3.append(str);
        sb3.append(", skip, not sync");
        UserCenterUtils.LJFF(StringBuilderCache.release(sb3));
        return false;
    }

    public TableStorage(UCTable table, String uid) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock reentrantReadWriteLockPutIfAbsent;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(table, "table");
        this.LIZ = uid;
        this.LIZIZ = table;
        if (((Boolean) UserCenterGlobalLockEnable.LIZ.getValue()).booleanValue()) {
            reentrantReadWriteLock = C380650EpQ.LIZIZ;
        } else {
            ConcurrentHashMap<UCTable, ReentrantReadWriteLock> concurrentHashMap = C380650EpQ.LIZ;
            ReentrantReadWriteLock reentrantReadWriteLock2 = concurrentHashMap.get(table);
            if (reentrantReadWriteLock2 == null && (reentrantReadWriteLockPutIfAbsent = concurrentHashMap.putIfAbsent(table, (reentrantReadWriteLock2 = new ReentrantReadWriteLock()))) != null) {
                reentrantReadWriteLock2 = reentrantReadWriteLockPutIfAbsent;
            }
            Intrinsics.checkNotNull(reentrantReadWriteLock2);
            reentrantReadWriteLock = reentrantReadWriteLock2;
        }
        this.LIZJ = reentrantReadWriteLock;
        reentrantReadWriteLock.readLock();
        reentrantReadWriteLock.writeLock();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorage<InterfaceC379220En7, AbstractC380560EpH>) 412));
        this.LJ = new C379840Eo7<>();
        this.LJFF = new C379790Eo2<>();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorage<InterfaceC379220En7, AbstractC380560EpH>) 411));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorage<InterfaceC379220En7, AbstractC380560EpH>) 410));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, (TableStorage<InterfaceC379220En7, AbstractC380560EpH>) 409));
    }
}
