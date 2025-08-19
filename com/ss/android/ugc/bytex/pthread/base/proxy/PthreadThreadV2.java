package com.ss.android.ugc.bytex.pthread.base.proxy;

import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ExtraProvider;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadProxyWrapper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public class PthreadThreadV2 extends ThreadProxyWrapper implements ExtraProvider {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public ConcurrentHashMap<String, Object> mExtra;
    public final Lazy mThreadProxy$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PthreadThreadV2.class), "mThreadProxy", "getMThreadProxy()Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/IThreadProxy;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public PthreadThreadV2() {
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 237));
    }

    public PthreadThreadV2(Runnable runnable) {
        super(runnable);
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 237));
    }

    public PthreadThreadV2(Runnable runnable, String str) {
        super(runnable, str);
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 237));
    }

    public PthreadThreadV2(String str) {
        super(str);
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 237));
    }

    public PthreadThreadV2(ThreadGroup threadGroup, Runnable runnable) {
        super(threadGroup, runnable);
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 237));
    }

    public PthreadThreadV2(ThreadGroup threadGroup, Runnable runnable, String str) {
        super(threadGroup, runnable, str);
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 237));
    }

    public PthreadThreadV2(ThreadGroup threadGroup, Runnable runnable, String str, long j) {
        super(threadGroup, runnable, str, j);
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 237));
    }

    public PthreadThreadV2(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
        this.mExtra = new ConcurrentHashMap<>();
        this.mThreadProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 237));
    }

    private final IThreadProxy getMThreadProxy() {
        Lazy lazy = this.mThreadProxy$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (IThreadProxy) lazy.getValue();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.ExtraProvider
    public Object getExtra(String str) {
        return this.mExtra.get(str);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider
    public IThreadProxy getProxy() {
        if (isEnable()) {
            return getMThreadProxy();
        }
        return null;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.ExtraProvider
    public Object removeExtra(String str) {
        return this.mExtra.remove(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        IThreadMonitor threadMonitor;
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        if (superThreadPool.isEnable(1)) {
            threadMonitor = null;
        } else {
            threadMonitor = superThreadPool.getThreadMonitor();
            if (threadMonitor != null) {
                threadMonitor.onThreadRunning(this);
            }
        }
        try {
            super.run();
        } finally {
            if (threadMonitor != null) {
                threadMonitor.onThreadExit(this);
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.ExtraProvider
    public void setExtra(String str, Object obj) {
        this.mExtra.put(str, obj);
    }
}
