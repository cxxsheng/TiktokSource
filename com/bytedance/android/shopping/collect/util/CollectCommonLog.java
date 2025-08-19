package com.bytedance.android.shopping.collect.util;

import O.O;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectCommonLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(361));

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            ECLogService eCLogService = ECLogService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collect_log_");
            sb.append(tag);
            ILogger.DefaultImpls.e$default(eCLogService.tag(StringBuilderCache.release(sb)), msg, null, 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.col.uti.col11", "e", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public static void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            ECLogService.INSTANCE.tag(O.C("collect_log_", tag)).i(msg);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.col.uti.col11", "i", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public static void LIZ(String tag, Function0 msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            if (((Boolean) LIZ.getValue()).booleanValue()) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("collect_log_".concat(tag));
                String str = (String) msg.invoke();
                if (str == null) {
                    str = "";
                }
                eCLoggerTag.d(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.col.uti.col11", "d", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
