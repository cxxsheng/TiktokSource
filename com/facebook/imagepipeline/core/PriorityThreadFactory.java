package com.facebook.imagepipeline.core;

import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab.ImageThreadAB;
import com.ss.android.ugc.aweme.lancet.FrescoThreadLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes32.dex */
public class PriorityThreadFactory implements ThreadFactory {
    public final boolean mAddThreadNumber;
    public final String mPrefix;
    public final AtomicInteger mThreadNumber;
    public final int mThreadPriority;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return com_facebook_imagepipeline_core_PriorityThreadFactory_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_newThread(this, runnable);
    }

    public PriorityThreadFactory(int i) {
        this(i, "PriorityThreadFactory", true);
    }

    public Thread com_facebook_imagepipeline_core_PriorityThreadFactory__newThread$___twin___(final Runnable runnable) {
        String strRelease;
        Runnable runnable2 = new Runnable() { // from class: X.0z9p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Process.setThreadPriority(this.b.mThreadPriority);
                } catch (Throwable unused) {
                }
                runnable.run();
            }
        };
        if (this.mAddThreadNumber) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mPrefix);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(this.mThreadNumber.getAndIncrement());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = this.mPrefix;
        }
        return new TransmitThread(runnable2, strRelease);
    }

    public static Thread com_facebook_imagepipeline_core_PriorityThreadFactory_com_ss_android_ugc_aweme_lancet_FrescoThreadLancet_newThread(PriorityThreadFactory priorityThreadFactory, Runnable runnable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return priorityThreadFactory.com_facebook_imagepipeline_core_PriorityThreadFactory__newThread$___twin___(runnable);
        }
        if (!((Boolean) ImageThreadAB.LJ.getValue()).booleanValue()) {
            return priorityThreadFactory.com_facebook_imagepipeline_core_PriorityThreadFactory__newThread$___twin___(runnable);
        }
        FrescoThreadLancet.WrapedRunnable wrapedRunnable = new FrescoThreadLancet.WrapedRunnable(runnable);
        boolean zBooleanValue = Boolean.valueOf(priorityThreadFactory.mAddThreadNumber).booleanValue();
        String strRelease = priorityThreadFactory.mPrefix;
        if (zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(priorityThreadFactory.mThreadNumber.getAndIncrement());
            strRelease = StringBuilderCache.release(sb);
        }
        return new TransmitThread(wrapedRunnable, strRelease);
    }

    public PriorityThreadFactory(int i, String str, boolean z) {
        this.mThreadNumber = new AtomicInteger(1);
        this.mThreadPriority = i;
        this.mPrefix = str;
        this.mAddThreadNumber = z;
    }
}
