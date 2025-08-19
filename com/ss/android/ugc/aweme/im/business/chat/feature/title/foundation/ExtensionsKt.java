package com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class ExtensionsKt {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExtensionsKt_<clinit>_mainHandler");
        LIZ = transmitHandler;
    }

    public static final <T> Flow<T> LIZ(LiveData<T> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return FlowKt.conflate(FlowKt.callbackFlow(new ExtensionsKt$asFlow$1(liveData, null)));
    }

    public static final LifecycleCoroutineScope LIZJ(DI di) {
        Intrinsics.checkNotNullParameter(di, "<this>");
        return LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) di.getInjectionAware().get(LifecycleOwner.class, null));
    }

    public static final <T> void LIZLLL(CancellableContinuation<? super T> cancellableContinuation, T t2) {
        Intrinsics.checkNotNullParameter(cancellableContinuation, "<this>");
        if (cancellableContinuation.isActive()) {
            Result.m1866constructorimpl(t2);
            cancellableContinuation.resumeWith(t2);
        }
    }

    public static void LIZIZ(final DI di, long j, final Function2 block, int i) {
        final EmptyCoroutineContext context;
        if ((i & 1) != 0) {
            j = 2000;
        }
        final CoroutineStart start = null;
        if ((i & 2) != 0) {
            context = EmptyCoroutineContext.INSTANCE;
        } else {
            context = null;
        }
        if ((i & 4) != 0) {
            start = CoroutineStart.DEFAULT;
        }
        Intrinsics.checkNotNullParameter(di, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        LIZ.postDelayed(new Runnable() { // from class: X.097X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner = (LifecycleOwner) di.getInjectionAware().get(LifecycleOwner.class, null);
                if (lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                    BuildersKt.launch(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), context, start, block);
                }
            }
        }, j);
    }
}
