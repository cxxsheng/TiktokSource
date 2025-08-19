package com.ss.android.ugc.aweme.innerpush.tools;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ThreadUtil {
    public static final ThreadUtil INSTANCE = new ThreadUtil();

    public final void runOnUIThread(final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (Intrinsics.areEqual(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, Looper.myLooper()) && Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper), ThreadMethodProxy.currentThread())) {
            runnable.invoke();
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ThreadUtil.runOnUIThread.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    runnable.invoke();
                }
            });
        }
    }
}
