package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.InterfaceC1868380ybx;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes45.dex */
public final class SerialTaskDispatcherNew implements InterfaceC1868380ybx {
    public final CompletableJob LIZIZ;
    public final Lazy LIZJ;
    public final CoroutineScope LIZLLL;
    public final boolean LJ;

    @Override // X.InterfaceC1868380ybx
    public final void destroy() {
        Job.DefaultImpls.cancel$default((Job) this.LIZIZ, (CancellationException) null, 1, (Object) null);
    }

    public SerialTaskDispatcherNew(boolean z) {
        this.LJ = z;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.LIZIZ = completableJobJob$default;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 79));
        this.LIZJ = lazy;
        this.LIZLLL = CoroutineScopeKt.CoroutineScope(((AbstractCoroutineContextElement) lazy.getValue()).plus(completableJobJob$default));
    }

    @Override // X.InterfaceC1868380ybx
    public final Object LIZIZ(Continuation continuation, Function1 function1) {
        return BuildersKt.withContext((AbstractCoroutineContextElement) this.LIZJ.getValue(), new SerialTaskDispatcherNew$execute$2(this, function1, null), continuation);
    }

    @Override // X.InterfaceC1868380ybx
    public final void LIZ(Function1 block, boolean z) {
        CoroutineStart coroutineStart;
        Intrinsics.checkNotNullParameter(block, "block");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        if ((!Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper)) || !this.LJ) && z) {
            coroutineStart = CoroutineStart.DEFAULT;
        } else {
            coroutineStart = CoroutineStart.UNDISPATCHED;
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, coroutineStart, new SerialTaskDispatcherNew$submit$1(block, null), 1, null);
    }
}
