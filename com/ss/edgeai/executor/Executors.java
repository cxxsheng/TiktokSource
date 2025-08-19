package com.ss.edgeai.executor;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class Executors {

    public static final class AIHolder {
        public static final Executor INSTANCE = new TransmitThreadPoolExecutor(1, 1, 60, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    }

    public static final class IoHolder {
        public static final Executor INSTANCE = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    public static Executor ai() {
        return AIHolder.INSTANCE;
    }

    public static Executor io() {
        return IoHolder.INSTANCE;
    }
}
