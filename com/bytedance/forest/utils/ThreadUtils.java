package com.bytedance.forest.utils;

import X.C0H03;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ThreadUtils {
    public static final MainThreadExecutor LIZ = new MainThreadExecutor();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(52));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(53));

    public enum Priority {
        HIGH,
        NORMAL
    }

    public static boolean LIZ() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        return Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper));
    }

    public static void LIZIZ(final Function0 function0) {
        AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(new Runnable() { // from class: X.0H04
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    public static void LIZJ(Runnable runnable) {
        if (LIZ()) {
            AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(runnable);
        } else {
            runnable.run();
        }
    }

    public static void LIZLLL(Runnable runnable) {
        Priority priority = Priority.NORMAL;
        if (LIZ()) {
            runnable.run();
            return;
        }
        final MainThreadExecutor mainThreadExecutor = LIZ;
        mainThreadExecutor.getClass();
        if (C0H03.LIZ[priority.ordinal()] != 1) {
            ((Handler) mainThreadExecutor.LIZ.getValue()).post(runnable);
        } else {
            mainThreadExecutor.LIZIZ.add(runnable);
            AsyncStackHandler.postAtFrontOfQueue((Handler) mainThreadExecutor.LIZ.getValue(), new Runnable() { // from class: X.0H02
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        mainThreadExecutor.LIZIZ.remove().run();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.for2.ut.MainThreadExecutor$submit$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
    }
}
