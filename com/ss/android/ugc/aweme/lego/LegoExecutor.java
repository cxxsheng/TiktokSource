package com.ss.android.ugc.aweme.lego;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.LegoHandlerReuseHandlerThread;
import com.ss.android.ugc.aweme.lego.utils.ThreadLocalUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LegoExecutor {
    public static HandlerThread handler;
    public static Handler independentHandler;
    public static Handler reuseThreadHandler;
    public static final LegoExecutor INSTANCE = new LegoExecutor();
    public static final Lazy cpuCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(248));
    public static final Lazy cpuThreadCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(645));
    public static final Lazy executorWork$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(980));
    public static final Lazy singleExecutorWork$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(470));
    public static final Lazy serialExecutor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(981));
    public static final Lazy executorRequest$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(783));
    public static final Lazy executorP0$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(979));
    public static final Lazy tl$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(740));

    public final ThreadLocalUtils getThreadLocalUtils() {
        return getTl();
    }

    private final ExecutorService getExecutorRequest() {
        Object value = executorRequest$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    private final ExecutorService getSerialExecutor() {
        Object value = serialExecutor$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    private final ExecutorService getSingleExecutorWork() {
        Object value = singleExecutorWork$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    private final ThreadLocalUtils getTl() {
        return (ThreadLocalUtils) tl$delegate.getValue();
    }

    public final int getCpuCount$lego_release() {
        return ((Number) cpuCount$delegate.getValue()).intValue();
    }

    public final int getCpuThreadCount$lego_release() {
        return ((Number) cpuThreadCount$delegate.getValue()).intValue();
    }

    public final ExecutorService getExecutorP0$lego_release() {
        Object value = executorP0$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    public final ExecutorService getExecutorWork$lego_release() {
        Object value = executorWork$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    public final Handler getUIResource() {
        Handler handler2 = independentHandler;
        if (handler2 != null) {
            return handler2;
        }
        initIndependentHandler();
        Handler handler3 = independentHandler;
        if (handler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("independentHandler");
            return null;
        }
        return handler3;
    }

    public final void preStartHandlerThread() {
        if (handler == null) {
            synchronized (this) {
                if (handler == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LegoHandler");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    handler = pthreadHandlerThreadV2;
                }
            }
        }
    }

    private final synchronized void initIndependentHandler() {
        if (independentHandler != null) {
            return;
        }
        preStartHandlerThread();
        HandlerThread handlerThread = handler;
        if (handlerThread != null) {
            TransmitHandler transmitHandler = new TransmitHandler(handlerThread.getLooper());
            QmiHandler.setName2(transmitHandler, "LegoExecutor_initIndependentHandler_independentHandler");
            independentHandler = transmitHandler;
            Process.setThreadPriority(handlerThread.getThreadId(), -9);
        }
    }

    public final Handler getLegoHandler() {
        if (LegoHandlerReuseHandlerThread.INSTANCE.getEnable()) {
            Handler handler2 = reuseThreadHandler;
            if (handler2 != null) {
                return handler2;
            }
            initReuseThreadHandler();
            Handler handler3 = reuseThreadHandler;
            if (handler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reuseThreadHandler");
                return null;
            }
            return handler3;
        }
        Handler handler4 = independentHandler;
        if (handler4 != null) {
            return handler4;
        }
        initIndependentHandler();
        Handler handler5 = independentHandler;
        if (handler5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("independentHandler");
            return null;
        }
        return handler5;
    }

    private final synchronized void initReuseThreadHandler() {
        TransmitHandler transmitHandler;
        if (reuseThreadHandler != null) {
            return;
        }
        HandlerThread handlerThreadObtainReuseHandlerThread = HandlerHub.INSTANCE.obtainReuseHandlerThread(LegoHandlerReuseHandlerThread.INSTANCE.getLevel(), "LegoHandlerReuseThread", 0);
        if (handlerThreadObtainReuseHandlerThread.getLooper() == null) {
            transmitHandler = independentHandler;
            if (transmitHandler == null) {
                INSTANCE.initIndependentHandler();
                transmitHandler = independentHandler;
                if (transmitHandler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("independentHandler");
                    transmitHandler = null;
                }
            }
        } else {
            TransmitHandler transmitHandler2 = new TransmitHandler(handlerThreadObtainReuseHandlerThread.getLooper());
            QmiHandler.setName2(transmitHandler2, "LegoExecutor_initReuseThreadHandler");
            transmitHandler = transmitHandler2;
        }
        reuseThreadHandler = transmitHandler;
    }

    public final ExecutorService workExecutor(boolean z) {
        if (!z) {
            return getExecutorWork$lego_release();
        }
        return getSerialExecutor();
    }

    public final ExecutorService workInSingleExecutor(boolean z) {
        if (!z) {
            return getSingleExecutorWork();
        }
        return getSerialExecutor();
    }

    public final ExecutorService requestExecutor(RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        if (requestType == RequestType.P0) {
            return getExecutorP0$lego_release();
        }
        return getExecutorRequest();
    }
}
