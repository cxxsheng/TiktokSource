package com.ss.android.ugc.aweme.feed.utils;

import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ThreadUtilsKt {
    public static final void runOnMainThread(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            block.invoke();
        } else {
            Task.call(new Callable() { // from class: X.01n8
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    block.invoke();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }
}
