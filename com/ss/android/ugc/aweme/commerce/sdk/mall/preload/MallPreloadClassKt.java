package com.ss.android.ugc.aweme.commerce.sdk.mall.preload;

import X.C150900bA;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class MallPreloadClassKt {
    public static final void LIZ() {
        boolean z = C150900bA.LIZ;
        if (C150900bA.LIZ) {
            final AFLambdaS306S0000000_10 aFLambdaS306S0000000_10 = AFLambdaS306S0000000_10.get$arr$(162);
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0HvY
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
}
