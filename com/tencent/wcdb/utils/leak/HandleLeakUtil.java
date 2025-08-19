package com.tencent.wcdb.utils.leak;

import android.os.Handler;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tencent.wcdb.utils.leak.HandleLeakUtil;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class HandleLeakUtil implements IHandleLeak {
    public static final long DELAY_INTERVAL = TimeUnit.SECONDS.toMillis(10);
    public static boolean enableCheckHandleLeak;
    public static IHandleLeak inst;
    public final ConcurrentHashMap<String, Runnable> handleLeakHashMap = new ConcurrentHashMap<>();
    public final Handler handler;

    public static /* synthetic */ void lambda$startTimer$0(String str) {
    }

    public static IHandleLeak inst() {
        IHandleLeak iHandleLeak = inst;
        if (iHandleLeak != null) {
            return iHandleLeak;
        }
        if (enableCheckHandleLeak) {
            inst = new HandleLeakUtil();
        } else {
            inst = new HandleLeakNoop();
        }
        return inst;
    }

    public HandleLeakUtil() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("handlerCheck");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "HandleLeakUtil_<init>_handler");
        this.handler = transmitHandler;
    }

    @Override // com.tencent.wcdb.utils.leak.IHandleLeak
    public void cancelTimer(String str) {
        Runnable runnable = this.handleLeakHashMap.get(str);
        if (runnable != null) {
            QmiHandler.removeCallbacks2(this.handler, runnable);
            this.handleLeakHashMap.remove(str);
        }
    }

    @Override // com.tencent.wcdb.utils.leak.IHandleLeak
    public void startTimer(String str) {
        if (this.handleLeakHashMap.containsKey(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleLeak=");
        sb.append(str);
        sb.append("_tid=");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append("_tName=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        final String stackTraceString = Log.getStackTraceString(new RuntimeException(StringBuilderCache.release(sb)));
        Runnable runnable = new Runnable() { // from class: X.02fG
            @Override // java.lang.Runnable
            public final void run() {
                HandleLeakUtil.lambda$startTimer$0(stackTraceString);
            }
        };
        this.handleLeakHashMap.put(str, runnable);
        this.handler.postDelayed(runnable, DELAY_INTERVAL);
    }
}
