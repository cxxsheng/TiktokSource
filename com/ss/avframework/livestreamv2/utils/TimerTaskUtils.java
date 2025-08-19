package com.ss.avframework.livestreamv2.utils;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;

/* loaded from: classes14.dex */
public class TimerTaskUtils {
    public static Map<String, Timer> mapTasks = new HashMap();

    public static void removeTask(String str) {
        Timer timer = mapTasks.get(str);
        if (timer != null) {
            timer.cancel();
            mapTasks.remove(str);
        }
    }

    public static void addTask(final Runnable runnable, int i, String str) {
        removeTask(str);
        PthreadTimer pthreadTimer = new PthreadTimer("imerTaskUtils");
        long j = i;
        pthreadTimer.schedule(new TransmitTimerTask() { // from class: com.ss.avframework.livestreamv2.utils.TimerTaskUtils.1
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay(this);
                    com_ss_avframework_livestreamv2_utils_TimerTaskUtils$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public void com_ss_avframework_livestreamv2_utils_TimerTaskUtils$1_fork_by_async_run() {
                runnable.run();
            }
        }, j, j);
        mapTasks.put(str, pthreadTimer);
    }
}
