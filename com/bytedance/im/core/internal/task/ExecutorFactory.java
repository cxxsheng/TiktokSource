package com.bytedance.im.core.internal.task;

import X.InterfaceC20452414tj;
import android.os.Looper;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.IMSdkFixMsgNotShownConfig;
import com.bytedance.im.core.exp.ImSdkMsgNotShownFixAB;
import com.bytedance.im.core.exp.ImTaskMonitorAB;
import com.bytedance.im.core.internal.task.PriorityTask;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.ThreadPoolService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ExecutorFactory extends MultiInstanceBaseObject implements InterfaceC20452414tj {
    public final Object A;
    public final Object B;
    public final Object C;
    public final PthreadHandlerThreadV2 D;
    public final TransmitHandler a;
    public volatile ExecutorService b;
    public volatile ExecutorService c;
    public volatile ExecutorService d;
    public volatile ExecutorService e;
    public volatile ExecutorService f;
    public volatile ExecutorService g;
    public volatile ExecutorService h;
    public volatile ExecutorService i;
    public volatile ExecutorService j;
    public volatile ExecutorService k;
    public volatile ExecutorService l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7852m;
    public final Object n;
    public final Object o;
    public final Object p;
    public final Object q;
    public final Object r;
    public final Object s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f7853t;
    public final Object u;
    public final Object v;
    public final Object w;
    public final Object x;
    public final Object y;
    public final Object z;

    public final Looper i3() {
        return this.D.getLooper();
    }

    @Override // X.InterfaceC20452414tj
    public final Executor LLLLLLLLL() {
        if (this.c == null) {
            synchronized (this.o) {
                if (this.c == null) {
                    this.c = getIMClient().getBridge().getHostUtils().getImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("WCDB2ReceiveMsg"));
                    g3(this.c);
                }
            }
        }
        return this.c;
    }

    @Override // X.InterfaceC20452414tj
    public final Executor h0() {
        if (this.b == null) {
            synchronized (this.n) {
                if (this.b == null) {
                    this.b = getIMClient().getBridge().getHostUtils().getImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("WCDB2SendMsg"));
                    g3(this.b);
                }
            }
        }
        return this.b;
    }

    @Override // X.InterfaceC20452414tj
    public final Executor I0() {
        if (this.f == null) {
            synchronized (this.r) {
                if (this.f == null) {
                    if (ImTaskMonitorAB.LIZ(this.imSdkContext).getOpen()) {
                        this.f = getHostUtils().getImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("single"));
                    } else {
                        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(SdkThreadFactory.LIZ("single"));
                    }
                    h3(this.f);
                }
            }
        }
        return this.f;
    }

    @Override // X.InterfaceC20452414tj
    public final Executor LLIILII() {
        if (this.g == null) {
            synchronized (this.s) {
                if (this.g == null) {
                    if (ImTaskMonitorAB.LIZ(this.imSdkContext).getOpen()) {
                        this.g = getHostUtils().getImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("single"));
                    } else {
                        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(SdkThreadFactory.LIZIZ());
                    }
                    g3(this.g);
                }
            }
        }
        return this.g;
    }

    @Override // X.InterfaceC20452414tj
    public final Executor LLLLZLLIL() {
        if (this.k == null) {
            synchronized (this.w) {
                if (this.k == null) {
                    if (ImTaskMonitorAB.LIZ(this.imSdkContext).getOpen()) {
                        this.k = getHostUtils().getImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("receive_msg_db"));
                    } else {
                        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(SdkThreadFactory.LIZ("receive"));
                    }
                    g3(this.k);
                }
            }
        }
        return this.k;
    }

    @Override // X.InterfaceC20452414tj
    public final Executor O() {
        if (this.h == null) {
            synchronized (this.f7853t) {
                if (this.h == null) {
                    if (ImTaskMonitorAB.LIZ(this.imSdkContext).getOpen()) {
                        this.h = getHostUtils().getImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("max_send"));
                    } else {
                        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(SdkThreadFactory.LIZ("max_send"));
                    }
                    h3(this.h);
                }
            }
        }
        return this.h;
    }

    @Override // X.InterfaceC20452414tj
    public final Executor b1() {
        if (this.i == null) {
            synchronized (this.u) {
                if (this.i == null) {
                    if (ImTaskMonitorAB.LIZ(this.imSdkContext).getOpen()) {
                        this.i = getHostUtils().getImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("max_receive"));
                    } else {
                        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(SdkThreadFactory.LIZ("max_receive"));
                    }
                    h3(this.i);
                }
            }
        }
        return this.i;
    }

    @Override // X.InterfaceC20452414tj
    public final Executor LJJLL() {
        if (this.d == null) {
            synchronized (this.p) {
                if (this.d == null) {
                    IMSdkFixMsgNotShownConfig iMSdkFixMsgNotShownConfigLIZ = ImSdkMsgNotShownFixAB.LIZ(this.imSdkContext);
                    if (iMSdkFixMsgNotShownConfigLIZ.getEnableFixLoadMsgThread()) {
                        this.d = getHostUtils().getImThreadPoolExecutor(1, iMSdkFixMsgNotShownConfigLIZ.getLoadMsgThreadCount(), iMSdkFixMsgNotShownConfigLIZ.getLoadMsgTimeoutSeconds(), TimeUnit.SECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("initMsgList"));
                    } else if (ImTaskMonitorAB.LIZ(this.imSdkContext).getOpen()) {
                        this.d = getHostUtils().getImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), SdkThreadFactory.LIZ("receive"));
                    } else {
                        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(SdkThreadFactory.LIZ("receive"));
                    }
                    g3(this.d);
                    IMSdkContext context = this.imSdkContext;
                    Intrinsics.checkNotNullParameter(context, "context");
                    ABSettingsManager.LIZ.getClass();
                    boolean z = false;
                    if (ABSettingsManager.LIZIZ(context, "im_enter_chat_init_msg_sdk_thread_priority_exp", 0, false) > 0) {
                        z = true;
                    }
                    if (z && (this.d instanceof ThreadPoolExecutor)) {
                        ThreadPoolExecutor executor = (ThreadPoolExecutor) this.d;
                        Intrinsics.checkNotNullParameter(executor, "executor");
                        ThreadPoolService.INSTANCE.transformExecutor(executor, 11);
                    }
                }
            }
        }
        return this.d;
    }

    @Override // X.InterfaceC20452414tj
    public final Executor LLIIIZ() {
        if (this.e == null) {
            ExecutorService executorService = getIMClient().getOptions().defaultExecutor;
            if (executorService != null) {
                this.e = executorService;
                this.f7852m = true;
            } else {
                synchronized (this.q) {
                    if (this.e == null) {
                        logi("getDefaultExecutor use PriorityThreadPool");
                        if (ImTaskMonitorAB.LIZ(this.imSdkContext).getOpen()) {
                            this.e = getHostUtils().getImThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), UserPublishActiveness.INVALID_VALUE, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(100, new Comparator() { // from class: X.14jZ
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    int i;
                                    Object obj3 = (Runnable) obj;
                                    Object obj4 = (Runnable) obj2;
                                    int i2 = 0;
                                    if (obj3 instanceof PriorityTask) {
                                        i = ((PriorityTask) obj3).a;
                                    } else {
                                        i = 0;
                                    }
                                    if (obj4 instanceof PriorityTask) {
                                        i2 = ((PriorityTask) obj4).a;
                                    }
                                    return i2 - i;
                                }
                            }), new QinxueThreadFactory(this));
                        } else {
                            this.e = new TransmitThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), UserPublishActiveness.INVALID_VALUE, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(100, new Comparator() { // from class: X.14ja
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    int i;
                                    Object obj3 = (Runnable) obj;
                                    Object obj4 = (Runnable) obj2;
                                    int i2 = 0;
                                    if (obj3 instanceof PriorityTask) {
                                        i = ((PriorityTask) obj3).a;
                                    } else {
                                        i = 0;
                                    }
                                    if (obj4 instanceof PriorityTask) {
                                        i2 = ((PriorityTask) obj4).a;
                                    }
                                    return i2 - i;
                                }
                            }), new QinxueThreadFactory(this));
                        }
                    } else {
                        logi("getDefaultExecutor use FixedThreadPool");
                        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(Runtime.getRuntime().availableProcessors(), SdkThreadFactory.LIZ("default"));
                    }
                    g3(this.e);
                    this.f7852m = false;
                }
            }
        }
        return this.e;
    }

    public final void j3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shutDown():");
        sb.append(Log.getStackTraceString(new Throwable("just for log")));
        logi(StringBuilderCache.release(sb));
        if (this.b != null) {
            synchronized (this.n) {
                if (this.b != null) {
                    this.b.shutdown();
                    this.b = null;
                }
            }
        }
        if (this.c != null) {
            synchronized (this.o) {
                if (this.c != null) {
                    this.c.shutdown();
                    this.c = null;
                }
            }
        }
        if (!this.f7852m && this.e != null) {
            synchronized (this.q) {
                if (!this.f7852m && this.e != null) {
                    this.e.shutdown();
                    this.e = null;
                }
            }
        }
        if (this.f != null) {
            synchronized (this.r) {
                if (this.f != null) {
                    this.f.shutdown();
                    this.f = null;
                }
            }
        }
        if (this.g != null) {
            synchronized (this.s) {
                if (this.g != null) {
                    this.g.shutdown();
                    this.g = null;
                }
            }
        }
        if (this.h != null) {
            synchronized (this.f7853t) {
                if (this.h != null) {
                    this.h.shutdown();
                    this.h = null;
                }
            }
        }
        if (this.i != null) {
            synchronized (this.u) {
                if (this.i != null) {
                    this.i.shutdown();
                    this.i = null;
                }
            }
        }
        if (this.j != null) {
            synchronized (this.v) {
                if (this.j != null) {
                    this.j.shutdown();
                    this.j = null;
                }
            }
        }
        if (this.k != null) {
            synchronized (this.w) {
                if (this.k != null) {
                    this.k.shutdown();
                    this.k = null;
                }
            }
        }
        if (this.l != null) {
            synchronized (this.B) {
                if (this.l != null) {
                    this.l.shutdown();
                    this.l = null;
                }
            }
        }
    }

    /* renamed from: com.bytedance.im.core.internal.task.ExecutorFactory$1, reason: invalid class name */
    public class AnonymousClass1 implements RejectedExecutionHandler {
        public AnonymousClass1() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            ExecutorFactory.this.logd("getNormPrioritySingleExecutorForPbLog rejectedExecution");
        }
    }

    @Override // X.InterfaceC20452414tj
    public final IImHandler b3(IHandle iHandle) {
        return getHostUtils().getHandler(this.D.getLooper(), iHandle, true);
    }

    public final void g3(Executor executor) {
        if (executor == null || !(executor instanceof ThreadPoolExecutor)) {
            return;
        }
        h3(executor);
    }

    public final void h3(Executor executor) {
        if (!(executor instanceof ThreadPoolExecutor)) {
            return;
        }
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executor;
        RejectedExecutionHandler rejectedExecutionHandler = getIMClient().getBridge().getRejectedExecutionHandler();
        if (rejectedExecutionHandler != null) {
            threadPoolExecutor.setRejectedExecutionHandler(rejectedExecutionHandler);
        }
    }

    /* loaded from: classes3.dex */
    public class QinxueThreadFactory implements ThreadFactory {
        public final ThreadGroup a;
        public final AtomicInteger b;
        public final String c;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append(this.b.getAndIncrement());
            TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
            ThreadMethodProxy.setPriority(transmitThread, 10);
            return transmitThread;
        }

        public QinxueThreadFactory(ExecutorFactory executorFactory) {
            ThreadGroup threadGroup;
            AtomicInteger atomicInteger = new AtomicInteger(1);
            this.b = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
            }
            this.a = threadGroup;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("qinxue-pool-");
            sb.append(atomicInteger.getAndIncrement());
            sb.append("-thread-");
            this.c = StringBuilderCache.release(sb);
        }
    }

    @Override // X.InterfaceC20452414tj
    public final String LLLLIILL(Executor executor) {
        if (executor == null) {
            return "unknown";
        }
        if (executor == this.e) {
            return "default";
        }
        if (executor == this.c) {
            return "receive";
        }
        if (executor == this.b) {
            return "send";
        }
        if (executor == this.f) {
            return "common";
        }
        if (executor == this.g) {
            return "pb_log";
        }
        if (executor == this.h) {
            return "max_send";
        }
        if (executor == this.i) {
            return "max_receive";
        }
        if (executor == this.j) {
            return "fix_msg";
        }
        if (executor != this.k) {
            return "unknown";
        }
        return "receive_msg_db";
    }

    public ExecutorFactory(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.n = new Object();
        this.o = new Object();
        this.p = new Object();
        this.q = new Object();
        this.r = new Object();
        this.s = new Object();
        this.f7853t = new Object();
        this.u = new Object();
        this.v = new Object();
        this.w = new Object();
        this.x = new Object();
        this.y = new Object();
        this.z = new Object();
        this.A = new Object();
        this.B = new Object();
        this.C = new Object();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("IM-ExcFac");
        this.D = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "ExecutorFactory_<init>_mHandler");
        this.a = transmitHandler;
    }
}
