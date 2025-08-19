package com.bytedance.common.wschannel.utils;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes3.dex */
public class WsThreadFactory implements ThreadFactory {
    public static final String TAG = "WsThreadFactory";
    public final String mThreadName;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Logger.debug();
        return new TransmitThread(new Runnable() { // from class: com.bytedance.common.wschannel.utils.WsThreadFactory.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                try {
                    runnable.run();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.WsThreadFactory$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }, this.mThreadName);
    }

    public WsThreadFactory(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WsChannel-");
        sb.append(str);
        this.mThreadName = StringBuilderCache.release(sb);
    }
}
