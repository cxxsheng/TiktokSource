package com.bytedance.bdp.appbase.base.log;

import X.C1HCK;
import X.C1HCQ;
import X.RunnableC483090IqG;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BlockALog {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final LinkedTransferQueue<C1HCQ> LJI;
    public static final BdpTask LJII;
    public static final Lazy LJIIIIZZ;
    public static final AtomicBoolean LJIIIZ;
    public static final C1HCK LJIIJ;
    public static volatile long LJIIJJI;
    public static Integer LJIIL;
    public static final LinkedTransferQueue<BdpAppEvent> LJIILIIL;
    public static volatile long LJIILJJIL;
    public static Integer LJIILL;
    public static final RunnableC483090IqG LJIILLIIL;

    public static final BdpLogService LIZ() {
        Object value = LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-logger>(...)");
        return (BdpLogService) value;
    }

    public static final long getBlockALogDur() {
        return ((Number) LIZIZ.getValue()).longValue();
    }

    public static final long getBlockEventDur() {
        return ((Number) LIZJ.getValue()).longValue();
    }

    public static final boolean getExistUnblock() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    @JvmStatic
    public static final void LIZJ() {
        if (LJIIJJI <= SystemClock.elapsedRealtime()) {
            return;
        }
        LJIIJJI = 0L;
        LIZ().writeAsyncLog(4, "BlockALog", "unblockALog start", Process.myTid(), System.currentTimeMillis());
        if (!LJI.isEmpty() && LJIIIZ.compareAndSet(false, true)) {
            Integer num = LJIIL;
            if (num != null) {
                BdpPool.cancelTask(num.intValue(), false);
                LJIIL = null;
            }
            BdpTask bdpTask = LJII;
            BdpTask.Builder builderNewBuilder = bdpTask.newBuilder();
            builderNewBuilder.onIO();
            builderNewBuilder.runnable(LJIIJ);
            builderNewBuilder.start();
            BdpTask.Builder builderNewBuilder2 = bdpTask.newBuilder();
            builderNewBuilder2.runnable(AFLambdaS307S0000000_11.get$arr$(184));
            builderNewBuilder2.start();
        }
    }

    @JvmStatic
    public static final void unblock() {
        LIZJ();
        if (LJIILJJIL > SystemClock.elapsedRealtime()) {
            LJIILJJIL = 0L;
            LIZ().writeAsyncLog(4, "BlockALog", "unblockEvent start", Process.myTid(), System.currentTimeMillis());
            if (!LJIILIIL.isEmpty()) {
                Integer num = LJIILL;
                if (num != null) {
                    BdpPool.cancelTask(num.intValue(), false);
                    LJIILL = null;
                }
                BdpTask.Builder builderNewBuilder = LJII.newBuilder();
                builderNewBuilder.onIO();
                builderNewBuilder.runnable(LJIILLIIL);
                builderNewBuilder.start();
            }
        }
    }

    static {
        new BlockALog();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(185));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(180));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(181));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(183));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(182));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(188));
        LJI = new LinkedTransferQueue<>();
        GroupConfig groupConfig = new GroupConfig(1);
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.priority(BdpTask.Priority.V_LOW);
        builder.group(groupConfig);
        builder.runnable(AFLambdaS307S0000000_11.get$arr$(187));
        LJII = builder.build();
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS307S0000000_11.get$arr$(186));
        LJIIIZ = new AtomicBoolean(false);
        LJIIJ = C1HCK.a;
        LJIILIIL = new LinkedTransferQueue<>();
        LJIILLIIL = RunnableC483090IqG.a;
    }

    @JvmStatic
    public static final void startBlock() {
        if (getBlockALogDur() > 0) {
            long jMin = Math.min(20000L, getBlockALogDur());
            LJIIJJI = SystemClock.elapsedRealtime() + jMin;
            Integer num = LJIIL;
            if (num != null) {
                BdpPool.cancelTask(num.intValue(), false);
                LJIIL = null;
            }
            BdpTask.Builder builderNewBuilder = LJII.newBuilder();
            builderNewBuilder.onIO();
            builderNewBuilder.delayedMillis(jMin);
            builderNewBuilder.runnable(LJIIJ);
            LJIIL = Integer.valueOf(builderNewBuilder.start());
            BdpLogService bdpLogServiceLIZ = LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("blockALog start dur:");
            sb.append(jMin);
            bdpLogServiceLIZ.writeAsyncLog(4, "BlockALog", StringBuilderCache.release(sb), Process.myTid(), System.currentTimeMillis());
        }
        if (getBlockEventDur() > 0) {
            long jMin2 = Math.min(20000L, getBlockEventDur());
            LJIILJJIL = SystemClock.elapsedRealtime() + jMin2;
            Integer num2 = LJIILL;
            if (num2 != null) {
                BdpPool.cancelTask(num2.intValue(), false);
                LJIILL = null;
            }
            BdpTask.Builder builderNewBuilder2 = LJII.newBuilder();
            builderNewBuilder2.onIO();
            builderNewBuilder2.delayedMillis(jMin2);
            builderNewBuilder2.runnable(LJIILLIIL);
            LJIILL = Integer.valueOf(builderNewBuilder2.start());
            BdpLogService bdpLogServiceLIZ2 = LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startBlockEvent start dur:");
            sb2.append(jMin2);
            bdpLogServiceLIZ2.writeAsyncLog(4, "BlockALog", StringBuilderCache.release(sb2), Process.myTid(), System.currentTimeMillis());
        }
    }

    @JvmStatic
    public static final void LIZIZ(C1HCQ msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJI.offer(msg);
        if (LJIIJJI <= SystemClock.elapsedRealtime() && LJIIIZ.compareAndSet(false, true)) {
            BdpTask.Builder builderNewBuilder = LJII.newBuilder();
            builderNewBuilder.runnable(LJIIJ);
            builderNewBuilder.start();
        }
    }
}
