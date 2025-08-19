package com.ss.android.ugc.aweme.lancet;

import X.C02EL;
import X.C02EM;
import X.C02F2;
import X.C404380Fmb;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.experiment.GsonMainThreadMonitorConfig;
import com.ss.android.ugc.aweme.experiment.GsonSubThreadMonitorConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;

/* loaded from: classes21.dex */
public class GsonMonitorHelper {
    public static final Set<String> CLASS_FILTER_HASH_SET;
    public static final int MAIN_THREAD_TIMEOUT_THRESHOLD;
    public static final int SUB_THREAD_TIMEOUT_THRESHOLD;

    static {
        Lazy lazy = GsonMainThreadMonitorConfig.LIZ;
        MAIN_THREAD_TIMEOUT_THRESHOLD = ((Number) GsonMainThreadMonitorConfig.LIZ.getValue()).intValue();
        Lazy lazy2 = GsonSubThreadMonitorConfig.LIZ;
        SUB_THREAD_TIMEOUT_THRESHOLD = ((Number) GsonSubThreadMonitorConfig.LIZ.getValue()).intValue();
        HashSet hashSet = new HashSet();
        CLASS_FILTER_HASH_SET = hashSet;
        hashSet.add(Gson.class.getName());
        hashSet.add(GsonMonitorHelper.class.getName());
        hashSet.add(GsonOptLancet.class.getName());
        hashSet.add(ConfigCenter.class.getName());
        hashSet.add(C02F2.class.getName());
        hashSet.add(C02EM.class.getName());
        hashSet.add(C02EL.class.getName());
        hashSet.add(SettingsManager.class.getName());
        hashSet.add(GsonUtil.class.getName());
        hashSet.add(ABManager.class.getName());
        hashSet.add(C404380Fmb.class.getName());
        hashSet.add(ABManager.class.getName());
        hashSet.add(com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil.class.getName());
        hashSet.add("com.bytedance.helios.sdk.utils.GsonUtils");
        hashSet.add("com.bytedance.mt.protector.impl.GsonProtectorUtils");
        hashSet.add("com.ss.ugc.android.editor.core.utils.GsonUtil");
        hashSet.add("com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil");
    }

    public static String processStackTrace(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder(stackTraceElementArr.length * 28);
        for (int i = 0; i < stackTraceElementArr.length; i++) {
            if (i >= 2) {
                if (i > 40) {
                    break;
                }
                String className = stackTraceElementArr[i].getClassName();
                if (!CLASS_FILTER_HASH_SET.contains(className) && !className.endsWith("GsonUtil") && !className.endsWith("GsonUtils")) {
                    sb.append("\tat ");
                    sb.append(className);
                    sb.append(".");
                    sb.append(stackTraceElementArr[i].getMethodName());
                    sb.append("(");
                    sb.append(stackTraceElementArr[i].getFileName());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(stackTraceElementArr[i].getLineNumber());
                    sb.append(")\n");
                }
            }
        }
        return sb.toString();
    }

    public static void reportCostIfNeeded(Object obj, long j, String str) {
        boolean z;
        String str2;
        String canonicalName;
        if (j == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            z = true;
            if (jCurrentTimeMillis < MAIN_THREAD_TIMEOUT_THRESHOLD) {
                return;
            }
        } else {
            z = false;
            if (jCurrentTimeMillis < SUB_THREAD_TIMEOUT_THRESHOLD) {
                return;
            }
        }
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        if (stackTrace.length != 0) {
            EventBody eventBodyWrapBlock = EventBody.wrapBlock(processStackTrace(stackTrace));
            if (z) {
                str2 = "true";
            } else {
                str2 = "false";
            }
            eventBodyWrapBlock.addFilter(str, str2);
            eventBodyWrapBlock.put("log_type", str);
            eventBodyWrapBlock.put("block_duration", Long.valueOf(jCurrentTimeMillis));
            if (obj instanceof Class) {
                canonicalName = ((Class) obj).getCanonicalName();
            } else {
                canonicalName = obj.getClass().getCanonicalName();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(canonicalName);
            sb.append("  \n");
            sb.append(ThreadMethodProxy.currentThread().getName());
            eventBodyWrapBlock.addCustom("classAndThread", StringBuilderCache.release(sb));
            EventUploadQueue.enqueue(eventBodyWrapBlock);
        }
    }
}
