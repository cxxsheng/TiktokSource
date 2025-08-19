package com.bytedance.android.shopping.sku.common.utils;

import X.HandlerC361120Dz1;
import Y.AActionS573S0100000_7;
import Y.AConsumerS95S0100000_7;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuCommonThreadUtils {
    public static final HandlerC361120Dz1 LIZ;

    static {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Dz1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                Intrinsics.checkNotNullParameter(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "looper");
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    try {
                        super.handleMessage(msg);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.com.ut.sku24", "com_bytedance_android_shopping_sku_common_utils_SkuCommonThreadUtils$SafeHandler_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "SkuCommonThreadUtils_<clinit>_mainHandler");
        LIZ = (HandlerC361120Dz1) transmitHandler;
    }

    public static void LIZJ(final Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            action.invoke();
        } else {
            LIZ.post(new Runnable(action) { // from class: X.0DkR
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(action, "function");
                    this.a = action;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public static void LIZIZ(long j, Function0 task, Function0 errorTask) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(errorTask, "errorTask");
        Intrinsics.checkNotNullExpressionValue(Completable.timer(j, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AActionS573S0100000_7(task, 10), new AConsumerS95S0100000_7((Function1) new ALambdaS888S0100000_4(errorTask, (Function0<Unit>) 78), 91)), "subscribe(...)");
    }

    public static Disposable LIZ(IDisposableScope disposableScope, long j, Function0 task, Function0 errorTask) throws Throwable {
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(errorTask, "errorTask");
        Disposable disposableSubscribe = Completable.timer(j, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AActionS573S0100000_7(task, 9), new AConsumerS95S0100000_7((Function1) new ALambdaS888S0100000_4(errorTask, (Function0<Unit>) 77), 91));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return DisposableScopeKt.addTo(disposableSubscribe, disposableScope);
    }
}
