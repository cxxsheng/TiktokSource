package com.ss.android.ugc.aweme.account.utils;

import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes45.dex */
public final class LifecycleHelpersKt {
    public static final void LIZIZ(LifecycleOwner lifecycleOwner, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        Intrinsics.checkNotNullParameter(task, "task");
        if (lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            task.invoke();
        }
    }

    public static final void LIZ(LifecycleOwner lifecycleOwner, LifecycleObserver observer) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(observer);
                return;
            }
            return;
        }
        BuildersKt.runBlocking(Dispatchers.getMain(), new LifecycleHelpersKt$addLifecycleObserver$1(lifecycleOwner, observer, null));
    }

    public static final void LIZJ(LifecycleOwner lifecycleOwner, LifecycleObserver observer) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(observer);
                return;
            }
            return;
        }
        BuildersKt.runBlocking(Dispatchers.getMain(), new LifecycleHelpersKt$removeLifecycleObserver$1(lifecycleOwner, observer, null));
    }
}
