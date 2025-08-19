package com.bytedance.bdlocation.thread;

import android.os.Build;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class LocationFixedThreadPool extends TransmitThreadPoolExecutor {
    public static final RejectedExecutionHandler defaultHandler = new ThreadPoolExecutor.AbortPolicy();

    public class LocationFixedThreadPoolRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public Runnable mRunnable;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.mRunnable.run();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.thr2.LocationFixedThreadPool$LocationFixedThreadPoolRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                if (!doInterceptThrowable(th)) {
                    Logger.i("LocationFixedThreadPool doInterceptThrowable throw throwable");
                    throw th;
                }
            }
        }

        private boolean doInterceptThrowable(Throwable th) {
            int length;
            if (th == null) {
                return false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i != 29) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LocationFixedThreadPool versioncode:");
                sb.append(i);
                Logger.i(StringBuilderCache.release(sb));
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LocationFixedThreadPool throwable instanceof NullPointerException:");
            boolean z = th instanceof NullPointerException;
            sb2.append(z);
            Logger.i(StringBuilderCache.release(sb2));
            if (z) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("LocationFixedThreadPool elements:");
                if (stackTrace == null) {
                    length = 0;
                } else {
                    length = stackTrace.length;
                }
                sb3.append(length);
                Logger.i(StringBuilderCache.release(sb3));
                if (stackTrace != null && stackTrace.length > 0) {
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        if (stackTraceElement != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("LocationFixedThreadPool element ClassName:");
                            sb4.append(stackTraceElement.getClassName());
                            sb4.append("--MethodName:");
                            sb4.append(stackTraceElement.getMethodName());
                            Logger.i(StringBuilderCache.release(sb4));
                            if ("android.telephony.TelephonyManager$1".equals(stackTraceElement.getClassName()) && "lambda$onError$2".equals(stackTraceElement.getMethodName())) {
                                Logger.i("LocationFixedThreadPool doInterceptThrowable return true");
                                return true;
                            }
                        }
                    }
                }
            }
            Logger.i("LocationFixedThreadPool doInterceptThrowable return false");
            return false;
        }

        public LocationFixedThreadPoolRunnable(Runnable runnable) {
            this.mRunnable = runnable;
        }
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        super.execute(new LocationFixedThreadPoolRunnable(runnable));
    }

    public static ThreadPoolExecutor newFixedThreadPool(int i) {
        return new LocationFixedThreadPool(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    }

    public LocationFixedThreadPool(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i, i2, j, timeUnit, blockingQueue, Executors.defaultThreadFactory(), defaultHandler);
    }
}
