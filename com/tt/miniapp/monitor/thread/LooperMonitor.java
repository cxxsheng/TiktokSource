package com.tt.miniapp.monitor.thread;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Printer;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.monitor.thread.LooperMonitor;
import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes48.dex */
public final class LooperMonitor {
    public final String LOOPER_END;
    public final String LOOPER_START;
    public final Looper looper;
    public long mCurTaskStartTimeNs;
    public final BdpHandler mHandler;
    public volatile boolean mIsStarted;
    public MonitorListener mMonitorListener;
    public final Printer mPrinter;
    public long mThresholdMs;
    public Printer sOriginalPrinter;
    public volatile Integer warnPendingTaskId;

    public interface MonitorListener {
        void taskFinish(long j);

        void warning(long j, StackTraceElement[] stackTraceElementArr);
    }

    public final Looper getLooper() {
        return this.looper;
    }

    public final void stopMonitor() {
        this.mIsStarted = false;
        this.looper.setMessageLogging(this.sOriginalPrinter);
    }

    private final Printer getCurrentPrinter() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this.looper);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.util.Printer");
            return (Printer) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.mon.thr2.loo3", "gcupri6", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void setExecuteWarnThreshold(long j) {
        this.mThresholdMs = j;
    }

    public final boolean beat(final Function1<? super Long, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        final long jNanoTime = System.nanoTime();
        return this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.monitor.thread.LooperMonitor.beat.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                cb.invoke(Long.valueOf((System.nanoTime() - jNanoTime) / 1000));
            }
        });
    }

    public LooperMonitor(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.looper = looper;
        this.LOOPER_START = ">>>>>";
        this.LOOPER_END = "<<<<<";
        BdpHandler bdpHandler = new BdpHandler(looper);
        QmiHandler.setName2(bdpHandler, "LooperMonitor_<init>_mHandler");
        this.mHandler = bdpHandler;
        this.mThresholdMs = -1L;
        this.mCurTaskStartTimeNs = -1L;
        this.mPrinter = new Printer() { // from class: com.tt.miniapp.monitor.thread.LooperMonitor$mPrinter$1
            @Override // android.util.Printer
            public void println(String x) {
                Printer printer;
                Intrinsics.checkNotNullParameter(x, "x");
                if (TextUtils.isEmpty(x)) {
                    return;
                }
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(x, this.this$0.LOOPER_START, false, 2, null)) {
                        this.this$0.mCurTaskStartTimeNs = System.nanoTime();
                        LooperMonitor looperMonitor = this.this$0;
                        final long j = looperMonitor.mThresholdMs;
                        if (j > 0) {
                            BdpTask.Builder builder = new BdpTask.Builder();
                            builder.priority(-100);
                            builder.head();
                            builder.onCPU();
                            builder.delayedMillis(j);
                            final LooperMonitor looperMonitor2 = this.this$0;
                            builder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.monitor.thread.LooperMonitor$mPrinter$1$println$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    Integer num = looperMonitor2.warnPendingTaskId;
                                    if (num != null) {
                                        LooperMonitor looperMonitor3 = looperMonitor2;
                                        long j2 = j;
                                        num.intValue();
                                        looperMonitor3.warnPendingTaskId = null;
                                        StackTraceElement[] stack = ThreadMethodProxy.getLooperThread(looperMonitor3.mHandler.getLooper()).getStackTrace();
                                        LooperMonitor.MonitorListener monitorListener = looperMonitor3.mMonitorListener;
                                        if (monitorListener != null) {
                                            Intrinsics.checkNotNullExpressionValue(stack, "stack");
                                            monitorListener.warning(j2, stack);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            builder.tryCatch();
                            looperMonitor.warnPendingTaskId = Integer.valueOf(builder.start());
                        }
                    } else if (StringsKt__StringsJVMKt.startsWith$default(x, this.this$0.LOOPER_END, false, 2, null)) {
                        long jNanoTime = System.nanoTime();
                        Integer num = this.this$0.warnPendingTaskId;
                        if (num != null) {
                            LooperMonitor looperMonitor3 = this.this$0;
                            int iIntValue = num.intValue();
                            looperMonitor3.warnPendingTaskId = null;
                            BdpPool.cancelTask(iIntValue);
                        }
                        LooperMonitor looperMonitor4 = this.this$0;
                        long j2 = looperMonitor4.mCurTaskStartTimeNs;
                        if (j2 != -1) {
                            LooperMonitor.MonitorListener monitorListener = looperMonitor4.mMonitorListener;
                            if (monitorListener != null) {
                                monitorListener.taskFinish((jNanoTime - j2) / 1000);
                            }
                            this.this$0.mCurTaskStartTimeNs = -1L;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.mon.thr2.LooperMonitor$mPrinter$1", "println", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (!Intrinsics.areEqual(this.this$0.sOriginalPrinter, this) && (printer = this.this$0.sOriginalPrinter) != null) {
                    printer.println(x);
                }
            }
        };
    }

    public final void startMonitor(MonitorListener listener) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.mIsStarted) {
            return;
        }
        this.mIsStarted = true;
        if (!beat(AFLambdaS377S0000000_19.get$arr$(501))) {
            return;
        }
        this.mMonitorListener = listener;
        Printer currentPrinter = getCurrentPrinter();
        if (currentPrinter != null && !Intrinsics.areEqual(currentPrinter, this.mPrinter)) {
            this.sOriginalPrinter = currentPrinter;
        }
        this.looper.setMessageLogging(this.mPrinter);
    }
}
