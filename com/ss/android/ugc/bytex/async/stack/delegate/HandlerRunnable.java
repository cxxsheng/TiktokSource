package com.ss.android.ugc.bytex.async.stack.delegate;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.DelegateManager;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import com.ss.android.ugc.bytex.async.stack.transmitter.DelegateAction;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HandlerRunnable extends AsyncStackRunnable implements DelegateAction {
    public static final Companion Companion = new Companion();
    public static final ExecutorService cacheExecutor;
    public static final long mainThreadId;
    public final Object key;
    public final boolean needSave;
    public volatile int refCount;

    @JvmStatic
    public static final Runnable get(Object obj, Runnable runnable, boolean z) {
        return Companion.get(obj, runnable, z);
    }

    public final int getRefCount() {
        return this.refCount;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.AsyncStackRunnable, java.lang.Runnable
    public void run() {
        tryRemove(this.key, this.needSave);
        super.run();
    }

    static {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        Thread looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        Intrinsics.checkExpressionValueIsNotNull(looperThread, "Looper.getMainLooper().thread");
        mainThreadId = looperThread.getId();
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool, "Executors.newCachedThreadPool()");
        cacheExecutor = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
    }

    public final void setRefCount(int i) {
        this.refCount = i;
    }

    public static final class Companion {
        public final void submitRemoveTask(final Function0<Unit> function0) {
            long j = HandlerRunnable.mainThreadId;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            if (j == threadCurrentThread.getId()) {
                HandlerRunnable.cacheExecutor.execute(new Runnable() { // from class: com.ss.android.ugc.bytex.async.stack.delegate.HandlerRunnable$sam$java_lang_Runnable$0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                    }
                });
            } else {
                function0.invoke();
            }
        }

        @JvmStatic
        public final Runnable get(Object obj, Runnable runnable, boolean z) {
            AsyncContext asyncContextCaptureLegacy;
            AsyncContext asyncContextCapture = AsyncContextManager.capture();
            if (ConfigCenter.testMode()) {
                asyncContextCaptureLegacy = AsyncContextManager.captureLegacy();
            } else {
                asyncContextCaptureLegacy = null;
            }
            if ((asyncContextCapture == null && asyncContextCaptureLegacy == null) || obj == null || (runnable instanceof HandlerRunnable)) {
                return runnable;
            }
            return delegateIfNeed(obj, runnable, z, asyncContextCapture, asyncContextCaptureLegacy);
        }

        private final Runnable delegateIfNeed(Object obj, Runnable runnable, boolean z, AsyncContext asyncContext, AsyncContext asyncContext2) {
            Runnable delegate = DelegateManager.getDelegate(obj, runnable, true);
            if (delegate == null) {
                return new HandlerRunnable(obj, runnable, z, asyncContext, asyncContext2);
            }
            return delegate;
        }
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.DelegateAction
    public void tryRemove(Object obj, boolean z) {
        if (!z) {
            return;
        }
        Companion.submitRemoveTask(new ALambdaS552S0200000_27(this, obj, 37));
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.DelegateAction
    public void trySave(Object obj, boolean z) {
        if (!z) {
            return;
        }
        DelegateManager.saveDelegate(obj, getOrigin(), this);
    }

    public HandlerRunnable(Object obj, Runnable runnable, boolean z, AsyncContext asyncContext, AsyncContext asyncContext2) {
        super(runnable, asyncContext, asyncContext2);
        this.key = obj;
        this.needSave = z;
        trySave(this.key, this.needSave);
        this.refCount = 1;
    }
}
