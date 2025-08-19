package com.ss.android.ugc.aweme.localize.core.storage.memory;

import X.C376850EjI;
import X.C376980EjV;
import X.C377490EkK;
import X.InterfaceC377340Ek5;
import X.InterfaceC377510EkM;
import X.InterfaceC377530EkO;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeCoroutineTools;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class LocalizeMemoryCache<V extends InterfaceC377530EkO> {
    public final String LIZ;
    public final boolean LIZIZ;
    public Function0<? extends Result<? extends List<? extends V>>> LIZJ;
    public long LIZLLL;
    public int LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final C377490EkK<V> LIZIZ() {
        return (C377490EkK) this.LJFF.getValue();
    }

    public final InterfaceC377510EkM<V> LIZ() {
        if (this.LIZIZ) {
            C377490EkK<V> c377490EkKLIZIZ = LIZIZ();
            if (c377490EkKLIZIZ.getState() != MemoryCacheState.Ready && ((this.LIZLLL == 0 || System.currentTimeMillis() - this.LIZLLL >= 60000) && this.LJ < 5)) {
                BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), null, null, new LocalizeMemoryCache$dataOperate$1(this, null), 3, null);
            }
            return c377490EkKLIZIZ;
        }
        return (InterfaceC377510EkM) this.LJI.getValue();
    }

    public final void LIZLLL(String str) {
        Function0<? extends Result<? extends List<? extends V>>> function0 = this.LIZJ;
        if (function0 == null) {
            return;
        }
        this.LJ++;
        Object objM1875unboximpl = function0.invoke().m1875unboximpl();
        if (Result.m1873isSuccessimpl(objM1875unboximpl)) {
            LIZIZ().LIZLLL((List) objM1875unboximpl, C376850EjI.LIZIZ(this.LIZ));
            ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
            InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(this.LIZ);
            C376980EjV c376980EjV = C376980EjV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadIntoMemory from ");
            sb.append(str);
            sb.append(" onSuccess, ");
            sb.append(LIZIZ().getState());
            sb.append(", count:");
            sb.append(LIZIZ().count());
            interfaceC377340Ek5LIZLLL.LIZ(c376980EjV, StringBuilderCache.release(sb));
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objM1875unboximpl);
        if (thM1869exceptionOrNullimpl != null) {
            ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap2 = LocalizeLog.LIZ;
            InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL2 = LocalizeLog.LIZLLL(this.LIZ);
            C376980EjV c376980EjV2 = C376980EjV.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadIntoMemory from ");
            sb2.append(str);
            sb2.append(" failed, ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            interfaceC377340Ek5LIZLLL2.LIZ(c376980EjV2, StringBuilderCache.release(sb2));
        }
    }

    public LocalizeMemoryCache(String table, boolean z) {
        Intrinsics.checkNotNullParameter(table, "table");
        this.LIZ = table;
        this.LIZIZ = z;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(275));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(276));
    }

    public final Object LIZJ(String str, Continuation<? super Unit> continuation) {
        this.LIZLLL = System.currentTimeMillis();
        if (this.LIZIZ && LIZIZ().getState() != MemoryCacheState.Ready && this.LIZJ != null) {
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeMemoryCache$loadIntoMemory$2(this, str, null), continuation);
            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objWithContext;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
