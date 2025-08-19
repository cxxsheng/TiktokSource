package com.bytedance.bdp.appbase.base.utils;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.StartUpPendingLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StartUpPendingLog {
    public static final StartUpPendingLog LIZ = new StartUpPendingLog();
    public static final List<String> LIZIZ = new ArrayList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(11));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(194));
    public static volatile boolean LJ;

    public final void LIZIZ() {
        if (LJ) {
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.delayedMillis(500L);
        builder.priority(BdpTask.Priority.V_LOW);
        builder.runnable(new Runnable() { // from class: X.0Ib9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a) {
                    if (StartUpPendingLog.LJ) {
                        return;
                    }
                    StartUpPendingLog startUpPendingLog = StartUpPendingLog.LIZ;
                    StartUpPendingLog.LJ = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("启动加载缓存日志开始输出，主进程： ");
                    StartUpPendingLog startUpPendingLog2 = StartUpPendingLog.LIZ;
                    sb.append(((Boolean) StartUpPendingLog.LIZLLL.getValue()).booleanValue());
                    BdpLogger.i("StartUpPendingLog", StringBuilderCache.release(sb));
                    Iterator<String> it = StartUpPendingLog.LIZIZ.iterator();
                    while (it.hasNext()) {
                        BdpLogger.i("StartUpPendingLog", it.next());
                    }
                    List<String> list = StartUpPendingLog.LIZIZ;
                    ((ArrayList) list).clear();
                    if (((ArrayList) list).size() == 25) {
                        BdpLogger.i("StartUpPendingLog", "日志缓存已满，可能有日志截断");
                    }
                }
            }
        });
        builder.start();
    }

    public final void LIZ(final String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        if (((ArrayList) LIZIZ).size() >= 25) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.delayedMillis(500L);
        builder.priority(BdpTask.Priority.V_LOW);
        builder.runnable(new Runnable() { // from class: X.0IbA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StartUpPendingLog startUpPendingLog = this.a;
                String str = log;
                long j = jCurrentTimeMillis;
                synchronized (startUpPendingLog) {
                    List<String> list = StartUpPendingLog.LIZIZ;
                    if (((ArrayList) list).size() <= 25) {
                        StartUpPendingLog startUpPendingLog2 = StartUpPendingLog.LIZ;
                        ((ArrayList) list).add(StartUpPendingLog.LIZJ(j, str));
                    }
                }
            }
        });
        builder.start();
    }

    public static String LIZJ(long j, String str) {
        String str2 = ((DateFormat) LIZJ.getValue()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str2, "dateFormat.format(Date(timestampMills))");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(str2);
        sb.append("] ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
