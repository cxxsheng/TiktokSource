package com.bytedance.qss.threads;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.android.HandlerDispatcher;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* loaded from: classes14.dex */
public final class QssDispatcher {
    public static final HandlerDispatcher LIZ;
    public static final ExecutorCoroutineDispatcher LIZIZ;
    public static final ExecutorCoroutineDispatcher LIZJ;
    public static final ExecutorCoroutineDispatcher LIZLLL;
    public static final Lazy LJ;

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.02aC
            public final boolean r = true;

            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final void dispatchMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    try {
                        super.dispatchMessage(message);
                    } catch (Throwable unused) {
                    }
                } finally {
                    StackCarrier.restore();
                }
            }

            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final boolean sendMessageAtTime(Message message, long j) {
                try {
                    if (this.r) {
                        message.setAsynchronous(true);
                    }
                    return super.sendMessageAtTime(message, j);
                } catch (Throwable unused) {
                    return false;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "QssDispatcherKt_asHandler");
        LIZ = HandlerDispatcherKt.from(transmitHandler, "fast-main");
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkExpressionValueIsNotNull(iOExecutor, "ThreadPoolHelper.getIOExecutor()");
        LIZIZ = ExecutorsKt.from(iOExecutor);
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        Intrinsics.checkExpressionValueIsNotNull(defaultExecutor, "ThreadPoolHelper.getDefaultExecutor()");
        LIZJ = ExecutorsKt.from(defaultExecutor);
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkExpressionValueIsNotNull(serialExecutor, "ThreadPoolHelper.getSerialExecutor()");
        LIZLLL = ExecutorsKt.from(serialExecutor);
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(219));
    }
}
