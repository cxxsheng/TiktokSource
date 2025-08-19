package com.ttnet.org.chromium.base;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ttnet.org.chromium.base.Callback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes49.dex */
public final class CallbackController {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public ArrayList<WeakReference<Cancelable>> mCancelables = new ArrayList<>();
    public final ReentrantLock mReentrantLock = new ReentrantLock(true);

    public interface Cancelable {
        void cancel();
    }

    private void checkNotCanceled() {
        if (this.mCancelables != null) {
        } else {
            throw new IllegalStateException("This CallbackController has already been destroyed.");
        }
    }

    public static class AutoCloseableLock implements AutoCloseable {
        public boolean mIsLocked;
        public final Lock mLock;

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.mIsLocked) {
                this.mIsLocked = false;
                this.mLock.unlock();
                return;
            }
            throw new IllegalStateException("mLock isn't locked.");
        }

        public static AutoCloseableLock lock(Lock lock) {
            lock.lock();
            return new AutoCloseableLock(lock, true);
        }

        public AutoCloseableLock(Lock lock, boolean z) {
            this.mLock = lock;
            this.mIsLocked = z;
        }
    }

    public class CancelableRunnable implements Cancelable, Runnable {
        public CallbackRunnable _d_p;
        public Runnable mRunnable;

        @Override // com.ttnet.org.chromium.base.CallbackController.Cancelable
        public void cancel() {
            this.mRunnable = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(CallbackController.this.mReentrantLock);
            try {
                Runnable runnable = this.mRunnable;
                if (runnable != null) {
                    runnable.run();
                }
                if (autoCloseableLockLock != null) {
                    autoCloseableLockLock.close();
                }
            } catch (Throwable th) {
                if (autoCloseableLockLock != null) {
                    try {
                        autoCloseableLockLock.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }

        public CancelableRunnable(Runnable runnable) {
            this.mRunnable = runnable;
        }
    }

    public void destroy() {
        AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(this.mReentrantLock);
        try {
            checkNotCanceled();
            Iterator it = CollectionUtil.strengthen(this.mCancelables).iterator();
            while (it.hasNext()) {
                ((Cancelable) it.next()).cancel();
            }
            this.mCancelables = null;
            if (autoCloseableLockLock != null) {
                autoCloseableLockLock.close();
            }
        } catch (Throwable th) {
            if (autoCloseableLockLock != null) {
                try {
                    autoCloseableLockLock.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public class CancelableCallback<T> implements Cancelable, Callback<T> {
        public Callback<T> mCallback;

        @Override // com.ttnet.org.chromium.base.Callback
        public final /* synthetic */ Runnable bind(Object obj) {
            return Callback.CC.$default$bind(this, obj);
        }

        @Override // com.ttnet.org.chromium.base.CallbackController.Cancelable
        public void cancel() {
            this.mCallback = null;
        }

        @Override // com.ttnet.org.chromium.base.Callback
        public void onResult(T t2) {
            AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(CallbackController.this.mReentrantLock);
            try {
                Callback<T> callback = this.mCallback;
                if (callback != null) {
                    callback.onResult(t2);
                }
                if (autoCloseableLockLock != null) {
                    autoCloseableLockLock.close();
                }
            } catch (Throwable th) {
                if (autoCloseableLockLock != null) {
                    try {
                        autoCloseableLockLock.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        }

        public CancelableCallback(Callback<T> callback) {
            this.mCallback = callback;
        }
    }

    public Runnable makeCancelable(Runnable runnable) {
        AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(this.mReentrantLock);
        try {
            checkNotCanceled();
            CancelableRunnable cancelableRunnable = new CancelableRunnable(runnable);
            this.mCancelables.add(new WeakReference<>(cancelableRunnable));
            if (autoCloseableLockLock != null) {
                autoCloseableLockLock.close();
            }
            return cancelableRunnable;
        } catch (Throwable th) {
            if (autoCloseableLockLock != null) {
                try {
                    autoCloseableLockLock.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public <T> Callback<T> makeCancelable(Callback<T> callback) {
        AutoCloseableLock autoCloseableLockLock = AutoCloseableLock.lock(this.mReentrantLock);
        try {
            checkNotCanceled();
            CancelableCallback cancelableCallback = new CancelableCallback(callback);
            this.mCancelables.add(new WeakReference<>(cancelableCallback));
            if (autoCloseableLockLock != null) {
                autoCloseableLockLock.close();
            }
            return cancelableCallback;
        } catch (Throwable th) {
            if (autoCloseableLockLock != null) {
                try {
                    autoCloseableLockLock.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }
}
