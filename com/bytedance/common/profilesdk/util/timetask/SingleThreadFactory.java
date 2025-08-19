package com.bytedance.common.profilesdk.util.timetask;

import O.O;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes3.dex */
public class SingleThreadFactory implements ThreadFactory {
    public final String threadName;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        return new TransmitThread(new Runnable() { // from class: com.bytedance.common.profilesdk.util.timetask.SingleThreadFactory.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                try {
                    runnable.run();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.timetask.SingleThreadFactory$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.e(O.C("SingleThreadFactory error when running in thread ", SingleThreadFactory.this.threadName), th);
                }
            }
        }, this.threadName);
    }

    public SingleThreadFactory(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("APM6-");
        sb.append(str);
        this.threadName = StringBuilderCache.release(sb);
    }
}
