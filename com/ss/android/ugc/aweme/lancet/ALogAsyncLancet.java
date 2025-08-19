package com.ss.android.ugc.aweme.lancet;

import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Alog;
import com.bytedance.android.alog.Log;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.utils.FormatUtils;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.ab.ALogExecutorOpt;
import com.ss.android.ugc.aweme.ab.ALogMainAsyncOptAB;
import com.ss.android.ugc.aweme.experiment.AnrAlogLongMessageOpt;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class ALogAsyncLancet {
    public static AtomicInteger cacheSize;
    public static final boolean sEnableAlogOpt;
    public static volatile Executor sExecutorService;
    public static boolean sIsFirstRun;
    public static Runnable writeCacheRunnable;
    public static int enableVal = ((Number) ALogMainAsyncOptAB.LIZ.getValue()).intValue();
    public static final boolean sDisablePostAsyncOpt = !((Boolean) ALogMainAsyncOptAB.LIZIZ.getValue()).booleanValue();
    public static final int sMainTid = Process.myPid();
    public static final Thread sLegoThread = ThreadMethodProxy.getLooperThread(LegoExecutor.INSTANCE.getLegoHandler().getLooper());
    public static final Thread mainThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    public static final ConcurrentLinkedQueue<Runnable> mainLogCache = new ConcurrentLinkedQueue<>();

    public static class LogRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final Alog alog;
        public final int logLevel;
        public final String msg;
        public final String tag;
        public final int tid;
        public final long timeMillis;

        @Override // java.lang.Runnable
        public void run() {
            this.alog.LJIJ(this.logLevel, this.tag, this.tid, this.msg, this.timeMillis);
        }

        public LogRunnable(Alog alog, int i, String str, String str2, int i2, long j) {
            this.alog = alog;
            this.logLevel = i;
            this.tag = str;
            this.msg = str2;
            this.tid = i2;
            this.timeMillis = j;
        }
    }

    static {
        boolean z;
        if (AnrAlogLongMessageOpt.LIZ() > 10) {
            z = true;
        } else {
            z = false;
        }
        sEnableAlogOpt = z;
        sIsFirstRun = true;
        cacheSize = new AtomicInteger(0);
        writeCacheRunnable = new Runnable() { // from class: com.ss.android.ugc.aweme.lancet.ALogAsyncLancet.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    Runnable runnablePoll = ALogAsyncLancet.mainLogCache.poll();
                    if (runnablePoll != null) {
                        runnablePoll.run();
                    } else {
                        ALogAsyncLancet.cacheSize.set(0);
                        return;
                    }
                }
            }
        };
    }

    public static synchronized void createAlogExecutor() {
        if (sExecutorService != null) {
            return;
        }
        Lazy lazy = ALogExecutorOpt.LIZ;
        if (((Number) ALogExecutorOpt.LIZ.getValue()).intValue() == 0) {
            sExecutorService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new SimpleThreadFactory("alog-main-async"));
        } else {
            sExecutorService = NewThreadPoolHelper.INSTANCE.newThreadPool(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ExemptThreadFactory("alog-main-async", false, false), new ThreadPoolExecutor.AbortPolicy());
        }
    }

    /* loaded from: classes47.dex */
    public static class AsyncLogRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public FormatUtils.TYPE formatType;
        public final Object infoObject;
        public final int logLevel;
        public final String msg;
        public final String tag;
        public final Throwable throwable;
        public final int tid;
        public final long timeMillis;

        @Override // java.lang.Runnable
        public void run() {
            String str;
            int i = this.logLevel - 2;
            String strRelease = this.msg;
            String strRelease2 = "";
            if (strRelease == null) {
                str = "";
            } else {
                str = strRelease;
            }
            FormatUtils.TYPE type = this.formatType;
            if (type == null) {
                if (this.throwable != null) {
                    if (strRelease != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.msg);
                        sb.append("\n");
                        strRelease2 = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease2);
                    sb2.append(StackTraceUtils.getStackTraceString(this.throwable));
                    strRelease = StringBuilderCache.release(sb2);
                }
            } else {
                FormatUtils.TYPE type2 = FormatUtils.TYPE.BORDER;
                if (type == type2) {
                    strRelease = FormatUtils.format(type2, str);
                } else {
                    FormatUtils.TYPE type3 = FormatUtils.TYPE.JSON;
                    if (type == type3) {
                        if (str.length() == 0) {
                            return;
                        } else {
                            strRelease = FormatUtils.format(type3, str);
                        }
                    } else {
                        FormatUtils.TYPE type4 = FormatUtils.TYPE.BUNDLE;
                        if (type == type4) {
                            strRelease = FormatUtils.format(type4, (Bundle) this.infoObject);
                        } else {
                            FormatUtils.TYPE type5 = FormatUtils.TYPE.INTENT;
                            if (type == type5) {
                                strRelease = FormatUtils.format(type5, (Intent) this.infoObject);
                            } else {
                                FormatUtils.TYPE type6 = FormatUtils.TYPE.THROWABLE;
                                if (type == type6) {
                                    strRelease = FormatUtils.format(type6, (Throwable) this.infoObject);
                                } else {
                                    FormatUtils.TYPE type7 = FormatUtils.TYPE.THREAD;
                                    if (type == type7) {
                                        strRelease = FormatUtils.format(type7, (Thread) this.infoObject);
                                    } else {
                                        FormatUtils.TYPE type8 = FormatUtils.TYPE.STACKTRACE;
                                        if (type == type8) {
                                            strRelease = FormatUtils.format(type8, (StackTraceElement[]) this.infoObject);
                                        } else {
                                            strRelease = str;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            String str2 = this.tag;
            long j = this.tid;
            long j2 = this.timeMillis;
            if (Log.LIZ != null) {
                Log.LIZ.LJIJ(i, str2, j, strRelease, j2);
            }
        }

        public AsyncLogRunnable(int i, String str, String str2, Throwable th, FormatUtils.TYPE type, Object obj, int i2, long j) {
            this.logLevel = i;
            this.tag = str;
            this.msg = str2;
            this.throwable = th;
            this.formatType = type;
            this.infoObject = obj;
            this.tid = i2;
            this.timeMillis = j;
        }
    }

    public static void submitTask(Runnable runnable) {
        Executor executor = sExecutorService;
        if (executor == null) {
            createAlogExecutor();
            executor = sExecutorService;
        }
        executor.execute(runnable);
    }

    public void write(int i, String str, String str2) {
        if (enableVal == 0) {
            Origin.callVoid();
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        if (threadCurrentThread == mainThread || (((Boolean) ALogMainAsyncOptAB.LIZJ.getValue()).booleanValue() && threadCurrentThread == sLegoThread)) {
            LogRunnable logRunnable = new LogRunnable((Alog) This.get(), i, str, str2, sMainTid, System.currentTimeMillis());
            if (enableVal == 2) {
                mainLogCache.add(logRunnable);
                if (cacheSize.incrementAndGet() > 5) {
                    submitTask(writeCacheRunnable);
                    cacheSize.set(0);
                    return;
                }
                return;
            }
            submitTask(logRunnable);
            return;
        }
        if (enableVal == 2) {
            writeCacheRunnable.run();
        }
        Origin.callVoid();
    }

    public static void postAsyncLog(int i, String str, String str2, Throwable th, FormatUtils.TYPE type, Object obj) {
        if (sDisablePostAsyncOpt) {
            Origin.callVoid();
            return;
        }
        if (sIsFirstRun) {
            sIsFirstRun = false;
            if (sEnableAlogOpt) {
                Lazy lazy = AnrAlogLongMessageOpt.LIZ;
                Npth.addTag("alogHighOpt", "true");
            }
        }
        if (sEnableAlogOpt && mainLogCache.size() > AnrAlogLongMessageOpt.LIZ()) {
            if (cacheSize.incrementAndGet() > AnrAlogLongMessageOpt.LIZ()) {
                submitTask(writeCacheRunnable);
                cacheSize.set(0);
                return;
            }
            return;
        }
        mainLogCache.add(new AsyncLogRunnable(i, str, str2, th, type, obj, sMainTid, System.currentTimeMillis()));
        if (cacheSize.incrementAndGet() > 5) {
            submitTask(writeCacheRunnable);
            cacheSize.set(0);
        }
    }
}
