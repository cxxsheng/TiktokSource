package com.bytedance.unisus.uniservice.task;

import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class UnisusPool {
    public static final int CPU_COUNT;
    public static final UnisusPool INSTANCE = new UnisusPool();
    public static final int NORMAL_CORE_POOL_SIZE;
    public static final int NORMAL_MAXIMUM_POOL_SIZE;
    public static final Lazy sCacheExecutor$delegate;
    public static final Lazy sLogicHandler$delegate;
    public static final Lazy sNormalExecutor$delegate;
    public static final RejectedExecutionHandler sRejectHandler;
    public static final Lazy sThreadPool$delegate;

    private final Handler getSLogicHandler() {
        return (Handler) sLogicHandler$delegate.getValue();
    }

    private final ThreadPoolExecutor getSNormalExecutor() {
        return (ThreadPoolExecutor) sNormalExecutor$delegate.getValue();
    }

    private final UnisusPoolService getSThreadPool() {
        return (UnisusPoolService) sThreadPool$delegate.getValue();
    }

    public final ExecutorService getSCacheExecutor() {
        return (ExecutorService) sCacheExecutor$delegate.getValue();
    }

    static {
        int iMax = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        CPU_COUNT = iMax;
        int iMax2 = Math.max(2, Math.min(iMax - 1, 6)) * 2;
        NORMAL_CORE_POOL_SIZE = iMax2;
        NORMAL_MAXIMUM_POOL_SIZE = (iMax2 * 2) + 1;
        sRejectHandler = new RejectedExecutionHandler() { // from class: com.bytedance.unisus.uniservice.task.UnisusPool$sRejectHandler$1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                UnisusPool.INSTANCE.getSCacheExecutor().execute(runnable);
            }
        };
        sCacheExecutor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(109));
        sNormalExecutor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(111));
        sLogicHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(110));
        sThreadPool$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(112));
    }

    @JvmStatic
    public static final void execute(Function0<Unit> function0) {
        UnisusPool unisusPool = INSTANCE;
        if (unisusPool.getSThreadPool() != null) {
            UnisusPoolService sThreadPool = unisusPool.getSThreadPool();
            if (sThreadPool != null) {
                sThreadPool.execute(function0);
                return;
            }
            return;
        }
        unisusPool.getSNormalExecutor().execute(new UnisusPool$sam$java_lang_Runnable$0(function0));
    }

    @JvmStatic
    public static final void execute(Runnable runnable) {
        UnisusPool unisusPool = INSTANCE;
        if (unisusPool.getSThreadPool() != null) {
            UnisusPoolService sThreadPool = unisusPool.getSThreadPool();
            if (sThreadPool != null) {
                sThreadPool.execute(runnable);
                return;
            }
            return;
        }
        unisusPool.getSNormalExecutor().execute(runnable);
    }

    @JvmStatic
    public static final void postLogic(Function0<Unit> function0) {
        UnisusPool unisusPool = INSTANCE;
        if (unisusPool.getSThreadPool() != null) {
            UnisusPoolService sThreadPool = unisusPool.getSThreadPool();
            if (sThreadPool != null) {
                sThreadPool.postLogic(function0);
                return;
            }
            return;
        }
        unisusPool.getSLogicHandler().post(new UnisusPool$sam$java_lang_Runnable$0(function0));
    }

    @JvmStatic
    public static final void postLogic(Runnable runnable) {
        UnisusPool unisusPool = INSTANCE;
        if (unisusPool.getSThreadPool() != null) {
            UnisusPoolService sThreadPool = unisusPool.getSThreadPool();
            if (sThreadPool != null) {
                sThreadPool.postLogic(runnable);
                return;
            }
            return;
        }
        unisusPool.getSLogicHandler().post(runnable);
    }

    @JvmStatic
    public static final void postLogic(Function0<Unit> function0, long j) {
        UnisusPool unisusPool = INSTANCE;
        if (unisusPool.getSThreadPool() != null) {
            UnisusPoolService sThreadPool = unisusPool.getSThreadPool();
            if (sThreadPool != null) {
                sThreadPool.postLogic(function0, j);
                return;
            }
            return;
        }
        unisusPool.getSLogicHandler().postDelayed(new UnisusPool$sam$java_lang_Runnable$0(function0), j);
    }

    @JvmStatic
    public static final void postLogic(Runnable runnable, long j) {
        UnisusPool unisusPool = INSTANCE;
        if (unisusPool.getSThreadPool() != null) {
            UnisusPoolService sThreadPool = unisusPool.getSThreadPool();
            if (sThreadPool != null) {
                sThreadPool.postLogic(runnable, j);
                return;
            }
            return;
        }
        unisusPool.getSLogicHandler().postDelayed(runnable, j);
    }
}
