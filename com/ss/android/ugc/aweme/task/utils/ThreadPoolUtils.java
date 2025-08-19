package com.ss.android.ugc.aweme.task.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ThreadPoolUtils {
    public static final ThreadPoolUtils INSTANCE = new ThreadPoolUtils();
    public static final String LIZ = "TaskThreadPoolUtils";
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1389));

    public static void LIZJ(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZLLL(new ALambdaS832S0100000_1(block, (Function0<String>) 419), null);
    }

    public static void LJ(final Function0 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadPoolUtils_runOnUIThread");
        transmitHandler.post(new Runnable() { // from class: X.03NK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.invoke();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ut.ThreadPoolUtils$runOnUIThread$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e(ThreadPoolUtils.LIZ, "exception when run on ui thread " + e);
                }
            }
        });
    }

    public static void LIZLLL(final Function0 runnable, final Function0 function0) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((ScheduledThreadPoolExecutor) LIZIZ.getValue()).submit(new Runnable() { // from class: X.03NJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.invoke();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ut.ThreadPoolUtils$runOnTaskThread$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    ALog.e(ThreadPoolUtils.LIZ, "exception when run on task thread " + e);
                }
            }
        });
    }

    public static ScheduledFuture LIZ(long j, TimeUnit timeUnit, final Function0 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        return ((ScheduledThreadPoolExecutor) LIZIZ.getValue()).schedule(new Runnable() { // from class: X.03NL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.invoke();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ut.ThreadPoolUtils$postDelay$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e(ThreadPoolUtils.LIZ, "exception when post delay " + e);
                }
            }
        }, j, timeUnit);
    }
}
