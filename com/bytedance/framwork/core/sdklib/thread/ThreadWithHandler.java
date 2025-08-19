package com.bytedance.framwork.core.sdklib.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.util.ListUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes48.dex */
public class ThreadWithHandler {
    public static final ListUtils.ComparableDiffType<MessageEntity, Runnable> compareEntityRunnable = new ListUtils.ComparableDiffType<MessageEntity, Runnable>() { // from class: com.bytedance.framwork.core.sdklib.thread.ThreadWithHandler.1
        @Override // com.bytedance.framwork.core.sdklib.util.ListUtils.ComparableDiffType
        public boolean equals(MessageEntity messageEntity, Runnable runnable) {
            Message message;
            Message message2;
            if (runnable == null) {
                if (messageEntity == null || (message2 = messageEntity.msg) == null || message2.getCallback() == null) {
                    return true;
                }
                return false;
            }
            if (messageEntity != null && (message = messageEntity.msg) != null && runnable.equals(message.getCallback())) {
                return true;
            }
            return false;
        }
    };
    public static final ListUtils.ComparableDiffType<Message, Runnable> compareMessageRunnable = new ListUtils.ComparableDiffType<Message, Runnable>() { // from class: com.bytedance.framwork.core.sdklib.thread.ThreadWithHandler.2
        @Override // com.bytedance.framwork.core.sdklib.util.ListUtils.ComparableDiffType
        public boolean equals(Message message, Runnable runnable) {
            if (runnable == null) {
                if (message == null || message.getCallback() == null) {
                    return true;
                }
                return false;
            }
            if (message != null && runnable.equals(message.getCallback())) {
                return true;
            }
            return false;
        }
    };
    public volatile Handler mRealHandler;
    public final HandlerThread mThread;
    public final Queue<MessageEntity> mCacheQueue = new ConcurrentLinkedQueue();
    public final Queue<Message> mFrontCacheQueue = new ConcurrentLinkedQueue();
    public final Object lock = new Object();

    public class CheckCacheRunnable implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            solveFrontCacheQueue();
            solveNormalCacheQueue();
        }

        public void solveFrontCacheQueue() {
            while (!ThreadWithHandler.this.mFrontCacheQueue.isEmpty()) {
                if (ThreadWithHandler.this.mRealHandler != null) {
                    AsyncStackHandler.sendMessageAtFrontOfQueue(ThreadWithHandler.this.mRealHandler, ThreadWithHandler.this.mFrontCacheQueue.poll());
                }
            }
        }

        public void solveNormalCacheQueue() {
            while (!ThreadWithHandler.this.mCacheQueue.isEmpty()) {
                MessageEntity messageEntityPoll = ThreadWithHandler.this.mCacheQueue.poll();
                if (ThreadWithHandler.this.mRealHandler != null) {
                    ThreadWithHandler.this.mRealHandler.sendMessageAtTime(messageEntityPoll.msg, messageEntityPoll.time);
                }
            }
        }

        public CheckCacheRunnable() {
        }
    }

    public void start() {
        ThreadMethodProxy.start(this.mThread);
    }

    /* loaded from: classes43.dex */
    public class InnerThread extends TransmitHandlerThread {
        public CallbackRunnable _d_p;

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_bytedance_framwork_core_sdklib_thread_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void com_bytedance_framwork_core_sdklib_thread_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (ThreadWithHandler.this.lock) {
                ThreadWithHandler threadWithHandler = ThreadWithHandler.this;
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "ThreadWithHandler$InnerThread_com_bytedance_framwork_core_sdklib_thread_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared");
                threadWithHandler.mRealHandler = transmitHandler;
            }
            ThreadWithHandler.this.mRealHandler.post(ThreadWithHandler.this.new CheckCacheRunnable());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.thr2.thr6", "com_bytedance_framwork_core_sdklib_thread_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }

        public InnerThread(String str) {
            super(str);
        }

        public InnerThread(String str, int i) {
            super(str, i);
        }
    }

    private Message getPostMessage(Runnable runnable) {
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

    public ThreadWithHandler(String str) {
        this.mThread = new InnerThread(str);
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

    public static class MessageEntity {
        public Message msg;
        public long time;

        public MessageEntity(Message message, long j) {
            this.msg = message;
            this.time = j;
        }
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

    public ThreadWithHandler(String str, int i) {
        this.mThread = new InnerThread(str, i);
    }

    public final boolean postAtTime(Runnable runnable, long j) {
        return sendMessageAtTime(getPostMessage(runnable), j);
    }

    public final boolean postDelayed(Runnable runnable, long j) {
        return sendMessageDelayed(getPostMessage(runnable), j);
    }

    public final boolean sendMessageDelayed(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        return sendMessageAtTime(message, SystemClock.uptimeMillis() + j);
    }

    public final boolean sendMessageAtTime(Message message, long j) {
        if (this.mRealHandler == null) {
            synchronized (this.lock) {
                if (this.mRealHandler == null) {
                    this.mCacheQueue.add(new MessageEntity(message, j));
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
}
