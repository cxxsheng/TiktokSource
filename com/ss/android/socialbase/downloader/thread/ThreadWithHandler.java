package com.ss.android.socialbase.downloader.thread;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes35.dex */
public class ThreadWithHandler {
    public InnerThread handlerThread;
    public Object lock = new Object();
    public Queue<MessageEntity> mCacheQueue = new ConcurrentLinkedQueue();
    public Handler mHandler;

    public void quit() {
        this.handlerThread.quit();
    }

    public void start() {
        ThreadMethodProxy.start(this.handlerThread);
    }

    public class InnerThread extends TransmitHandlerThread {
        public CallbackRunnable _d_p;

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_ss_android_socialbase_downloader_thread_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void com_ss_android_socialbase_downloader_thread_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared() {
            super.onLooperPrepared();
            Looper looper = getLooper();
            synchronized (ThreadWithHandler.this.lock) {
                ThreadWithHandler threadWithHandler = ThreadWithHandler.this;
                TransmitHandler transmitHandler = new TransmitHandler(looper);
                QmiHandler.setName2(transmitHandler, "ThreadWithHandler$InnerThread_com_ss_android_socialbase_downloader_thread_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared");
                threadWithHandler.mHandler = transmitHandler;
            }
            while (!ThreadWithHandler.this.mCacheQueue.isEmpty()) {
                MessageEntity messageEntityPoll = ThreadWithHandler.this.mCacheQueue.poll();
                if (messageEntityPoll != null) {
                    ThreadWithHandler.this.mHandler.postDelayed(messageEntityPoll.target, messageEntityPoll.delayMillis);
                }
            }
        }

        public InnerThread(String str) {
            super(str);
        }
    }

    public void post(Runnable runnable) {
        postDelayed(runnable, 0L);
    }

    public ThreadWithHandler(String str) {
        this.handlerThread = new InnerThread(str);
    }

    public void postDelayed(Runnable runnable, long j) {
        if (this.mHandler == null) {
            synchronized (this.lock) {
                if (this.mHandler == null) {
                    this.mCacheQueue.add(new MessageEntity(runnable, j));
                    return;
                }
            }
        }
        this.mHandler.postDelayed(runnable, j);
    }

    public class MessageEntity {
        public long delayMillis;
        public Runnable target;

        public MessageEntity(Runnable runnable, long j) {
            this.target = runnable;
            this.delayMillis = j;
        }
    }
}
