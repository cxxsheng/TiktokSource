package com.ss.android.ugc.aweme.lancet;

import X.C1237690iCi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.legoImp.task.LaunchABMonitorTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class LaunchABMonitorLancet {
    public static long sBlockTime;

    public static boolean isRecord() {
        return false;
    }

    public static /* synthetic */ CallResult lambda$isRecord$2(CallScope callScope) {
        callScope.on(1, new Function0() { // from class: X.0iVQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.TRUE;
            }
        });
        return callScope.onDefault(new Function0() { // from class: X.0iVR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.FALSE;
            }
        });
    }

    public static void addEventBody(String str) {
        String stackTraces = getStackTraces(ThreadMethodProxy.currentThread().getStackTrace());
        if (stackTraces.contains("KevaABLSProxy")) {
            return;
        }
        C1237690iCi c1237690iCi = new C1237690iCi();
        c1237690iCi.LIZ = stackTraces;
        Map<String, String> map = c1237690iCi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\n");
        ((HashMap) map).put("experiment_key", StringBuilderCache.release(sb));
        LaunchABMonitorTask.a.add(c1237690iCi);
    }

    public static String getStackTraces(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            StringBuilder sb = new StringBuilder(stackTraceElementArr.length * 30);
            for (int i = 0; i < stackTraceElementArr.length && i <= 40; i++) {
                if (i >= 5 && (stackTraceElementArr[i].getClassName() == null || (!stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider.getIntValue") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider.getBooleanValue") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider.getStringValue") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider.getLongValue") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider.getFloatValue") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider.getDoubleValue") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider.getValue") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider.getValueSafely") && !stackTraceElementArr[i].getClassName().contains("com.bytedance.ies.abmock.datacenter.DataProvider.getValueFromMockOrCache") && !stackTraceElementArr[i].getClassName().contains("com.ss.android.ugc.aweme.video.experiment.ABCacheExp") && !stackTraceElementArr[i].getClassName().contains("com.ss.android.ugc.aweme.video.experiment.ABCacheUtil") && !stackTraceElementArr[i].getClassName().contains("com.ss.android.ugc.aweme.video.experiment.ABCacheUtil.enableCache")))) {
                    sb.append("\tat ");
                    sb.append(stackTraceElementArr[i].getClassName());
                    sb.append(".");
                    sb.append(stackTraceElementArr[i].getMethodName());
                    sb.append("(");
                    sb.append(stackTraceElementArr[i].getFileName());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(stackTraceElementArr[i].getLineNumber());
                    sb.append(")\n");
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("stackTraceElements must not be null or empty");
    }

    public Object getValueFromMockOrCache(String str, Class cls) {
        if (isRecord()) {
            addEventBody(str);
        }
        return Origin.call();
    }
}
