package com.bytedance.android.shopping.orderlist.common.utils;

import X.C362400E2p;
import X.HandlerC361130Dz2;
import X.InterfaceC362410E2q;
import Y.AConsumerS95S0100000_7;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.util.AsyncKt;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonThreadUtils {
    public static final HandlerC361130Dz2 LIZ;

    static {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Dz2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                Intrinsics.checkNotNullParameter(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "looper");
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                try {
                    super.handleMessage(msg);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.ut.ord25", "com_bytedance_android_shopping_orderlist_common_utils_OrderCommonThreadUtils$SafeHandler_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OrderCommonThreadUtils-safeHandler: ");
                    sb.append(e.getMessage());
                    OrderCommonErrorMonitorKt.LIZ(null, "SERIOUS_BUSINESS_ERROR", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "OrderCommonThreadUtils_<clinit>_mainHandler");
        LIZ = (HandlerC361130Dz2) transmitHandler;
    }

    public static void LIZIZ(final Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        AsyncKt.safeAsync(new Runnable() { // from class: X.07pK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                task.invoke();
            }
        });
    }

    public static void LIZJ(final Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            action.invoke();
        } else {
            LIZ.post(new Runnable(action) { // from class: X.0E23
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

    public static void LIZ(InterfaceC362410E2q interfaceC362410E2q, long j, Function0 task) {
        Intrinsics.checkNotNullParameter(interfaceC362410E2q, "<this>");
        Intrinsics.checkNotNullParameter(task, "task");
        Disposable disposableSubscribe = Observable.timer(j, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS888S0100000_4(task, (Function0<Unit>) 76), 87), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(248), 87));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C362400E2p.LIZ(disposableSubscribe, interfaceC362410E2q);
    }
}
