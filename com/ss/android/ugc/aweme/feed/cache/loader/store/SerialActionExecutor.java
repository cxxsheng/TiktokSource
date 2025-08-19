package com.ss.android.ugc.aweme.feed.cache.loader.store;

import X.C1240190iGk;
import X.InterfaceC1240220iGn;
import X.InterfaceC1240230iGo;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.loader.store.SerialActionExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SerialActionExecutor implements InterfaceC1240230iGo {
    public static final Lazy<SerialActionExecutor> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(836));
    public final Map<Integer, InterfaceC1240220iGn> LIZ = new LinkedHashMap();
    public final BlockingQueue<InterfaceC1240220iGn> LIZIZ = new LinkedBlockingQueue();
    public final Executor LIZJ;
    public final AtomicBoolean LIZLLL;

    public SerialActionExecutor() {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.LIZJ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        this.LIZLLL = new AtomicBoolean(false);
    }

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryExecute isExecuting: ");
        sb.append(this.LIZLLL.get());
        StringBuilderCache.release(sb);
        if (!this.LIZIZ.isEmpty() && this.LIZLLL.compareAndSet(false, true)) {
            this.LIZJ.execute(new Runnable() { // from class: X.0iGp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SerialActionExecutor serialActionExecutor = this.a;
                    InterfaceC1240220iGn interfaceC1240220iGn = (InterfaceC1240220iGn) ((LinkedBlockingQueue) serialActionExecutor.LIZIZ).poll();
                    if (interfaceC1240220iGn != null) {
                        interfaceC1240220iGn.LIZ(serialActionExecutor);
                    }
                }
            });
        }
    }

    public final void LIZIZ(InterfaceC1240220iGn action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((LinkedBlockingQueue) this.LIZIZ).offer(action);
        LIZJ();
    }

    @Override // X.InterfaceC1240230iGo
    public final void LIZ(InterfaceC1240220iGn action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C1240190iGk) {
            synchronized (this.LIZ) {
                this.LIZ.remove(Integer.valueOf(((C1240190iGk) action).LIZIZ));
            }
        }
        this.LIZLLL.set(false);
        LIZJ();
    }
}
