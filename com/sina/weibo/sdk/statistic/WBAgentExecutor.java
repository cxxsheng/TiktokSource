package com.sina.weibo.sdk.statistic;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class WBAgentExecutor {
    public static ExecutorService mExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public static long TIMEOUT = 5;

    public static synchronized void shutDownExecutor() {
        try {
            if (!mExecutor.isShutdown()) {
                mExecutor.shutdown();
            }
            mExecutor.awaitTermination(TIMEOUT, TimeUnit.SECONDS);
        } catch (Exception unused) {
        }
    }

    public static synchronized void execute(Runnable runnable) {
        if (mExecutor.isShutdown()) {
            mExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        mExecutor.execute(runnable);
    }
}
