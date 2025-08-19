package com.bytedance.ies.bullet.service.base;

import O.O;
import android.os.Handler;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.utils.UGLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "该类已经废弃，请使用HybridLogger进行日志打印")
/* loaded from: classes26.dex */
public final class BulletLogger {
    public static final BulletLogger INSTANCE = new BulletLogger();
    public static boolean bulletLoggerExperiment;
    public static boolean dropLog;
    public static boolean isDebug;
    public static ExecutorService logExecutors;
    public static final Lazy logHandler$delegate;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.E.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.BulletLogger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Deprecated(message = "影响问题排查效率，功能下线")
    public final void setSkipNoCoreALog(boolean z) {
    }

    public final boolean getBulletLoggerExperiment() {
        return bulletLoggerExperiment;
    }

    private final Handler getLogHandler() {
        return (Handler) logHandler$delegate.getValue();
    }

    static {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor()");
        logExecutors = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        bulletLoggerExperiment = true;
        logHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(35));
    }

    public final void setBulletLoggerExperiment(boolean z) {
        bulletLoggerExperiment = z;
    }

    public final void setDebug(boolean z) {
        isDebug = z;
    }

    public final void innerLogD(String str) {
        UGLogger.INSTANCE.getClass();
        UGLogger.LIZ.d("BulletLog", str);
    }

    public final void innerLogE(String str) {
        UGLogger.INSTANCE.getClass();
        UGLogger.LIZ.e("BulletLog", str);
    }

    public final void innerLogI(String str) {
        UGLogger.INSTANCE.getClass();
        UGLogger.LIZ.i("BulletLog", str);
    }

    public final void innerLogW(String str) {
        UGLogger.INSTANCE.getClass();
        UGLogger.LIZ.w("BulletLog", str);
    }

    private final void asyncExecute(final Function0<Unit> function0) {
        if (bulletLoggerExperiment) {
            getLogHandler().post(new Runnable(function0) { // from class: com.bytedance.ies.bullet.service.base.BulletLogger$sam$java_lang_Runnable$0
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 function;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.function = function0;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.function.invoke();
                }
            });
        } else {
            Task.call(new Callable() { // from class: com.bytedance.ies.bullet.service.base.BulletLogger.asyncExecute.1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    function0.invoke();
                }
            }, logExecutors);
        }
    }

    public final void setDrop(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletLogger setDrop ");
        sb.append(z);
        innerLogI(StringBuilderCache.release(sb));
        dropLog = z;
    }

    public final void onLog(String msg, LogLevel level) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(level, "level");
        if (dropLog && !isDebug && level != LogLevel.E && level != LogLevel.W) {
            return;
        }
        asyncExecute(new ALambdaS207S1100000_31(level, msg, 16));
    }

    public final void onReject(Throwable e, String extraMsg) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
        try {
            INSTANCE.asyncExecute(new ALambdaS207S1100000_31(e, extraMsg, 17));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.BulletLogger", "onReject", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final String getLogHeader(String str, String str2) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            sb.append("[bulletSession-unknown]");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[bulletSession-");
            sb2.append(str);
            sb2.append(']');
            sb.append(StringBuilderCache.release(sb2));
        }
        if (str2 != null && str2.length() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[resourceSession-");
            sb3.append(str2);
            sb3.append(']');
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final void printXDBLog(String msg, LogLevel logLevel, String subModule) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(subModule, "subModule");
        printLog(msg, logLevel, subModule);
    }

    public final void printLog(String msg, LogLevel logLevel, String subModule) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(subModule, "subModule");
        try {
            if (subModule.length() > 0) {
                msg = O.C("[", subModule, "] ", msg);
            }
            INSTANCE.onLog(msg, logLevel);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.BulletLogger", "printLog", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void printReject(Throwable e, String msg, String subModule) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(subModule, "subModule");
        try {
            if (subModule.length() > 0) {
                msg = O.C("[", subModule, "] ", msg);
            }
            INSTANCE.onReject(e, msg);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.BulletLogger", "printReject", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void printCoreLog(String str, String msg, String subModule, LogLevel logLevel) {
        String strC;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(subModule, "subModule");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        try {
            if (subModule.length() > 0) {
                msg = O.C("[", subModule, "] ", msg);
            }
            if (str != null && str.length() != 0) {
                strC = O.C("[bulletSession-", str, "]-[Core] ", msg);
            } else {
                strC = O.C("[bulletSession-unknown]-[Core] ", msg);
            }
            INSTANCE.onLog(strC, logLevel);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.BulletLogger", "printCoreLog", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void printCoreReject(String str, String msg, String subModule, Throwable tr, LogLevel logLevel) {
        String strC;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(subModule, "subModule");
        Intrinsics.checkNotNullParameter(tr, "tr");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        try {
            if (subModule.length() > 0) {
                msg = O.C("[", subModule, "] ", msg);
            }
            if (str != null && str.length() != 0) {
                strC = O.C("[bulletSession-", str, "]-[Core] ", msg);
            } else {
                strC = O.C("[bulletSession-unknown]-[Core] ", msg);
            }
            if (WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()] == 1) {
                UGLogger uGLogger = UGLogger.INSTANCE;
                UGLogger.LIZ.e("BulletLog", strC, tr);
            } else {
                UGLogger uGLogger2 = UGLogger.INSTANCE;
                UGLogger.LIZ.w("BulletLog", strC, tr);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.BulletLogger", "printCoreReject", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void printTridentCoreLog(String msg, Map<String, ? extends Object> map, LogLevel logLevel, String subModule, String sessionId, String rlSessionId, String callId) {
        JSONObject jSONObject;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(subModule, "subModule");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(rlSessionId, "rlSessionId");
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (map == null) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(map);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.BulletLogger", "printTridentCoreLog", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if (callId.length() > 0) {
            if (jSONObject != null) {
                jSONObject.put("callId", callId);
                str = "xContent:" + jSONObject;
            }
            str = "";
        } else {
            if (jSONObject == null) {
                str = "";
            }
            str = "xContent:" + jSONObject;
        }
        String str3 = "xMsg:" + msg + '|' + str;
        BulletLogger bulletLogger = INSTANCE;
        String logHeader = bulletLogger.getLogHeader(sessionId, rlSessionId);
        if (subModule.length() > 0) {
            str2 = logHeader + "-[Core][" + subModule + "] " + str3;
        } else {
            str2 = logHeader + "-[Core]" + str3;
        }
        bulletLogger.onLog(str2, logLevel);
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    public final void printTridentLog(String msg, Map<String, ? extends Object> map, LogLevel logLevel, String subModule, String str, String rlSessionId, String callId) {
        JSONObject jSONObject;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(subModule, "subModule");
        Intrinsics.checkNotNullParameter(rlSessionId, "rlSessionId");
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (map == null) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(map);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.BulletLogger", "printTridentLog", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if (callId.length() > 0) {
            if (jSONObject != null) {
                jSONObject.put("callId", callId);
                str2 = "xContent:" + jSONObject;
            }
            str2 = "";
        } else {
            if (jSONObject == null) {
                str2 = "";
            }
            str2 = "xContent:" + jSONObject;
        }
        String str4 = "xMsg:" + msg + '|' + str2;
        BulletLogger bulletLogger = INSTANCE;
        String logHeader = bulletLogger.getLogHeader(str, rlSessionId);
        if (subModule.length() > 0) {
            str3 = logHeader + '[' + subModule + "] " + str4;
        } else {
            str3 = logHeader + str4;
        }
        bulletLogger.onLog(str3, logLevel);
        Result.m1866constructorimpl(Unit.INSTANCE);
    }
}
