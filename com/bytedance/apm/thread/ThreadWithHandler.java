package com.bytedance.apm.thread;

import X.C1287050jUK;
import X.HandlerThreadC1286720jTn;
import X.InterfaceC1269610j2C;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes21.dex */
public class ThreadWithHandler {
    public static final InterfaceC1269610j2C<C1287050jUK, Runnable> compareEntityRunnable = new InterfaceC1269610j2C<C1287050jUK, Runnable>() { // from class: X.0jU7
        @Override // X.InterfaceC1269610j2C
        public final boolean equals(C1287050jUK c1287050jUK, Runnable runnable) {
            Message message;
            Message message2;
            C1287050jUK c1287050jUK2 = c1287050jUK;
            if (runnable == null) {
                if (c1287050jUK2 == null || (message2 = c1287050jUK2.LIZ) == null || message2.getCallback() == null) {
                    return true;
                }
                return false;
            }
            if (c1287050jUK2 != null && (message = c1287050jUK2.LIZ) != null && runnable.equals(message.getCallback())) {
                return true;
            }
            return false;
        }
    };
    public static final InterfaceC1269610j2C<Message, Runnable> compareMessageRunnable = new InterfaceC1269610j2C<Message, Runnable>() { // from class: X.0jU9
        @Override // X.InterfaceC1269610j2C
        public final boolean equals(Message message, Runnable runnable) {
            Message message2 = message;
            if (runnable == null) {
                if (message2 == null || message2.getCallback() == null) {
                    return true;
                }
                return false;
            }
            if (message2 != null && runnable.equals(message2.getCallback())) {
                return true;
            }
            return false;
        }
    };
    public volatile Handler mRealHandler;
    public final HandlerThread mThread;
    public boolean mWaitReady;
    public final Queue<C1287050jUK> mCacheQueue = new ConcurrentLinkedQueue();
    public final Queue<Message> mFrontCacheQueue = new ConcurrentLinkedQueue();
    public long mNextTickTime = 0;
    public final Object lock = new Object();

    public boolean isReady() {
        if (this.mRealHandler != null) {
            return true;
        }
        return false;
    }

    public void quit() {
        this.mThread.quit();
    }

    public void start() {
        ThreadMethodProxy.start(this.mThread);
    }

    public Looper getLooper() {
        HandlerThread handlerThread = this.mThread;
        if (handlerThread != null) {
            return handlerThread.getLooper();
        }
        return null;
    }

    public void removeCallbacksAndMessages() {
        if (this.mRealHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(this.mRealHandler, null);
            return;
        }
        if (this.mCacheQueue.isEmpty() && this.mFrontCacheQueue.isEmpty()) {
            return;
        }
        synchronized (this.lock) {
            try {
                this.mCacheQueue.clear();
                this.mFrontCacheQueue.clear();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.thr2.ThreadWithHandler", "removeCallbacksAndMessages", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public Message getPostMessage(Runnable runnable) {
        return Message.obtain(this.mRealHandler, runnable);
    }

    public final boolean sendEmptyMessage(int i) {
        return sendEmptyMessageDelayed(i, 0L);
    }

    public final boolean sendMessage(Message message) {
        return sendMessageDelayed(message, 0L);
    }

    public final boolean post(Runnable runnable) {
        return sendMessageDelayed(getPostMessage(runnable), 0L);
    }

    public final boolean postAtFrontOfQueue(Runnable runnable) {
        return sendMessageAtFrontOfQueue(getPostMessage(runnable));
    }

    public final boolean postSequence(Runnable runnable) {
        return postSequence(runnable, SystemClock.uptimeMillis());
    }

    public final boolean sendMessageAtFrontOfQueue(Message message) {
        if (this.mRealHandler == null) {
            synchronized (this.lock) {
                if (this.mRealHandler == null) {
                    this.mFrontCacheQueue.add(message);
                    return true;
                }
            }
        }
        return AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRealHandler, message);
    }

    public final void removeCallbacks(Runnable runnable) {
        if (!this.mCacheQueue.isEmpty() || !this.mFrontCacheQueue.isEmpty()) {
            ListUtils.removeAll(this.mCacheQueue, runnable, compareEntityRunnable);
            ListUtils.removeAll(this.mFrontCacheQueue, runnable, compareMessageRunnable);
        }
        if (this.mRealHandler != null) {
            QmiHandler.removeCallbacks2(this.mRealHandler, runnable);
        }
    }

    public ThreadWithHandler(String str) {
        this.mThread = new HandlerThreadC1286720jTn(this, str);
    }

    private Message getPostMessage(Runnable runnable, Object obj) {
        Message messageObtain = Message.obtain(this.mRealHandler, runnable);
        messageObtain.obj = obj;
        return messageObtain;
    }

    public final boolean sendEmptyMessageAtTime(int i, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        return sendMessageAtTime(messageObtain, j);
    }

    public final boolean sendEmptyMessageDelayed(int i, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        return sendMessageDelayed(messageObtain, j);
    }

    public final boolean postAtTime(Runnable runnable, long j) {
        return sendMessageAtTime(getPostMessage(runnable), j);
    }

    public final boolean postDelayed(Runnable runnable, long j) {
        return sendMessageDelayed(getPostMessage(runnable), j);
    }

    public final boolean postSequence(Runnable runnable, long j) {
        if (this.mNextTickTime < j) {
            this.mNextTickTime = j + 1000;
        }
        return postAtTime(runnable, this.mNextTickTime);
    }

    public final boolean sendMessageDelayed(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        return sendMessageAtTime(message, SystemClock.uptimeMillis() + j);
    }

    public ThreadWithHandler(String str, int i) {
        this.mThread = new HandlerThreadC1286720jTn(this, str, i);
    }

    public final boolean sendMessageAtTime(Message message, long j) {
        if (this.mRealHandler == null) {
            synchronized (this.lock) {
                if (this.mRealHandler == null) {
                    this.mCacheQueue.add(new C1287050jUK(message, j));
                    return true;
                }
            }
        }
        return this.mRealHandler.sendMessageAtTime(message, j);
    }

    public final boolean postAtTime(Runnable runnable, Object obj, long j) {
        return sendMessageAtTime(getPostMessage(runnable, obj), j);
    }

    public final boolean postDelayed(Runnable runnable, Object obj, long j) {
        return sendMessageDelayed(getPostMessage(runnable, obj), j);
    }

    public ThreadWithHandler(String str, int i, boolean z) {
        this.mThread = new HandlerThreadC1286720jTn(this, str, i);
        this.mWaitReady = z;
    }
}
