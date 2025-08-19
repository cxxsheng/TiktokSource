package com.lynx.tasm.service.async;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.service.async.IPreLayoutContainer;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* loaded from: classes48.dex */
public class LynxAsyncManager<T extends IPreLayoutContainer> {
    public static final Object sLoadListLock = new Object();
    public volatile boolean isDestroyed;
    public Executor mContainerCreateExecutor;
    public int mCurrentSlidingWindowSize;
    public final boolean mEnableUseCreateExecutor;
    public final boolean mEnableUseLoadExecutor;
    public final LruCache<String, Future<T>> mFutureTaskCache;
    public ExecutorService mLoadExecutor;
    public final LinkedList<Runnable> mPendingLoadTask;
    public final LruCache<String, T> mPreLayoutCache;
    public final int mSlidingWindowMaxSize;

    /* loaded from: classes37.dex */
    public enum AsyncCallbackCode {
        ASYNC_MANAGER_LOAD_FAIL,
        ASYNC_MANAGER_TIMEOUT
    }

    public interface ILynxAsyncLayoutCallback<T> {
        void onLayoutFinish(String str, T t2);

        void onPreLayoutError(AsyncCallbackCode asyncCallbackCode, LynxError lynxError);
    }

    public static abstract class LynxAsyncLoadRunnable<T extends IPreLayoutContainer> implements Runnable {
        public CallbackRunnable _d_p;
        public T mContainer;

        public boolean enablePreLayoutFutureCache() {
            return false;
        }

        public boolean enablePreLayoutViewCache() {
            return true;
        }

        public boolean enableUIFlush() {
            return false;
        }

        public long getWaitLayoutFinishedTimeout() {
            return 0L;
        }

        public abstract void load(T t2);

        public T getContainer() {
            return this.mContainer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TraceEvent.beginSection("LynxAsyncLoadRunnable.run");
            load(this.mContainer);
            TraceEvent.endSection("LynxAsyncLoadRunnable.run");
        }

        public LynxView getLynxView() {
            T t2 = this.mContainer;
            if (t2 != null && t2.getLynxView() != null) {
                return this.mContainer.getLynxView();
            }
            LLog.e("LynxAsyncLoadRunnable", "mContainer/getLynxView return null, you must call buildLynxView before get it.");
            return null;
        }

        public void managerDestroyOnPreLayout() {
            T t2 = this.mContainer;
            if (t2 != null && t2.getLynxView() != null) {
                this.mContainer.getLynxView().destroy();
            }
        }

        public void setContainerView(T t2) {
            this.mContainer = t2;
        }
    }

    public void clearFutureTaskCache() {
        this.mFutureTaskCache.evictAll();
    }

    public void clearLayoutCache() {
        this.mPreLayoutCache.evictAll();
    }

    public void destroy() {
        this.isDestroyed = true;
        clearAll();
    }

    public static final class Builder<T extends IPreLayoutContainer> {
        public int lruSize = 10;
        public boolean enableUseCreateExecutor = true;
        public boolean enableUseLoadExecutor = true;
        public int slidingWindowsSize = 5;

        public LynxAsyncManager<T> build() {
            LLog.d("LynxAsyncManager", toString());
            return new LynxAsyncManager<>(this);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Builder{lruSize=");
            sb.append(this.lruSize);
            sb.append(", enableUseCreateExecutor=");
            sb.append(this.enableUseCreateExecutor);
            sb.append(", enableUseLoadExecutor=");
            sb.append(this.enableUseLoadExecutor);
            sb.append(", slidingWindowsSize=");
            sb.append(this.slidingWindowsSize);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public Builder setEnableUseCreateExecutor(boolean z) {
            this.enableUseCreateExecutor = z;
            return this;
        }

        public Builder setEnableUseLoadExecutor(boolean z) {
            this.enableUseLoadExecutor = z;
            return this;
        }

        public Builder setLruSize(int i) {
            this.lruSize = i;
            return this;
        }

        public Builder setSlidingWindowsSize(int i) {
            this.slidingWindowsSize = i;
            return this;
        }
    }

    private synchronized boolean decreaseSlidingWindowSize() {
        int i = this.mCurrentSlidingWindowSize;
        if (i > 0) {
            this.mCurrentSlidingWindowSize = i - 1;
            return true;
        }
        return false;
    }

    public void clearAll() {
        synchronized (sLoadListLock) {
            this.mPendingLoadTask.clear();
        }
        clearLayoutCache();
        clearFutureTaskCache();
    }

    public ExecutorService getLoadExecutor() {
        if (this.mLoadExecutor == null) {
            this.mLoadExecutor = LynxAsyncService.getInstance().getGlobalDefaultExecutor();
        }
        return this.mLoadExecutor;
    }

    public synchronized void increaseSlidingWindowSize() {
        Runnable runnablePoll;
        if (this.mCurrentSlidingWindowSize < this.mSlidingWindowMaxSize) {
            synchronized (sLoadListLock) {
                runnablePoll = this.mPendingLoadTask.poll();
            }
            if (runnablePoll != null) {
                UIThreadUtils.runOnUiThread(runnablePoll);
            } else {
                this.mCurrentSlidingWindowSize++;
            }
        }
    }

    public T getContainerFromFuture(String str) {
        return (T) getContainerFromFuture(str, -1L);
    }

    public void setContainerCreateExecutor(Executor executor) {
        if (this.mContainerCreateExecutor == null) {
            this.mContainerCreateExecutor = executor;
        } else {
            LLog.e("LynxAsyncManager", "mContainerCreateExecutor has been set.");
        }
    }

    public void setLoadExecutor(ExecutorService executorService) {
        if (this.mLoadExecutor == null) {
            this.mLoadExecutor = executorService;
        } else {
            LLog.e("LynxAsyncManager", "mLoadExecutor has been set.");
        }
    }

    public T processRenderFromLayoutCache(String str) {
        T t2 = (T) removeLynxViewFromLayoutCache(str);
        if (t2 != null && t2.getLynxView() != null) {
            t2.getLynxView().processRender();
            return t2;
        }
        return null;
    }

    public LynxAsyncManager(Builder builder) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Create LynxAsyncManager, address:");
        sb.append(this);
        LLog.i("LynxAsyncManager", StringBuilderCache.release(sb));
        int i = builder.slidingWindowsSize;
        this.mSlidingWindowMaxSize = i;
        this.mEnableUseCreateExecutor = builder.enableUseCreateExecutor;
        this.mEnableUseLoadExecutor = builder.enableUseLoadExecutor;
        this.mPreLayoutCache = new LruCache<>(builder.lruSize);
        this.mFutureTaskCache = new LruCache<>(builder.lruSize);
        this.mPendingLoadTask = new LinkedList<>();
        this.mCurrentSlidingWindowSize = i;
    }

    public T removeLynxViewFromLayoutCache(String str) {
        T tRemove = this.mPreLayoutCache.remove(str);
        if (tRemove != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tRemove);
            sb.append(", hit the PreLayoutCache identify:");
            sb.append(str);
            LLog.i("LynxAsyncManager", StringBuilderCache.release(sb));
        }
        return tRemove;
    }

    public T getContainerFromFuture(String str, long j) {
        Future<T> futureRemove = this.mFutureTaskCache.remove(str);
        if (futureRemove != null) {
            try {
                if (j < 0) {
                    return futureRemove.get();
                }
                return futureRemove.get(j, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getContainerFromFuture is failed, ");
                sb.append(e.toString());
                LLog.e("LynxAsyncManager", StringBuilderCache.release(sb));
                return null;
            }
        }
        return null;
    }

    public void preLayout(final String str, final T t2, final LynxAsyncLoadRunnable<T> lynxAsyncLoadRunnable, final ILynxAsyncLayoutCallback<T> iLynxAsyncLayoutCallback) {
        if (this.isDestroyed) {
            lynxAsyncLoadRunnable.managerDestroyOnPreLayout();
            LLog.e("LynxAsyncManager", "LynxAsyncManager is destroyed, return on pre-layout task begin.");
            return;
        }
        final boolean zEnablePreLayoutViewCache = lynxAsyncLoadRunnable.enablePreLayoutViewCache();
        final boolean zEnablePreLayoutFutureCache = lynxAsyncLoadRunnable.enablePreLayoutFutureCache();
        boolean zEnableUIFlush = lynxAsyncLoadRunnable.enableUIFlush();
        final long waitLayoutFinishedTimeout = lynxAsyncLoadRunnable.getWaitLayoutFinishedTimeout();
        if (t2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ContainView is null, in LynxAsyncManager:");
            sb.append(this);
            LLog.e("LynxAsyncManager", StringBuilderCache.release(sb));
            return;
        }
        final LynxView lynxView = t2.getLynxView();
        if (lynxView == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ContainerView getLynxView is null, in LynxAsyncManager:");
            sb2.append(this);
            LLog.e("LynxAsyncManager", StringBuilderCache.release(sb2));
            return;
        }
        lynxAsyncLoadRunnable.setContainerView(t2);
        lynxView.setEnableUIFlush(zEnableUIFlush);
        if (lynxView.getThreadStrategyForRendering() == ThreadStrategyForRendering.ALL_ON_UI) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("lynxView preLayout ThreadStrategy can't be ThreadStrategyForRendering.ALL_ON_UI. identify:");
            sb3.append(str);
            LLog.e("LynxAsyncManager", StringBuilderCache.release(sb3));
            return;
        }
        lynxView.addLynxViewClient(new LynxViewClient() { // from class: com.lynx.tasm.service.async.LynxAsyncManager.1
            @Override // com.lynx.tasm.LynxViewClient
            public void onTASMFinishedByNative() {
                if (LynxAsyncManager.this.isDestroyed) {
                    lynxAsyncLoadRunnable.managerDestroyOnPreLayout();
                    return;
                }
                if (zEnablePreLayoutViewCache) {
                    LynxAsyncManager.this.mPreLayoutCache.put(str, t2);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onLayoutFinished callback for ");
                sb4.append(str);
                LLog.d("LynxAsyncManager", StringBuilderCache.release(sb4));
                lynxView.removeLynxViewClient(this);
                LynxAsyncManager.this.increaseSlidingWindowSize();
                if (iLynxAsyncLayoutCallback != null) {
                    TraceEvent.beginSection("LynxAsyncLayoutCallback.onLayoutFinished");
                    iLynxAsyncLayoutCallback.onLayoutFinish(str, t2);
                    TraceEvent.endSection("LynxAsyncLayoutCallback.onLayoutFinished");
                }
            }

            @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
            public void onReceivedError(LynxError lynxError) {
                if (LynxAsyncManager.this.isDestroyed) {
                    lynxAsyncLoadRunnable.managerDestroyOnPreLayout();
                    return;
                }
                if (lynxError.getErrorCode() == 102) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onPreLayoutError callback for ");
                    sb4.append(str);
                    LLog.e("LynxAsyncManager", StringBuilderCache.release(sb4));
                    lynxView.removeLynxViewClient(this);
                    LynxAsyncManager.this.increaseSlidingWindowSize();
                    ILynxAsyncLayoutCallback iLynxAsyncLayoutCallback2 = iLynxAsyncLayoutCallback;
                    if (iLynxAsyncLayoutCallback2 != null) {
                        iLynxAsyncLayoutCallback2.onPreLayoutError(AsyncCallbackCode.ASYNC_MANAGER_LOAD_FAIL, lynxError);
                    }
                }
            }
        });
        Runnable runnable = new Runnable() { // from class: X.1Gud
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$preLayout$1(zEnablePreLayoutFutureCache, str, t2, lynxAsyncLoadRunnable, iLynxAsyncLayoutCallback, waitLayoutFinishedTimeout, lynxView);
            }
        };
        if (decreaseSlidingWindowSize()) {
            runnable.run();
            return;
        }
        synchronized (sLoadListLock) {
            this.mPendingLoadTask.add(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preLayout$0(IPreLayoutContainerCreator iPreLayoutContainerCreator, Context context, HashMap map, String str, LynxAsyncLoadRunnable lynxAsyncLoadRunnable, ILynxAsyncLayoutCallback iLynxAsyncLayoutCallback) {
        TraceEvent.beginSection("LynxAsyncManager.createContainer");
        IPreLayoutContainer iPreLayoutContainerCreateContainer = iPreLayoutContainerCreator.createContainer(context, map);
        TraceEvent.endSection("LynxAsyncManager.createContainer");
        preLayout(str, iPreLayoutContainerCreateContainer, lynxAsyncLoadRunnable, iLynxAsyncLayoutCallback);
    }

    private FutureTask<T> getPreLayoutFutureTask(final String str, final T t2, final LynxAsyncLoadRunnable<T> lynxAsyncLoadRunnable, final ILynxAsyncLayoutCallback<T> iLynxAsyncLayoutCallback, final long j, final LynxView lynxView) {
        return new FutureTask<>(new Callable() { // from class: X.1Guf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$getPreLayoutFutureTask$2(lynxAsyncLoadRunnable, lynxView, j, str, iLynxAsyncLayoutCallback, t2);
            }
        });
    }

    public void preLayout(final String str, final Context context, final IPreLayoutContainerCreator<T> iPreLayoutContainerCreator, final LynxAsyncLoadRunnable<T> lynxAsyncLoadRunnable, final ILynxAsyncLayoutCallback<T> iLynxAsyncLayoutCallback, final HashMap<String, Object> map) {
        Executor executor;
        if (this.isDestroyed) {
            LLog.i("LynxAsyncManager", "LynxAsyncManager is destroyed, cancel all task here.");
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.1Gue
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$preLayout$0(iPreLayoutContainerCreator, context, map, str, lynxAsyncLoadRunnable, iLynxAsyncLayoutCallback);
            }
        };
        if (this.mEnableUseCreateExecutor && (executor = this.mContainerCreateExecutor) != null) {
            executor.execute(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ IPreLayoutContainer lambda$getPreLayoutFutureTask$2(LynxAsyncLoadRunnable lynxAsyncLoadRunnable, LynxView lynxView, long j, String str, ILynxAsyncLayoutCallback iLynxAsyncLayoutCallback, IPreLayoutContainer iPreLayoutContainer) throws InterruptedException {
        final Semaphore semaphore = new Semaphore(0);
        lynxAsyncLoadRunnable.run();
        lynxView.runOnTasmThread(new Runnable() { // from class: com.lynx.tasm.service.async.LynxAsyncManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                semaphore.release();
            }
        });
        try {
        } catch (InterruptedException e) {
            LLog.e("LynxAsyncManager", e.toString());
        }
        if (j == 0) {
            semaphore.acquire();
            return iPreLayoutContainer;
        }
        if (!semaphore.tryAcquire(j, TimeUnit.MILLISECONDS)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Timeout on waiting tasm layout finished. ");
            sb.append(str);
            LLog.e("LynxAsyncManager", StringBuilderCache.release(sb));
            if (iLynxAsyncLayoutCallback != null) {
                iLynxAsyncLayoutCallback.onPreLayoutError(AsyncCallbackCode.ASYNC_MANAGER_TIMEOUT, null);
            }
            return null;
        }
        return iPreLayoutContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preLayout$1(boolean z, String str, IPreLayoutContainer iPreLayoutContainer, LynxAsyncLoadRunnable lynxAsyncLoadRunnable, ILynxAsyncLayoutCallback iLynxAsyncLayoutCallback, long j, LynxView lynxView) {
        if (this.mEnableUseLoadExecutor && this.mLoadExecutor != null) {
            if (z) {
                FutureTask<T> preLayoutFutureTask = getPreLayoutFutureTask(str, iPreLayoutContainer, lynxAsyncLoadRunnable, iLynxAsyncLayoutCallback, j, lynxView);
                this.mFutureTaskCache.put(str, preLayoutFutureTask);
                getLoadExecutor().submit(preLayoutFutureTask);
                return;
            }
            getLoadExecutor().execute(lynxAsyncLoadRunnable);
            return;
        }
        UIThreadUtils.runOnUiThreadImmediately(lynxAsyncLoadRunnable);
    }
}
