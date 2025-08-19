package com.ss.vcbkit;

import com.bytedance.crash.Ensure;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;

/* loaded from: classes14.dex */
public class UnExpected {
    public static boolean LIZ;

    public static void notReachHereNative(String str, String str2, Map<String, String> map) {
        if (LIZ) {
            Ensure.ensureNativeStack(str, "", ThreadMethodProxy.currentThread().getName(), str2, map);
        }
    }
}
