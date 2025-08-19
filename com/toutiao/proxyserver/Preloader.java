package com.toutiao.proxyserver;

import X.AbstractC20141513kg;
import X.C13TT;
import X.C13VC;
import X.C13VE;
import X.C13VT;
import X.C13VU;
import X.C13VW;
import X.C19842712da;
import X.C20063913Vq;
import X.C20141413kf;
import X.C20143113kw;
import X.C20143213kx;
import X.C20143913l4;
import X.C20145513lK;
import X.C20146313lS;
import X.InterfaceC20143513l0;
import X.InterfaceC20143713l2;
import X.RunnableC20143313ky;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.toutiao.proxyserver.Preloader;
import com.toutiao.proxyserver.Proxy;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes36.dex */
public final class Preloader {
    public static volatile Preloader LJIIJJI;
    public static final C13VC LJIIL = new C13VC();
    public final SparseArray<Map<String, C20143913l4>> LIZ;
    public final BlockingQueue<Runnable> LIZIZ;
    public final TransmitThreadPoolExecutor LIZJ;
    public volatile C19842712da LIZLLL;
    public volatile C13VU LJ;
    public volatile C13VW LJFF;
    public final List<InterfaceC20143513l0> LJI;
    public final C20143113kw LJII;
    public volatile long LJIIIIZZ;
    public volatile long LJIIIZ;
    public volatile long LJIIJ;

    public static final class StackBlockingDeque<T> extends LinkedBlockingDeque<T> {
        public ThreadPoolExecutor executor;

        public StackBlockingDeque() {
        }

        public void setExecutor(ThreadPoolExecutor threadPoolExecutor) {
            synchronized (this) {
                if (this.executor == null) {
                    if (threadPoolExecutor != null) {
                        this.executor = threadPoolExecutor;
                    } else {
                        throw new NullPointerException("executor argument can't be null!");
                    }
                } else {
                    throw new IllegalStateException("You can only call setExecutor() once!");
                }
            }
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(T t2) {
            synchronized (this) {
                int poolSize = this.executor.getPoolSize();
                int activeCount = this.executor.getActiveCount();
                int maximumPoolSize = this.executor.getMaximumPoolSize();
                if (activeCount >= poolSize && poolSize < maximumPoolSize) {
                    C13VE.LJ("TAG_PROXY_TT", "create new preloader thread", null);
                    return false;
                }
                return offerFirst(t2);
            }
        }
    }

    public static Preloader LIZIZ() {
        if (LJIIJJI == null) {
            synchronized (Preloader.class) {
                if (LJIIJJI == null) {
                    LJIIJJI = new Preloader();
                }
            }
        }
        return LJIIJJI;
    }

    public final boolean LIZJ() {
        synchronized (this.LIZ) {
            for (int i = 0; i < this.LIZ.size(); i++) {
                SparseArray<Map<String, C20143913l4>> sparseArray = this.LIZ;
                Map<String, C20143913l4> map = sparseArray.get(sparseArray.keyAt(i));
                if (map != null && map.size() > 0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.13kw] */
    public Preloader() {
        SparseArray<Map<String, C20143913l4>> sparseArray = new SparseArray<>(2);
        this.LIZ = sparseArray;
        this.LJII = new InterfaceC20143713l2() { // from class: X.13kw
            @Override // X.InterfaceC20143713l2
            public final void LIZIZ(C20143913l4 c20143913l4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLazyUrlsProvided, key: ");
                sb.append(c20143913l4.h);
                C13VE.LIZIZ("TAG_PROXY_Preloader", StringBuilderCache.release(sb), null);
                int iLIZJ = c20143913l4.LIZJ();
                synchronized (this.LIZ.LIZ) {
                    Map<String, C20143913l4> map = this.LIZ.LIZ.get(iLIZJ);
                    if (!map.containsKey(c20143913l4.h)) {
                        map.put(c20143913l4.h, c20143913l4);
                    }
                }
            }

            @Override // X.InterfaceC20143713l2
            public final void LIZ(C20143913l4 c20143913l4) {
                int iLIZJ = c20143913l4.LIZJ();
                synchronized (this.LIZ.LIZ) {
                    Map<String, C20143913l4> map = this.LIZ.LIZ.get(iLIZJ);
                    if (map != null) {
                        map.remove(c20143913l4.h);
                    }
                }
                if (this.LIZ.LIZJ()) {
                    Preloader preloader = this.LIZ;
                    preloader.getClass();
                    C20146313lS.LJIIIIZZ(new RunnableC20143313ky(preloader));
                }
                InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
                if (interfaceC20059713Ua != null) {
                    C20146313lS.LJIIIIZZ(new Runnable(iLIZJ, c20143913l4) { // from class: X.13kq
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ C20143913l4 b;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((C13UT) this.a).LIZIZ(this.b.c.get(), 0L, this.b.d.get());
                        }

                        {
                            this.b = c20143913l4;
                        }
                    });
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("afterExecute, key: ");
                sb.append(c20143913l4.h);
                C13VE.LIZIZ("TAG_PROXY_Preloader", StringBuilderCache.release(sb), null);
            }
        };
        this.LJIIIIZZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJIIIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJIIJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        C13VC c13vc = LJIIL;
        if (c13vc.LIZ == null) {
            c13vc.LIZ = new StackBlockingDeque();
        }
        final BlockingQueue<Runnable> blockingQueue = c13vc.LIZ;
        this.LIZIZ = blockingQueue;
        TransmitHandler transmitHandler = C20146313lS.LIZ;
        int iMax = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        if (iMax < 1) {
            iMax = 1;
        } else if (iMax > 4) {
            iMax = 4;
        }
        iMax = C13VC.LIZIZ == 1 ? 1 : iMax;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(iMax, iMax, 60L, TimeUnit.SECONDS, blockingQueue, new ThreadFactory() { // from class: X.0H8C
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable) { // from class: X.0GxD
                    public CallbackRunnable _d_p;

                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay((IContextGetter) this);
                            try {
                                Process.setThreadPriority(10);
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                            super.run();
                        } finally {
                            StackCarrier.restore((IContextGetter) this);
                        }
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append("video-preload-");
                sb.append(transmitThread.getId());
                ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
                transmitThread.setDaemon(true);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("new preload thead: ");
                sb2.append(transmitThread.getName());
                C13VE.LJ("TAG_PROXY_Preloader", StringBuilderCache.release(sb2), null);
                return transmitThread;
            }
        }, new RejectedExecutionHandler() { // from class: X.13kz
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                try {
                    blockingQueue.offer(runnable);
                    C13VE.LJ("TAG_PROXY_TT", "task rejected in preloader, put first!!!", null);
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
        this.LIZJ = transmitThreadPoolExecutor;
        if (blockingQueue instanceof StackBlockingDeque) {
            ((StackBlockingDeque) blockingQueue).setExecutor(transmitThreadPoolExecutor);
        }
        this.LJI = new ArrayList();
        sparseArray.put(0, new HashMap());
        sparseArray.put(1, new HashMap());
    }

    public final void LIZ(int i, String str) {
        C20143913l4 c20143913l4Remove;
        synchronized (this.LIZ) {
            Map<String, C20143913l4> map = this.LIZ.get(i);
            if (map != null) {
                c20143913l4Remove = map.remove(str);
            } else {
                c20143913l4Remove = null;
            }
        }
        if (c20143913l4Remove != null) {
            c20143913l4Remove.LJIIIZ();
        }
        if (LIZJ()) {
            C20146313lS.LJIIIIZZ(new RunnableC20143313ky(this));
        }
    }

    public final void LJ(int i, String str, String... strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0) {
            LIZLLL(i, str, null, null, new C20145513lK(C20146313lS.LJFF(strArr)), false);
        }
    }

    public final void LIZLLL(int i, String str, List list, C13TT c13tt, C20145513lK c20145513lK, boolean z) {
        AbstractC20141513kg abstractC20141513kg;
        C20143913l4 c20143913l4LIZ;
        if (z) {
            abstractC20141513kg = this.LJFF;
        } else {
            abstractC20141513kg = this.LJ;
        }
        C19842712da c19842712da = this.LIZLLL;
        if (abstractC20141513kg != null && c19842712da != null) {
            if (i <= 0) {
                i = 10485759;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Preload urlsLazyProvider:");
            sb.append(c13tt);
            C13VE.LJFF("TAG_PROXY_Preloader", StringBuilderCache.release(sb), null);
            if (c13tt == null) {
                if (!TextUtils.isEmpty(str) && c20145513lK != null) {
                    String strLIZ = C20063913Vq.LIZ(str);
                    C13VT.LIZ.LIZJ(str, strLIZ);
                    File fileLJ = abstractC20141513kg.LJ(strLIZ);
                    if (fileLJ != null && fileLJ.length() >= i) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("no need preload, file size: ");
                        sb2.append(fileLJ.length());
                        sb2.append(", need preload size: ");
                        sb2.append(i);
                        C13VE.LJ("TAG_PROXY_Preloader", StringBuilderCache.release(sb2), null);
                        return;
                    }
                    if (!z && C20141413kf.LIZIZ().LIZJ(0, strLIZ)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("has pending proxy task, skip preload for key: ");
                        sb3.append(str);
                        C13VE.LJFF("TAG_PROXY_Preloader", StringBuilderCache.release(sb3), null);
                        return;
                    }
                    synchronized (this.LIZ) {
                        Map<String, C20143913l4> map = this.LIZ.get(0);
                        C20146313lS.LIZJ(list);
                        C20143213kx c20143213kx = new C20143213kx();
                        c20143213kx.LJ = abstractC20141513kg;
                        c20143213kx.LJFF = c19842712da;
                        if (!TextUtils.isEmpty(str)) {
                            c20143213kx.LIZ = str;
                            if (!TextUtils.isEmpty(strLIZ)) {
                                c20143213kx.LIZIZ = strLIZ;
                                c20143213kx.LIZJ = c20145513lK;
                                c20143213kx.LJI = list;
                                c20143213kx.LJII = i;
                                c20143213kx.LJIIIZ = this.LJII;
                                c20143213kx.LJIIJ = true;
                                c20143913l4LIZ = c20143213kx.LIZ();
                                map.put(strLIZ, c20143913l4LIZ);
                            } else {
                                throw new IllegalArgumentException("key == null");
                            }
                        } else {
                            throw new IllegalArgumentException("rawKey == null");
                        }
                    }
                } else {
                    return;
                }
            } else {
                C20143213kx c20143213kx2 = new C20143213kx();
                c20143213kx2.LJ = abstractC20141513kg;
                c20143213kx2.LJFF = c19842712da;
                c20143213kx2.LJI = list;
                c20143213kx2.LIZLLL = c13tt;
                c20143213kx2.LJII = i;
                c20143213kx2.LJIIIZ = this.LJII;
                c20143213kx2.LJIIJ = true;
                c20143913l4LIZ = c20143213kx2.LIZ();
            }
            this.LIZJ.execute(c20143913l4LIZ);
            return;
        }
        C13VE.LIZJ("TAG_PROXY_Preloader", "cache or videoProxyDB null in Preloader!!!", null);
    }
}
