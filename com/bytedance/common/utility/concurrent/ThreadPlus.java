package com.bytedance.common.utility.concurrent;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class ThreadPlus implements Runnable {
    public CallbackRunnable _d_p;
    public final boolean mBackground;
    public Runnable runnable;
    public static ExecutorService mCachedExecutor = TTExecutors.getNormalExecutor();
    public static ExecutorService mFixedExecutor = TTExecutors.getNormalExecutor();
    public static final AtomicInteger S_COUNT = new AtomicInteger();
    public static final AtomicBoolean mCachedExecutor_config_Lazy_lock = new AtomicBoolean(false);
    public static final AtomicBoolean mFixedExecutor_config_Lazy_lock = new AtomicBoolean(false);

    public static void set_com_bytedance_common_utility_concurrent_ThreadPlus_mCachedExecutor_Lazy(ExecutorService executorService) {
        mCachedExecutor = executorService;
        mCachedExecutor_config_Lazy_lock.set(true);
    }

    public static void set_com_bytedance_common_utility_concurrent_ThreadPlus_mFixedExecutor_Lazy(ExecutorService executorService) {
        mFixedExecutor = executorService;
        mFixedExecutor_config_Lazy_lock.set(true);
    }

    public static void shutdown() {
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.runnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    public ThreadPlus() {
        this(false);
    }

    public static ExecutorService get_com_bytedance_common_utility_concurrent_ThreadPlus_mCachedExecutor_Lazy() {
        AtomicBoolean atomicBoolean = mCachedExecutor_config_Lazy_lock;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                    Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
                    mCachedExecutor = iOExecutor;
                }
            }
        }
        return mCachedExecutor;
    }

    public static ExecutorService get_com_bytedance_common_utility_concurrent_ThreadPlus_mFixedExecutor_Lazy() {
        AtomicBoolean atomicBoolean = mFixedExecutor_config_Lazy_lock;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                    Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
                    mFixedExecutor = iOExecutor;
                }
            }
        }
        return mFixedExecutor;
    }

    public void start() {
        Runnable runnable;
        if (Logger.debug()) {
            runnable = new Runnable() { // from class: com.bytedance.common.utility.concurrent.ThreadPlus.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ThreadPlus.this.run();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.com.uti1.concurrent.ThreadPlus$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
        } else {
            runnable = this;
        }
        if (this.mBackground) {
            get_com_bytedance_common_utility_concurrent_ThreadPlus_mFixedExecutor_Lazy().submit(runnable);
        } else {
            get_com_bytedance_common_utility_concurrent_ThreadPlus_mCachedExecutor_Lazy().submit(runnable);
        }
    }

    public ThreadPlus(String str) {
        this(false);
    }

    public static void setExecutorService(ExecutorService executorService) {
        set_com_bytedance_common_utility_concurrent_ThreadPlus_mCachedExecutor_Lazy(executorService);
        set_com_bytedance_common_utility_concurrent_ThreadPlus_mFixedExecutor_Lazy(executorService);
    }

    public static void submitRunnable(Runnable runnable) {
        if (runnable != null) {
            get_com_bytedance_common_utility_concurrent_ThreadPlus_mCachedExecutor_Lazy().submit(runnable);
        }
    }

    public ThreadPlus(boolean z) {
        this.mBackground = z;
    }

    public ThreadPlus(Runnable runnable, String str, boolean z) {
        this.runnable = runnable;
        this.mBackground = z;
    }
}
