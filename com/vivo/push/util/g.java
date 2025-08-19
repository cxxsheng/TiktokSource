package com.vivo.push.util;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class g {
    public static final int a;
    public static final int b;
    public static final int c;
    public static ExecutorService d;

    public static ExecutorService a() {
        return d;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        a = iAvailableProcessors;
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        b = iMax;
        int i = (iAvailableProcessors * 2) + 1;
        c = i;
        d = new TransmitThreadPoolExecutor(iMax, i, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new h("COMMON_THREAD"), new ThreadPoolExecutor.DiscardPolicy());
    }
}
