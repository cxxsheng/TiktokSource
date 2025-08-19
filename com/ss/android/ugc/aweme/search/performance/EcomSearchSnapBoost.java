package com.ss.android.ugc.aweme.search.performance;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class EcomSearchSnapBoost {
    public static boolean LIZ;

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        final AFLambdaS306S0000000_10 aFLambdaS306S0000000_10 = AFLambdaS306S0000000_10.get$arr$(254);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0HvX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aFLambdaS306S0000000_10.invoke();
                }
            });
        } else {
            aFLambdaS306S0000000_10.invoke();
        }
    }
}
