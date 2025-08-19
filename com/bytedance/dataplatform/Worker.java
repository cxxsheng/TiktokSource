package com.bytedance.dataplatform;

import com.GlobalProxyLancet;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public class Worker {
    public static ScheduledExecutorService singleThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();

    public static Future run(Runnable runnable) {
        return singleThreadPool.submit(runnable);
    }

    public static Future run(Runnable runnable, long j) {
        return singleThreadPool.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    public static Future scheduleWithFixedDelay(Runnable runnable, long j, long j2) {
        return singleThreadPool.scheduleWithFixedDelay(runnable, j, j2, TimeUnit.MILLISECONDS);
    }
}
