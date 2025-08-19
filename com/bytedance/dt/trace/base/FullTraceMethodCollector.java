package com.bytedance.dt.trace.base;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class FullTraceMethodCollector {
    public static Set<String> methodSet = new HashSet();
    public static Thread sMainThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());

    public static Set<String> getAllCurrentTraceMethodIds() {
        return new HashSet(methodSet);
    }

    public static void saveMethodInfo(String str) {
        if (ThreadMethodProxy.currentThread() == sMainThread) {
            methodSet.add(str);
        }
    }
}
