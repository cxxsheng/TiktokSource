package com.ss.avframework.utils;

import O.O;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class SafeHandlerThread extends NativeHandlerThread {
    public CallbackRunnable _d_p;
    public long mAliveTimeMs;
    public IDispatchInterceptMainException mDispatch;
    public boolean mEnableSafeMode;
    public SafeHandler mHandler;
    public boolean mHasStart;
    public final Object mLockFence;
    public AtomicBoolean mLocked;
    public boolean mQuiting;
    public final Runnable mReleaseRunnable;
    public Runnable mReleaseRunnableOuter;
    public volatile boolean mReleased;

    public interface IDispatchInterceptMainException {
        boolean dispatchInterceptMainException(String str, Throwable th);
    }

    public boolean isLocked() {
        return this.mLocked.get();
    }

    public SafeHandlerThread lock() {
        return lock(null);
    }

    @Override // android.os.HandlerThread
    public boolean quit() {
        this.mQuiting = true;
        return super.quit();
    }

    @Override // android.os.HandlerThread
    public boolean quitSafely() {
        this.mQuiting = true;
        return super.quitSafely();
    }

    public synchronized Handler getHandler() {
        return getHandlerInner();
    }

    private SafeHandler getHandlerInner() {
        if (this.mHandler == null) {
            SafeHandler safeHandler = new SafeHandler(getLooper());
            QmiHandler.setName2(safeHandler, "SafeHandlerThread_getHandlerInner_mHandler");
            this.mHandler = safeHandler;
        }
        return this.mHandler;
    }

    @Override // com.ss.avframework.utils.NativeHandlerThread
    public void release() {
        if (this.mIsNative) {
            super.release();
            return;
        }
        AVLog.ioi("SafeHandlerThread", O.C("Release thread:", getName()));
        try {
            quitSafely();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ut.SafeHandlerThread", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            super.quit();
        }
    }

    @Override // com.ss.avframework.utils.NativeHandlerThread, com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
    public synchronized void start() {
        synchronized (this) {
            synchronized (this) {
                if (!this.mHasStart) {
                    this.mHasStart = true;
                    try {
                        super.start();
                    } finally {
                    }
                }
            }
        }
    }

    public static class SafeHandler extends TransmitHandler {
        public Handler.Callback mCallback;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_ss_avframework_utils_SafeHandlerThread$SafeHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public SafeHandler(Looper looper) {
            super(looper);
        }

        public void setHandlerCallback(Handler.Callback callback) {
            this.mCallback = callback;
        }

        public void com_ss_avframework_utils_SafeHandlerThread$SafeHandler_fork_by_async_handleMessage(Message message) {
            Handler.Callback callback = this.mCallback;
            if (callback != null) {
                callback.handleMessage(message);
            }
        }
    }

    public void setAliveTimeMs(long j) {
        this.mAliveTimeMs = j;
    }

    public void post(Message message) {
        getHandler().sendMessage(message);
    }

    public void removeCallbacks(Runnable runnable) {
        QmiHandler.removeCallbacks2(getHandler(), runnable);
    }

    public boolean postAtFrontOfQueue(Runnable runnable) {
        return AsyncStackHandler.postAtFrontOfQueue(getHandler(), runnable);
    }

    public void setHandlerCallback(Handler.Callback callback) {
        SafeHandler handlerInner = getHandlerInner();
        if (handlerInner != null) {
            handlerInner.setHandlerCallback(callback);
        }
    }

    public SafeHandlerThread(String str) {
        super(str);
        this.mLocked = new AtomicBoolean(false);
        this.mAliveTimeMs = 0L;
        this.mLockFence = new Object();
        this.mReleaseRunnable = new Runnable() { // from class: com.ss.avframework.utils.SafeHandlerThread.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!SafeHandlerThread.this.isLocked() && !SafeHandlerThread.this.mReleased) {
                    synchronized (SafeHandlerThread.this.mLockFence) {
                        if (!SafeHandlerThread.this.isLocked()) {
                            SafeHandlerThread.this.mReleased = true;
                            Runnable runnable = SafeHandlerThread.this.mReleaseRunnableOuter;
                            if (runnable != null) {
                                runnable.run();
                            }
                            SafeHandlerThread.this.release();
                        }
                    }
                }
            }
        };
    }

    public synchronized void enableSafeMode(IDispatchInterceptMainException iDispatchInterceptMainException) {
        if (this.mEnableSafeMode && this.mDispatch != null) {
            return;
        }
        this.mEnableSafeMode = true;
        this.mDispatch = iDispatchInterceptMainException;
        getHandler().post(new Runnable() { // from class: com.ss.avframework.utils.SafeHandlerThread.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                String str;
                while (!SafeHandlerThread.this.mQuiting) {
                    try {
                        Looper.loop();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.av.ut.SafeHandlerThread$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        boolean zDispatchInterceptMainException = SafeHandlerThread.this.mDispatch.dispatchInterceptMainException(SafeHandlerThread.this.getName(), th);
                        if (zDispatchInterceptMainException) {
                            str = "";
                        } else {
                            str = "Crash!! ";
                        }
                        new StringBuilder();
                        String strC = O.C(str, "ReportError: thread-", ThreadMethodProxy.currentThread().getName(), ", message-", th.getMessage());
                        AVLog.e("SafeHandlerThread", strC);
                        if (AVLog.isLogKibanaDeviceSet()) {
                            AVLog.logKibana(6, "SafeHandlerThread", strC, th);
                        }
                        if (!zDispatchInterceptMainException) {
                            try {
                                Thread.sleep(1000L);
                                throw th;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.av.ut.SafeHandlerThread$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                throw th;
                            }
                        }
                    }
                }
            }
        });
    }

    public SafeHandlerThread lock(Handler.Callback callback) {
        QmiHandler.removeCallbacks2(getHandlerInner(), this.mReleaseRunnable);
        if (!isLocked() && !this.mReleased) {
            synchronized (this.mLockFence) {
                if (!this.mReleased) {
                    QmiHandler.removeCallbacks2(getHandlerInner(), this.mReleaseRunnable);
                    this.mLocked.set(true);
                    setHandlerCallback(callback);
                    return this;
                }
                return null;
            }
        }
        return null;
    }

    public boolean post(Runnable runnable) {
        return getHandler().post(runnable);
    }

    @Override // com.ss.avframework.utils.NativeHandlerThread
    public void setThreadName(final String str) {
        if (!post(new Runnable() { // from class: com.ss.avframework.utils.SafeHandlerThread.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    SafeHandlerThread.super.setThreadName(str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.ut.SafeHandlerThread$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AVLog.logKibana(6, "SafeHandlerThread", O.C("Set name failed.current:", SafeHandlerThread.this.getName(), ",new:", str), null);
                }
            }
        })) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Set name failed.current:");
            sb.append(getName());
            sb.append(",new:");
            sb.append(str);
            AVLog.logKibana(6, "SafeHandlerThread", StringBuilderCache.release(sb), null);
        }
    }

    public void unlock(Runnable runnable) {
        QmiHandler.removeCallbacks2(getHandlerInner(), this.mReleaseRunnable);
        if (this.mAliveTimeMs > 0) {
            this.mReleaseRunnableOuter = runnable;
            getHandlerInner().postDelayed(this.mReleaseRunnable, this.mAliveTimeMs);
        }
        this.mLocked.set(false);
    }

    public boolean post(int i) {
        return getHandler().sendEmptyMessage(i);
    }

    public boolean post(int i, Object obj) {
        return getHandler().sendMessage(this.mHandler.obtainMessage(i, obj));
    }

    public boolean postDelayed(Runnable runnable, long j) {
        return getHandler().postDelayed(runnable, j);
    }

    public boolean post(int i, int i2, int i3, Object obj) {
        return getHandler().sendMessage(this.mHandler.obtainMessage(i, i2, i3, obj));
    }
}
