package com.bytedance.android.shopping.orderlist.common.utils;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OrderCommonLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<ExecutorService>() { // from class: com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog$orderLogExecutor$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ExecutorService invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((OrderCommonLog$isDebugOrLocalTest$2) new Function0<Boolean>() { // from class: com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog$isDebugOrLocalTest$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
        }
    });

    public static void LIZIZ(final String tag, final Function0 msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ExecutorService) LIZ.getValue()).execute(new Runnable() { // from class: X.01p2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ECLogService eCLogService = ECLogService.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("order_common_");
                    sb.append(tag);
                    ILogger.DefaultImpls.e$default(eCLogService.tag(StringBuilderCache.release(sb)), msg.invoke(), null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.ut.OrderCommonLog$e$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        });
    }

    public static void LIZJ(final String tag, final Function0 msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ExecutorService) LIZ.getValue()).execute(new Runnable() { // from class: X.01p0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ECLogService.INSTANCE.tag(O.C("order_common_", tag)).i(msg.invoke());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.ut.OrderCommonLog$i$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        });
    }

    public static void LIZ(final String tag, final Function0 msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            ((ExecutorService) LIZ.getValue()).execute(new Runnable() { // from class: X.01oz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        ECLogService.INSTANCE.tag(O.C("order_common_", tag)).d(msg.invoke());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.ut.OrderCommonLog$d$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
            });
        }
    }
}
