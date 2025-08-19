package com.lynx.tasm.service;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.core.LynxThreadPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes26.dex */
public abstract class LynxLazyInitializer {
    public final AtomicBoolean mIsInitializeStarted = new AtomicBoolean(false);
    public final AtomicBoolean mIsInitialized = new AtomicBoolean(false);
    public final CountDownLatch countDownLatch = new CountDownLatch(1);

    public abstract boolean doInitialize();

    public void initialize() {
        if (this.mIsInitializeStarted.getAndSet(true)) {
            return;
        }
        LynxThreadPool.getAsyncServiceExecutor().execute(new Runnable() { // from class: com.lynx.tasm.service.LynxLazyInitializer.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxLazyInitializer.this.mIsInitialized.set(LynxLazyInitializer.this.doInitialize());
                LynxLazyInitializer.this.countDownLatch.countDown();
            }
        });
    }

    public boolean ensureInitialized() {
        if (!this.mIsInitialized.get()) {
            initialize();
            try {
                if (!this.countDownLatch.await(3L, TimeUnit.SECONDS)) {
                    LLog.e("LynxLazyInitializer", "ensureInitialized timeout");
                }
            } catch (InterruptedException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ensureInitialized failed: ");
                sb.append(e);
                LLog.e("LynxLazyInitializer", StringBuilderCache.release(sb));
            }
        }
        return this.mIsInitialized.get();
    }
}
