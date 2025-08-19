package com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class ThreadPool {
    public static ExecutorService fixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();

    public static void submit(Runnable runnable) {
        fixedThreadPool.submit(runnable);
    }
}
