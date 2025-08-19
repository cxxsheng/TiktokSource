package com.bytedance.live.artist.core;

import X.AbstractC1602080rgR;
import X.C1602050rgO;
import X.C1602170rga;
import X.C1606840ro7;
import X.C21562219Jx;
import X.C21562319Jy;
import X.InterfaceC1602180rgb;
import X.InterfaceC1636200sZT;
import com.GlobalProxyLancet;
import com.bytedance.live.artist.render.RenderRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* loaded from: classes40.dex */
public final class CoreEngine {
    public final Executor LIZ;
    public final CompletableJob LIZIZ;
    public final CoroutineContext LIZJ;
    public final CoroutineScope LIZLLL;
    public final CoroutineScope LJ;
    public boolean LJFF;
    public boolean LJI;
    public Channel<Runnable> LJII;
    public Job LJIIIIZZ;
    public final Channel<Float> LJIIIZ;
    public Job LJIIJ;
    public final List<Runnable> LJIIJJI;
    public final List<Runnable> LJIIL;
    public final Semaphore LJIILIIL;
    public final Function0<Unit> LJIILJJIL;
    public final C1606840ro7 LJIILL;
    public final long LJIILLIIL;
    public final C1602170rga LJIIZILJ;
    public final InterfaceC1602180rgb LJIJ;
    public final InterfaceC1636200sZT LJIJI;

    public final void LIZJ() {
        BuildersKt__Builders_commonKt.launch$default(this.LJ, null, null, new CoreEngine$release$1(this, null), 3, null);
    }

    public final void LIZLLL() {
        BuildersKt__Builders_commonKt.launch$default(this.LJ, null, null, new CoreEngine$start$1(this, null), 3, null);
    }

    public final void LJ() {
        BuildersKt__Builders_commonKt.launch$default(this.LJ, null, null, new CoreEngine$stop$1(this, null), 3, null);
    }

    public final void LJFF() {
        this.LJFF = false;
        this.LJIJI.LIZ();
        Job job = this.LJIIJ;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, "stop", null, 2, null);
        }
        this.LJIIJ = null;
        Job job2 = this.LJIIIIZZ;
        if (job2 != null) {
            JobKt__JobKt.cancel$default(job2, "stop", null, 2, null);
        }
        this.LJIIIIZZ = null;
        Channel<Runnable> channel = this.LJII;
        if (channel != null) {
            SendChannel.DefaultImpls.close$default(channel, null, 1, null);
        }
        this.LJII = null;
    }

    public final void LIZIZ(Runnable runnable) {
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new CoreEngine$postRunnable$1(this, runnable, null), 3, null);
    }

    public final void LJI(float f) {
        if (!this.LJFF) {
            return;
        }
        if (f <= 0) {
            f = 1000.0f / this.LJIILLIIL;
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new CoreEngine$update$1(this, f, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ java.lang.Object LIZ(java.lang.Runnable r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.bytedance.live.artist.core.CoreEngine$post$1
            if (r0 == 0) goto L2d
            r4 = r7
            com.bytedance.live.artist.core.CoreEngine$post$1 r4 = (com.bytedance.live.artist.core.CoreEngine$post$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L3b
            if (r1 != r0) goto L33
            java.lang.Object r1 = r4.L$2
            kotlinx.coroutines.sync.Semaphore r1 = (kotlinx.coroutines.sync.Semaphore) r1
            java.lang.Object r6 = r4.L$1
            java.lang.Object r0 = r4.L$0
            com.bytedance.live.artist.core.CoreEngine r0 = (com.bytedance.live.artist.core.CoreEngine) r0
            kotlin.ResultKt.throwOnFailure(r3)
            goto L50
        L2d:
            com.bytedance.live.artist.core.CoreEngine$post$1 r4 = new com.bytedance.live.artist.core.CoreEngine$post$1
            r4.<init>(r5, r7)
            goto L12
        L33:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3b:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.sync.Semaphore r1 = r5.LJIILIIL
            r4.L$0 = r5
            r4.L$1 = r6
            r4.L$2 = r1
            r4.label = r0
            java.lang.Object r0 = r1.acquire(r4)
            if (r0 != r2) goto L4f
            return r2
        L4f:
            r0 = r5
        L50:
            java.util.List<java.lang.Runnable> r0 = r0.LJIIJJI     // Catch: java.lang.Throwable -> L61
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L61
            boolean r0 = r0.add(r6)     // Catch: java.lang.Throwable -> L61
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)     // Catch: java.lang.Throwable -> L61
            r1.release()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L61:
            r0 = move-exception
            r1.release()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.live.artist.core.CoreEngine.LIZ(java.lang.Runnable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public CoreEngine(InterfaceC1602180rgb interfaceC1602180rgb, InterfaceC1636200sZT interfaceC1636200sZT, C1602170rga c1602170rga, Executor executor) {
        this.LJIJ = interfaceC1602180rgb;
        this.LJIJI = interfaceC1636200sZT;
        if (executor == null) {
            executor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(2, new ThreadFactory() { // from class: X.0GwG
                public final ThreadGroup a;
                public final AtomicInteger b = new AtomicInteger(1);
                public final String c;

                {
                    ThreadGroup threadGroup;
                    SecurityManager securityManager = System.getSecurityManager();
                    if (securityManager != null) {
                        threadGroup = securityManager.getThreadGroup();
                    } else {
                        threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
                    }
                    this.a = threadGroup;
                    this.c = "artist-core-thread-";
                }

                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    ThreadGroup threadGroup = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.c);
                    sb.append(this.b.getAndIncrement());
                    TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
                    if (transmitThread.isDaemon()) {
                        transmitThread.setDaemon(false);
                    }
                    if (transmitThread.getPriority() != 5) {
                        ThreadMethodProxy.setPriority(transmitThread, 5);
                    }
                    return transmitThread;
                }
            });
            Intrinsics.checkExpressionValueIsNotNull(executor, "Executors.newScheduledTh…l(2, CoreThreadFactory())");
        }
        this.LIZ = executor;
        CoroutineDispatcher coroutineDispatcherFrom = ExecutorsKt.from(executor);
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.LIZIZ = completableJobJob$default;
        CoroutineExceptionHandler.Key key = CoroutineExceptionHandler.Key;
        CoroutineContext coroutineContextPlus = completableJobJob$default.plus(coroutineDispatcherFrom).plus(new C21562219Jx(key, this));
        this.LIZJ = coroutineContextPlus;
        this.LIZLLL = CoroutineScopeKt.CoroutineScope(coroutineContextPlus);
        this.LJ = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()).plus(new C21562319Jy(key, this)));
        this.LJIIIZ = ChannelKt.Channel(-1);
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJIILIIL = SemaphoreKt.Semaphore$default(1, 0, 2, null);
        this.LJIILJJIL = new ALambdaS875S0100000_44(this, 39);
        this.LJIILL = new C1606840ro7(this);
        this.LJIILLIIL = 60L;
        C1602050rgO c1602050rgO = new C1602050rgO();
        ((ArrayList) c1602050rgO.LIZ).add(new AbstractC1602080rgR() { // from class: X.0rg9
            @Override // X.AbstractC1602080rgR
            public final void LIZIZ(RenderRequest renderRequest, float f) {
                C1606840ro7 c1606840ro7 = this.LIZ;
                if (c1606840ro7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_engineContext");
                }
                c1606840ro7.LIZ.LIZIZ();
            }
        });
        ((ArrayList) c1602050rgO.LIZ).addAll(c1602170rga.LIZ);
        ((ArrayList) c1602050rgO.LIZ).add(new AbstractC1602080rgR() { // from class: X.0rgI
            public final C1601980rgH LIZIZ = new C1601980rgH();

            @Override // X.AbstractC1602080rgR
            public final void LIZIZ(RenderRequest renderRequest, float f) {
                C1601980rgH c1601980rgH = this.LIZIZ;
                c1601980rgH.a = f;
                renderRequest.LIZ(c1601980rgH);
            }
        });
        C1602170rga c1602170rga2 = new C1602170rga(c1602050rgO.LIZ);
        this.LJIIZILJ = c1602170rga2;
        c1602170rga2.LIZ(new ALambdaS916S0100000_32(this, 985));
    }
}
