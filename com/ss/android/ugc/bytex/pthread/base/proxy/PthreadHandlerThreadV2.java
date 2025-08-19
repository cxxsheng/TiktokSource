package com.ss.android.ugc.bytex.pthread.base.proxy;

import android.os.Looper;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.aweme.coffee.hook.handlerthread.MessageQueueNativeHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.HandlerThreadOptUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ExtraProvider;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadProxy;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public class PthreadHandlerThreadV2 extends HandlerThreadProxyWrapper implements ExtraProvider {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public volatile boolean isHandlerThreadOptEnable;
    public ConcurrentHashMap<String, Object> mExtra;
    public final Object mLock;
    public volatile Looper mLooper;
    public final String mName;
    public int mPriority;
    public final Lazy mThreadProxy$delegate;
    public volatile int mThreadStatus;
    public volatile int mTid;
    public final Object tidLock;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PthreadHandlerThreadV2.class), "mThreadProxy", "getMThreadProxy()Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/ThreadProxy;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public PthreadHandlerThreadV2(String str) {
        super(str);
        this.mTid = -1;
        this.mThreadStatus = -1;
        this.mLock = new Object();
        this.tidLock = new Object();
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 236));
        this.mName = str;
    }

    public PthreadHandlerThreadV2(String str, int i) {
        super(str, i);
        this.mTid = -1;
        this.mThreadStatus = -1;
        this.mLock = new Object();
        this.tidLock = new Object();
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 236));
        this.mName = str;
    }

    private final ThreadProxy getMThreadProxy() {
        Lazy lazy = this.mThreadProxy$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (ThreadProxy) lazy.getValue();
    }

    private final boolean nowAlive() {
        IThreadProxy proxy = getProxy();
        return proxy != null ? proxy.isRealAlive() : isAlive();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.ExtraProvider
    public Object getExtra(String str) {
        return this.mExtra.get(str);
    }

    @Override // android.os.HandlerThread
    public Looper getLooper() {
        IThreadProxy proxy = getProxy();
        if (this.isHandlerThreadOptEnable) {
            if (proxy != null || this.mThreadStatus == 0) {
                return this.mLooper;
            }
            return null;
        }
        if (proxy == null) {
            return super.getLooper();
        }
        if (!proxy.isRealAlive()) {
            return null;
        }
        Looper looper = this.mLooper;
        if (looper != null) {
            return looper;
        }
        synchronized (this.mLock) {
            while (proxy.isRealAlive() && this.mLooper == null) {
                try {
                    this.mLock.wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.pro15.pth", "gloo1", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
        }
        return this.mLooper;
    }

    public final Looper getMLooper() {
        return this.mLooper;
    }

    public final int getMThreadStatus() {
        return this.mThreadStatus;
    }

    public final int getMTid() {
        return this.mTid;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider
    public IThreadProxy getProxy() {
        if (isEnable()) {
            return getMThreadProxy();
        }
        return null;
    }

    @Override // android.os.HandlerThread
    public int getThreadId() {
        if (!this.isHandlerThreadOptEnable) {
            return getProxy() != null ? this.mTid : super.getThreadId();
        }
        if (this.mTid != -1) {
            return this.mTid;
        }
        synchronized (this.tidLock) {
            while (this.mThreadStatus == 0 && this.mTid == -1) {
                try {
                    this.tidLock.wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.pro15.pth", "gthid", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
        }
        return this.mTid;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.ExtraProvider
    public Object removeExtra(String str) {
        return this.mExtra.remove(str);
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() {
        IThreadMonitor threadMonitor;
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        if (superThreadPool.isEnable(4)) {
            threadMonitor = null;
        } else {
            threadMonitor = superThreadPool.getThreadMonitor();
            if (threadMonitor != null) {
                threadMonitor.onThreadRunning(this);
            }
        }
        try {
            if (this.isHandlerThreadOptEnable) {
                synchronized (this.tidLock) {
                    this.mTid = Process.myTid();
                    this.tidLock.notifyAll();
                }
                HandlerThreadOptUtils.getLooperThreadLocal().set(this.mLooper);
                HandlerThreadOptUtils.setPtr(HandlerThreadOptUtils.getLooperMessageQueue(this.mLooper), HandlerThreadOptUtils.initMessageQueue());
                Looper looper = this.mLooper;
                if (looper == null) {
                    Intrinsics.throwNpe();
                }
                new QmiHandler(looper, "PthreadHandlerThreadV2_run").post(PthreadHandlerThreadV2Kt.EmptyRunnable);
            } else {
                if (getProxy() == null) {
                    super.run();
                    if (threadMonitor != null) {
                        threadMonitor.onThreadExit(this);
                    }
                    this.mThreadStatus = 1;
                    return;
                }
                this.mTid = Process.myTid();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                synchronized (this.mLock) {
                    this.mLooper = Looper.myLooper();
                    this.mLock.notifyAll();
                }
            }
            Process.setThreadPriority(this.mPriority);
            onLooperPrepared();
            IThreadMonitor threadMonitor2 = superThreadPool.getThreadMonitor();
            if (threadMonitor2 != null) {
                threadMonitor2.afterLooperPrepared(this);
            }
            Looper.loop();
            this.mTid = -1;
        } finally {
            if (threadMonitor != null) {
                threadMonitor.onThreadExit(this);
            }
            this.mThreadStatus = 1;
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.ExtraProvider
    public void setExtra(String str, Object obj) {
        this.mExtra.put(str, obj);
    }

    public final void setMLooper(Looper looper) {
        this.mLooper = looper;
    }

    public final void setMThreadStatus(int i) {
        this.mThreadStatus = i;
    }

    public final void setMTid(int i) {
        this.mTid = i;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
    public void start() {
        if (HandlerThreadOptUtils.isHandlerThreadOptEnable()) {
            try {
                MessageQueueNativeHook.LIZIZ(1);
                try {
                    Looper looperNewLooper = HandlerThreadOptUtils.newLooper();
                    Intrinsics.checkExpressionValueIsNotNull(looperNewLooper, "HandlerThreadOptUtils.newLooper()");
                    MessageQueueNativeHook.LIZIZ(0);
                    HandlerThreadOptUtils.setupLooper(looperNewLooper, this);
                    this.mLooper = looperNewLooper;
                    this.isHandlerThreadOptEnable = true;
                } catch (Throwable th) {
                    MessageQueueNativeHook.LIZIZ(0);
                    throw th;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.byt9.pt.ba.pro15.pth", "st", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.mThreadStatus = 0;
        super.start();
    }
}
