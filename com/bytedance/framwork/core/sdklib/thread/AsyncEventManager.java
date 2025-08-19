package com.bytedance.framwork.core.sdklib.thread;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes48.dex */
public class AsyncEventManager {
    public static long WAIT_INTERVAL = 30000;
    public ThreadWithHandler mEventHandler;
    public final Runnable mTimerRunnable;
    public volatile boolean mTimerTaskSwitchOn;
    public CopyOnWriteArraySet<IMonitorTimeTask> monitorTimeTaskList;

    public static final class Holder {
        public static final AsyncEventManager INSTANCE = new AsyncEventManager();
    }

    public static AsyncEventManager getInstance() {
        return Holder.INSTANCE;
    }

    public AsyncEventManager() {
        this.mTimerTaskSwitchOn = true;
        this.mTimerRunnable = new Runnable() { // from class: com.bytedance.framwork.core.sdklib.thread.AsyncEventManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Iterator<IMonitorTimeTask> it = AsyncEventManager.this.monitorTimeTaskList.iterator();
                    while (it.hasNext()) {
                        it.next().onTimeEvent(System.currentTimeMillis());
                    }
                    if (AsyncEventManager.this.mTimerTaskSwitchOn) {
                        AsyncEventManager.this.mEventHandler.postDelayed(this, AsyncEventManager.WAIT_INTERVAL);
                    }
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.thr2.AsyncEventManager$1", "ru", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                }
            }
        };
        this.monitorTimeTaskList = new CopyOnWriteArraySet<>();
        ThreadWithHandler threadWithHandler = new ThreadWithHandler("AsyncEventManager-Thread");
        this.mEventHandler = threadWithHandler;
        threadWithHandler.start();
    }

    public void sendMessage(Message message) {
        this.mEventHandler.sendMessage(message);
    }

    public void post(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.mEventHandler.post(runnable);
    }

    public void removeCallbacks(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.mEventHandler.removeCallbacks(runnable);
    }

    public void addTimeTask(IMonitorTimeTask iMonitorTimeTask) {
        if (iMonitorTimeTask != null) {
            try {
                this.monitorTimeTaskList.add(iMonitorTimeTask);
                if (this.mTimerTaskSwitchOn) {
                    this.mEventHandler.removeCallbacks(this.mTimerRunnable);
                    this.mEventHandler.postDelayed(this.mTimerRunnable, WAIT_INTERVAL);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.thr2.AsyncEventManager", "addTimeTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void postDelay(Runnable runnable, long j) {
        if (runnable == null) {
            return;
        }
        this.mEventHandler.postDelayed(runnable, j);
    }
}
