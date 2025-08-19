package com.xiaomi.push;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes.dex */
public class af {
    public static void a() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
        } else {
            throw new RuntimeException("can't do this on ui thread");
        }
    }
}
