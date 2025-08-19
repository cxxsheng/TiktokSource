package com.bytedance.im.core.internal.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class SdkThreadFactory implements ThreadFactory {
    public final AtomicInteger a = new AtomicInteger(0);
    public final String b;
    public final String c;
    public final int d;

    public static SdkThreadFactory LIZIZ() {
        return new SdkThreadFactory("IM-TASK-NORMAL-", "single", 10);
    }

    public static SdkThreadFactory LIZ(String str) {
        return new SdkThreadFactory("IM-TASK-MAX-", str, 10);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(this.c);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(this.a.getAndIncrement());
        TransmitThread transmitThread = new TransmitThread(null, runnable, StringBuilderCache.release(sb));
        ThreadMethodProxy.setPriority(transmitThread, this.d);
        return transmitThread;
    }

    public SdkThreadFactory(String str, String str2, int i) {
        this.b = str;
        this.c = str2.toUpperCase(Locale.US);
        this.d = i;
    }
}
